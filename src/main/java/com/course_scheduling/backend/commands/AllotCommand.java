package com.course_scheduling.backend.commands;

import java.util.List;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.CourseAllotmentService;
import com.course_scheduling.backend.utility.CommandValidator;

/**
 * Command used to allot courses for a given course offering.
 */
public class AllotCommand extends CommandValidator implements ICommand {

  private final CourseAllotmentService courseAllotmentService;

  /**
   * Creates AllotCommand with required RegistrationService.
   *
   * @param registrationService service used to perform course allotment
   */
  public AllotCommand(CourseAllotmentService courseAllotmentService) {
    this.courseAllotmentService = courseAllotmentService;
  }

  /**
   * Executes the ALLOT command.
   *
   * @param tokens command input tokens
   */
  @Override
  public void invoke(List<String> tokens) {
    executeCommand(tokens, Constants.COMMON_COMMAND_ARGS);
  }

  @Override
  protected void process(List<String> tokens) throws InputDataException {

    String courseOfferingId = getToken(tokens, Constants.ALLOT_INDEX);

    List<String> results = courseAllotmentService.allotmentConfirmList(courseOfferingId);

    // results.forEach(System.out::println);

    System.out.print(String.join("\n", results));
  }
}
