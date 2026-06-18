package com.course_scheduling.backend.repository;

import java.util.List;
import com.course_scheduling.backend.models.Registration;

/**
 * Repository interface for managing Registration data.
 */
public interface IRegistrationRepository {

  /**
   * Saves a registration.
   * 
   * @param register registration object
   */
  void saveRegistration(Registration register);

  /**
   * Finds registrations by course offering ID.
   * 
   * @param courseOfferingId course offering id
   * @return list of registrations
   */
  List<Registration> findByCourseOffering(String courseOfferingId);

  /**
   * Finds registration by registration ID.
   * 
   * @param registrationId registration id
   * @return registration object
   */
  Registration findByRegistrationId(String registrationId);

  /**
   * If employee already Existing ( registered )
   * 
   * @param email new registration email
   * @param courseOfferingId new course offering id 
   * @return return boolean true or false the employee existing..
   */
  boolean isEmployeeAlreadyRegistered(String email, String courseOfferingId);
}
