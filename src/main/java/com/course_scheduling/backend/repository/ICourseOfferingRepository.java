package com.course_scheduling.backend.repository;

import com.course_scheduling.backend.models.CourseOffering;

/**
 * Repository interface responsible for managing
 * CourseOffering persistence operations.
 *
 * In this project, an in-memory implementation is used.
 */
public interface ICourseOfferingRepository {

   /**
   * Saves a new course offering into the repository.
   *
   * @param offering the CourseOffering object to be stored
   */
  void saveCourseOffering(CourseOffering offering);

  /**
   * Retrieves a course offering using its unique identifier.
   *
   * @param offeringId unique course offering ID
   * @return CourseOffering object if found, otherwise null
   */
  CourseOffering getCourseOffering(String offeringId);

  /**
   * If course offering already Existing.
   * 
   * @param courseName new courseoffering coursename
   * @param instructorName new course offering instructorname 
   * @param date new courseOffering date 
   * @return return boolean true or false the employee existing..
   */
  boolean existsCourseOffering(String courseName, String instructorName, String date);
}
