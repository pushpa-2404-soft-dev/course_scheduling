package com.course_scheduling.backend.commands;

import java.util.List;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.exceptions.CourseFullException;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.RegistrationService;
import com.course_scheduling.backend.utility.CommandValidator;

/**
 * Command used to register an employee for a course offering.
 */
public class RegisterCommand extends CommandValidator implements ICommand {
  private final RegistrationService registrationService;

  /**
   * Creates RegisterCommand with required RegistrationService.
   *
   * @param registrationService service used for employee registration
   */
  public RegisterCommand(RegistrationService registrationService) {
    this.registrationService = registrationService;
  }

  /**
   * Executes the REGISTER command.
   *
   * @param tokens command input tokens
   */
  @Override
  public void invoke(List<String> tokens) {
    executeCommand(tokens, Constants.REGISTER_ARGS);
  }

  @Override
  protected void process(List<String> tokens) throws InputDataException, CourseFullException {

    String email = getToken(tokens, Constants.EMAIL_INDEX);
    String courseOfferingId = getToken(tokens, Constants.COURSE_ID_INDEX);

    String result = registrationService.registerToEmployee(email, courseOfferingId);

    System.out.println(result);
  }
}
