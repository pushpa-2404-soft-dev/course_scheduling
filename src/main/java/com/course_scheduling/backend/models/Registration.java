package com.course_scheduling.backend.models;

import com.course_scheduling.backend.enums.RegistrationStatus;

/**
 * Model representing a registration of an employee for a course offering.
 */
public class Registration {

  private final String id;
  private final String email;
  private final String courseOfferingId;
  private final String courseName;
  private RegistrationStatus status;

  /**
   * Constructor for creating a new registration.
   */
  public Registration(String email, String courseOfferId, String courseName,
      RegistrationStatus courseStatus) {

    this.email = email;
    this.courseOfferingId = courseOfferId;
    this.courseName = courseName;
    this.status = courseStatus;
    this.id = generateRegistrationId();
  }

  /**
   * Generates unique registration ID.
   */
  private String generateRegistrationId() {
    return "REG-COURSE-" + extractEmployeeName() + "-" + courseName.toUpperCase();
  }

  /**
   * Extract employee name from email.
   */
  private String extractEmployeeName() {
    return email.split("@")[0].trim().toUpperCase();
  }

  /** Returns registration ID */
  public String getRegistrationId() {
    return id;
  }

  /** Returns employee email */
  public String getEmail() {
    return email;
  }

  /** Returns course offering ID */
  public String getCourseOfferingId() {
    return courseOfferingId;
  }

  /** Returns course name */
  public String getCourseName() {
    return courseName;
  }

  /** Returns registration status */
  public RegistrationStatus getStatus() {
    return status;
  }

  /** Confirm course allotment */
  public void confirmRegistration() {
    this.status = RegistrationStatus.CONFIRMED;
  }

  /** Cancel course due to insufficient registrations */
  public void cancelCourse() {
    this.status = RegistrationStatus.COURSE_CANCELED;
  }

  /** Accept cancellation request */
  public void acceptCancellation() {
    this.status = RegistrationStatus.CANCEL_ACCEPTED;
  }

  /** Reject cancellation request */
  public void rejectCancellation() {
    this.status = RegistrationStatus.CANCEL_REJECTED;
  }
}
