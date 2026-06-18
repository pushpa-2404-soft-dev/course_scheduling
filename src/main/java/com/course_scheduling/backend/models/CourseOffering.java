package com.course_scheduling.backend.models;

/**
 * Model representing a course offering.
 */
public class CourseOffering {

  private final String id;
  private final String courseName;
  private final String instructorName;
  private final String date;
  private final int minEmployees;
  private final int maxEmployees;

  private int registeredEmployees = 0;

  public CourseOffering(String courseName, String instructorName, String courseConductdate,
      int minJoinEmployees, int maxJoinEmployees) {

    this.courseName = courseName;
    this.instructorName = instructorName;
    this.date = courseConductdate;
    this.minEmployees = minJoinEmployees;
    this.maxEmployees = maxJoinEmployees;
    this.id = generateOfferingId();
  }

  private String generateOfferingId() {
    return "OFFERING-" + courseName.trim().toUpperCase() + "-"
        + instructorName.trim().toUpperCase();
  }

  public String getCourseOfferingId() {
    return id;
  }

  public String getCourseName() {
    return courseName;
  }

  public String getInstructorName() {
    return instructorName;
  }

  public String getDate() {
    return date;
  }

  public int getRegisteredEmployees() {
    return registeredEmployees;
  }

  public int getMinEmployees() {
    return minEmployees;
  }

  public int getMaxEmployees() {
    return maxEmployees;
  }

  /**
   * Register an employee to the course
   */
  public void registerEmployee() {
    if (!isCourseFull()) {
      registeredEmployees++;
    }
  }

  /**
   * Check if course is full
   */
  public boolean isCourseFull() {
    return registeredEmployees >= maxEmployees;
  }

  /**
   * Check if course meets minimum registration
   */
  public boolean hasMinimumRegistrations() {
    return registeredEmployees >= minEmployees;
  }

  
  public void removeEmployee() {
    if (registeredEmployees > 0) {
      registeredEmployees--;
    }
  }
}
