package com.course_scheduling.backend.repository;

import java.util.HashMap;
import java.util.Map;
import com.course_scheduling.backend.models.CourseOffering;

/**
 * In-memory implementation of ICourseOfferingRepository.
 *
 * This implementation is suitable for small applications and testing environments where persistent
 * storage is not required.
 */
public class CourseOfferingRepositoryImpl implements ICourseOfferingRepository {

  /**
   * Internal storage for course offerings.
   *
   * Key : Course Offering ID Value : CourseOffering object
   */
  private final Map<String, CourseOffering> courseOffering = new HashMap<>();

  @Override
  public void saveCourseOffering(CourseOffering offering) {
    courseOffering.put(offering.getCourseOfferingId(), offering);
  }

  /**
   * Retrieves a course offering using its unique identifier.
   *
   * @param offeringId unique course offering ID
   * @return CourseOffering object
   */
  @Override
  public CourseOffering getCourseOffering(String offeringId) {
    return courseOffering.get(offeringId);
  }

  /**
   * Checks if a course offering already exists.
   *
   * @param courseName course name
   * @param instructorName instructor name
   * @param date course date
   * @return true if already exists, otherwise false
   */
  @Override
  public boolean existsCourseOffering(String courseName, String instructorName, String date) {

    return courseOffering.values().stream()
        .anyMatch(course -> course.getCourseName().equals(courseName)
            && course.getInstructorName().equals(instructorName) && course.getDate().equals(date));
  }
}
