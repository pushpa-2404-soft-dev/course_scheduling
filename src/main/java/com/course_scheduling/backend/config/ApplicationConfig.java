package com.course_scheduling.backend.config;

import com.course_scheduling.backend.commands.AddCourseOfferingCommand;
import com.course_scheduling.backend.commands.AllotCommand;
import com.course_scheduling.backend.commands.CancelCommand;
import com.course_scheduling.backend.commands.RegisterCommand;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.repository.CourseOfferingRepositoryImpl;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;
import com.course_scheduling.backend.repository.IRegistrationRepository;
import com.course_scheduling.backend.repository.RegistrationRepositoryImpl;
import com.course_scheduling.backend.services.CancelRegistrationService;
import com.course_scheduling.backend.services.CourseAllotmentService;
import com.course_scheduling.backend.services.CourseOfferingService;
import com.course_scheduling.backend.services.RegistrationService;
import com.course_scheduling.backend.utility.CommandInvoker;

public class ApplicationConfig {

  private final CommandInvoker commandInvoker = new CommandInvoker();

  public CommandInvoker buildCommandInvoker() {

    registerCommands();

    return commandInvoker;
  }

  private void registerCommands() {

    ICourseOfferingRepository iCourseOfferingRepository = createCourseRepository();
    IRegistrationRepository iRegistrationRepository = createRegistrationRepository();

    registerServices(iCourseOfferingRepository, iRegistrationRepository);
  }

  private ICourseOfferingRepository createCourseRepository() {
    return new CourseOfferingRepositoryImpl();
  }

  private IRegistrationRepository createRegistrationRepository() {
    return new RegistrationRepositoryImpl();
  }

  private void registerServices(ICourseOfferingRepository iCourseOfferingRepository,
      IRegistrationRepository iRegistrationRepository) {

    CourseOfferingService courseOfferingService =
        new CourseOfferingService(iCourseOfferingRepository);

    RegistrationService registrationService =
        new RegistrationService(iRegistrationRepository, iCourseOfferingRepository);

    CourseAllotmentService courseAllotmentService =
        new CourseAllotmentService(iRegistrationRepository, iCourseOfferingRepository);

    CancelRegistrationService cancelRegistrationService =
        new CancelRegistrationService(iRegistrationRepository, iCourseOfferingRepository);

    registerCommandsToInvoker(courseOfferingService, registrationService, courseAllotmentService,
        cancelRegistrationService);
  }

  private void registerCommandsToInvoker(CourseOfferingService courseOfferingService,
      RegistrationService registrationService, CourseAllotmentService courseAllotmentService,
      CancelRegistrationService cancelRegistrationService) {

    commandInvoker.register(Constants.ADD_COURSE_OFFERING_CLI,
        new AddCourseOfferingCommand(courseOfferingService));

    commandInvoker.register(Constants.REGISTER_CLI, new RegisterCommand(registrationService));

    commandInvoker.register(Constants.ALLOT_CLI, new AllotCommand(courseAllotmentService));

    commandInvoker.register(Constants.CANCEL_CLI, new CancelCommand(cancelRegistrationService));
  }
}
