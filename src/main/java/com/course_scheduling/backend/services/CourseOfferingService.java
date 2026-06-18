package com.course_scheduling.backend.services;

import java.util.Objects;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;

/**
 * Service class responsible for handling course offering related operations.
 */
public class CourseOfferingService {

  private final ICourseOfferingRepository icourseOfferingRepository;

  /**
   * Constructor for CourseOfferingService.
   */
  public CourseOfferingService(ICourseOfferingRepository icourseOfferingRepository) {
    this.icourseOfferingRepository = icourseOfferingRepository;
  }

  /**
   * Adds a new course offering.
   */
  public String addCourseOffering(CourseOffering courseOffering) throws InputDataException {

    validateInput(courseOffering);

    validateEmployeeLimits(courseOffering);

    checkDuplicateCourse(courseOffering);

    icourseOfferingRepository.saveCourseOffering(courseOffering);

    return courseOffering.getCourseOfferingId();
  }

  /**
   * Validate basic input.
   */
  private void validateInput(CourseOffering courseOffering) throws InputDataException {

    if (Objects.isNull(courseOffering) || Objects.isNull(courseOffering.getCourseName())
        || Objects.isNull(courseOffering.getInstructorName())
        || Objects.isNull(courseOffering.getDate())
        || courseOffering.getCourseName().trim().isEmpty()
        || courseOffering.getInstructorName().trim().isEmpty()
        || courseOffering.getDate().trim().isEmpty()) {

      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
  }

  /**
   * Validate employee limits.
   */
  private void validateEmployeeLimits(CourseOffering courseOffering) throws InputDataException {

    if (courseOffering.getMinEmployees() > courseOffering.getMaxEmployees()) {

      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
  }

  /**
   * Check duplicate course offering.
   */
  private void checkDuplicateCourse(CourseOffering courseOffering) throws InputDataException {

    boolean exists = icourseOfferingRepository.existsCourseOffering(courseOffering.getCourseName(),
        courseOffering.getInstructorName(), courseOffering.getDate());

    if (exists) {
      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
  }
}
