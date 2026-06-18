package com.course_scheduling.backend.exceptions;

import java.util.Objects;
import com.course_scheduling.backend.constants.Constants;

/**
 * Handles exceptions globally for the application. Prints the appropriate error message to the
 * console.
 */
public final class GlobalExceptionHandler {

  /**
   * Handles the given exception and prints the error message.
   *
   * @param e exception thrown during application execution
   */
  public static void handleException(Exception e) {
    if (!Objects.isNull(e.getMessage())) {
      System.out.println(e.getMessage());
    } else {
      System.out.println(Constants.INPUT_DATA_ERROR);
    }
  }
}
