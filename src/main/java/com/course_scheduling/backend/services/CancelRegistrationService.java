package com.course_scheduling.backend.services;

import java.util.Objects;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.enums.RegistrationStatus;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.models.Registration;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;
import com.course_scheduling.backend.repository.IRegistrationRepository;

public class CancelRegistrationService {
  private final IRegistrationRepository iregistrationRepository;
  private final ICourseOfferingRepository icourseOfferingRepository;

  /**
   * Constructor for RegistrationService.
   *
   * @param iregistrationRepository registration repository
   * @param icourseOfferingRepository course offering repository
   */
  public CancelRegistrationService(IRegistrationRepository iregistrationRepository,
      ICourseOfferingRepository icourseOfferingRepository) {
    this.iregistrationRepository = iregistrationRepository;
    this.icourseOfferingRepository = icourseOfferingRepository;
  }

  /**
   * Cancels a course registration.
   *
   * @param registrationId unique registration identifier
   *
   * @return formatted string containing registration id and cancellation result
   *
   * @throws Exception if registration id is invalid
   */
  public String cancelRegistration(String registrationId) throws InputDataException {

    Registration registration = findRegistrationId(registrationId);

    processCancellation(registration);

    return formatCancelResponse(registrationId, registration);
  }

  private Registration findRegistrationId(String id) throws InputDataException {

    Registration registration = iregistrationRepository.findByRegistrationId(id);

    if (Objects.isNull(registration)) {
      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }

    return registration;
  }

  private void processCancellation(Registration registration) {

    if (registration.getStatus() == RegistrationStatus.ACCEPTED) {

      registration.acceptCancellation();

      updateCourseCount(registration);

    } else {

      registration.rejectCancellation();
    }
  }

  private void updateCourseCount(Registration registration) {

    CourseOffering offering =
        icourseOfferingRepository.getCourseOffering(registration.getCourseOfferingId());

    if (Objects.nonNull(offering)) {
      offering.removeEmployee();
    }
  }

  private String formatCancelResponse(String id, Registration registration) {

    return String.format("%s %s", id, registration.getStatus());
  }
}
