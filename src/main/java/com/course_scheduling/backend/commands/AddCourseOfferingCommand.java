package com.course_scheduling.backend.commands;

import java.util.List;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.services.CourseOfferingService;
import com.course_scheduling.backend.utility.CommandValidator;

/**
 * Command to add a new course offering.
 */
public class AddCourseOfferingCommand extends CommandValidator implements ICommand {

  private final CourseOfferingService courseOfferingService;

  /**
   * Creates AddCourseOfferingCommand with required service.
   *
   * @param courseOfferingService service used to create course offerings
   */
  public AddCourseOfferingCommand(CourseOfferingService courseOfferingService) {
    this.courseOfferingService = courseOfferingService;
  }

  /**
   * Executes the ADD-COURSE-OFFERING command.
   *
   * @param tokens input command tokens
   */
  @Override
  public void invoke(List<String> tokens) {
    executeCommand(tokens, Constants.ADD_COURSE_ARGS);
  }

  @Override
  protected void process(List<String> tokens)throws InputDataException {

    String courseName = getToken(tokens, Constants.COURSE_NAME_INDEX);
    String instructorName = getToken(tokens, Constants.INSTRUCTOR_INDEX);
    String date = getToken(tokens, Constants.DATE_INDEX);

    int minEmployees = Integer.parseInt(getToken(tokens, Constants.MIN_EMP_INDEX));

    int maxEmployees = Integer.parseInt(getToken(tokens, Constants.MAX_EMP_INDEX));

    CourseOffering offering =
        new CourseOffering(courseName, instructorName, date, minEmployees, maxEmployees);

    String result = courseOfferingService.addCourseOffering(offering);

    System.out.println(result);
  }
}
