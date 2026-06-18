package com.course_scheduling.backend.services;

import java.util.Objects;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.enums.RegistrationStatus;
import com.course_scheduling.backend.exceptions.CourseFullException;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.models.Registration;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;
import com.course_scheduling.backend.repository.IRegistrationRepository;

/**
 * Service responsible for managing course registrations.
 */
public class RegistrationService {
  private final IRegistrationRepository iregistrationRepository;
  private final ICourseOfferingRepository icourseOfferingRepository;

  /**
   * Constructor for RegistrationService.
   *
   * @param iregistrationRepository registration repository
   * @param icourseOfferingRepository course offering repository
   */
  public RegistrationService(IRegistrationRepository iregistrationRepository,
      ICourseOfferingRepository icourseOfferingRepository) {
    this.iregistrationRepository = iregistrationRepository;
    this.icourseOfferingRepository = icourseOfferingRepository;
  }

  /**
   * Registers an employee for a course offering.
   *
   * @param email employee email
   * @param courseOfferingId course offering ID
   * @return registration result string registrationId
   * @throws CourseFullException
   * @throws Exception when course is full or input invalid
   */
  public String registerToEmployee(String email, String courseOfferingId)
      throws InputDataException, CourseFullException {

    CourseOffering offering = getCourseOffering(courseOfferingId);

    validateRegistrationInput(email, courseOfferingId, offering);

    checkDuplicateRegistration(email, courseOfferingId);

    checkCourseFull(offering);

    Registration registration = createRegistration(email, offering);

    saveRegistration(registration, offering);

    return formatResponse(registration);
  }

  private CourseOffering getCourseOffering(String id) {
    return icourseOfferingRepository.getCourseOffering(id);
  }

  private void validateRegistrationInput(String email, String courseId, CourseOffering offering)
      throws InputDataException {

    if (Objects.isNull(email) || email.trim().isEmpty() || Objects.isNull(courseId)
        || courseId.trim().isEmpty() || Objects.isNull(offering)) {

      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
  }

  private void checkDuplicateRegistration(String email, String courseId) throws InputDataException {

    boolean exists = iregistrationRepository.isEmployeeAlreadyRegistered(email, courseId);

    if (exists) {
      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
  }

  private void checkCourseFull(CourseOffering offering) throws CourseFullException {

    if (offering.isCourseFull()) {
      throw new CourseFullException(Constants.COURSE_FULL_ERROR);
    }
  }

  private Registration createRegistration(String email, CourseOffering offering) {

    return new Registration(email, offering.getCourseOfferingId(), offering.getCourseName(),
        RegistrationStatus.ACCEPTED);
  }

  private void saveRegistration(Registration registration, CourseOffering offering) {

    iregistrationRepository.saveRegistration(registration);
    offering.registerEmployee();
  }

  private String formatResponse(Registration registration) {

    return String.format("%s %s", registration.getRegistrationId(), RegistrationStatus.ACCEPTED);
  }
}
