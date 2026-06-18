package com.course_scheduling.backend.commands;

import java.util.List;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.CancelRegistrationService;
import com.course_scheduling.backend.utility.CommandValidator;

/**
 * . Command used to cancel a course registration.
 */
public class CancelCommand extends CommandValidator implements ICommand {

  private final CancelRegistrationService cancelRegistrationService;

  /**
   * Creates CancelCommand with required RegistrationService.
   *
   * @param registrationService service used to cancel registrations
   */
  public CancelCommand(CancelRegistrationService cancelRegistrationService) {
    this.cancelRegistrationService = cancelRegistrationService;
  }

  /**
   * Executes the CANCEL command.
   *
   * @param tokens command input tokens
   */
  @Override
  public void invoke(List<String> tokens) {
    executeCommand(tokens, Constants.COMMON_COMMAND_ARGS);
  }

  @Override
  protected void process(List<String> tokens) throws InputDataException {

    String registrationId = getToken(tokens, Constants.REGISTER_ID_INDEX);

    String result = cancelRegistrationService.cancelRegistration(registrationId);

    System.out.println(result);
  }
}
