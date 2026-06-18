package com.course_scheduling.backend.repository;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import com.course_scheduling.backend.models.Registration;

/**
 * In-memory implementation of IRegistrationRepository.
 */
public class RegistrationRepositoryImpl implements IRegistrationRepository {

  /** Stores registrations using registrationId as key */
  private final Map<String, Registration> registrations = new HashMap<>();

  /**
   * Saves a registration.
   *
   * @param register registration object to be saved
   */
  @Override
  public void saveRegistration(Registration register) {
    registrations.put(register.getRegistrationId(), register);
  }

  /**
   * Returns registrations for a specific course offering.
   *
   * @param courseOfferingId course offering identifier
   * @return list of registrations for the course
   */
  @Override
  public List<Registration> findByCourseOffering(String courseOfferingId) {

    return registrations.values().stream()
        .filter(reg -> reg.getCourseOfferingId().equals(courseOfferingId))
        .collect(Collectors.toList());
  }

  /**
   * Finds a registration using registration ID.
   *
   * @param registrationId registration identifier
   * @return registration object if found, otherwise null
   */
  @Override
  public Registration findByRegistrationId(String registrationId) {
    return registrations.get(registrationId);
  }

  /**
   * Checks if an employee is already registered for a course.
   *
   * @param email employee email
   * @param courseOfferingId course offering identifier
   * @return true if already registered, otherwise false
   */
  @Override
  public boolean isEmployeeAlreadyRegistered(String email, String courseOfferingId) {

    return registrations.values().stream().anyMatch(
        reg -> reg.getEmail().equals(email) && reg.getCourseOfferingId().equals(courseOfferingId));
  }
}
