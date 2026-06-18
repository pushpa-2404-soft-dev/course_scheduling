package com.course_scheduling.backend.utility;

import java.util.List;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.exceptions.GlobalExceptionHandler;
import com.course_scheduling.backend.exceptions.InputDataException;

public abstract class CommandValidator {

  public final void executeCommand(List<String> tokens, int expectedSize) {

    try {
      validateTokenSize(tokens, expectedSize);
      process(tokens);
    } catch (Exception e) {
      GlobalExceptionHandler.handleException(e);
    }
  }

  private void validateTokenSize(List<String> tokens, int expected) throws InputDataException {

    if (tokens == null || tokens.size() != expected) {
      throw new InputDataException(Constants.INPUT_DATA_ERROR);
    }
  }

  protected String getToken(List<String> tokens, int index) {
    return tokens.get(index);
  }

  protected abstract void process(List<String> tokens) throws Exception;
}
