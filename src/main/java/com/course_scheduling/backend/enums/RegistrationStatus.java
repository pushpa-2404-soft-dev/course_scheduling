package com.course_scheduling.backend.enums;

/**
 * Represents the status of a course registration.
 */
public enum RegistrationStatus {

  /** Registration is successfully accepted */
  ACCEPTED,

  /** Registration is confirmed after course allotment */
  CONFIRMED,

  /** Course is canceled due to insufficient registrations */
  COURSE_CANCELED,

  /** Registration cancellation request is accepted */
  CANCEL_ACCEPTED,

  /** Registration cancellation request is rejected */
  CANCEL_REJECTED
}
