package com.course_scheduling.backend.services;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.enums.RegistrationStatus;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.models.Registration;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;
import com.course_scheduling.backend.repository.IRegistrationRepository;

public class CourseAllotmentService {
  private final IRegistrationRepository iregistrationRepository;
  private final ICourseOfferingRepository icourseOfferingRepository;

  public CourseAllotmentService(IRegistrationRepository iregistrationRepository,
      ICourseOfferingRepository icourseOfferingRepository) {
    this.iregistrationRepository = iregistrationRepository;
    this.icourseOfferingRepository = icourseOfferingRepository;
  }

  /**
   * Course Allotment for a course offering.
   *
   * @param courseOfferingId course offering ID
   * @return registration result string registrationId
   * @throws Exception when input invalid INPUT_DATA_ERROR
   */
  public List<String> allotmentConfirmList(String courseOfferingId) throws InputDataException {

    CourseOffering courseOffering = getCourseOffering(courseOfferingId);

    List<Registration> registrations = getRegistrations(courseOfferingId);

    boolean autoCancel = isCourseCancelled(courseOffering, registrations);

    return processRegistrations(courseOffering, registrations, autoCancel);
  }

  private CourseOffering getCourseOffering(String id) throws InputDataException {
    CourseOffering offering = icourseOfferingRepository.getCourseOffering(id);
    if (offering == null) {
      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
    return offering;
  }

  private List<Registration> getRegistrations(String id) {

    List<Registration> registrations = iregistrationRepository.findByCourseOffering(id);

    if (registrations == null) {
      return new ArrayList<>();
    }

    return registrations;
  }

  private boolean isCourseCancelled(CourseOffering offering, List<Registration> registrations) {
    return registrations.size() < offering.getMinEmployees();
  }

  private List<String> processRegistrations(CourseOffering offering,
      List<Registration> registrations, boolean cancel) {

    List<String> result = new ArrayList<>();

    registrations.sort(Comparator.comparing(Registration::getRegistrationId));

    for (Registration reg : registrations) {

      if (reg.getStatus() == RegistrationStatus.CANCEL_ACCEPTED) {
        continue;
      }

      if (cancel) {
        reg.cancelCourse();
      } else {
        reg.confirmRegistration();
      }

      result.add(formatResult(offering, reg));
    }

    return result;
  }

  private String formatResult(CourseOffering offering, Registration reg) {

    return String.format("%s %s %s %s %s %s %s", reg.getRegistrationId(), reg.getEmail(),
        reg.getCourseOfferingId(), offering.getCourseName(), offering.getInstructorName(),
        offering.getDate(), reg.getStatus());
  }

}
