package com.course_scheduling.backend.commands;

import com.course_scheduling.backend.commands.RegisterCommand;
import com.course_scheduling.backend.exceptions.CourseFullException;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.RegistrationService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class RegisterCommandTest {

  private RegistrationService registrationService;
  private RegisterCommand registerCommand;

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @BeforeEach
  void setUp() {

    registrationService = mock(RegistrationService.class);
    registerCommand = new RegisterCommand(registrationService);

    System.setOut(new PrintStream(outContent));
  }

  @Test
  void testRegistrationANTY() throws InputDataException, CourseFullException {

    String email = "ANDY@GMAIL.COM";
    String offeringId = "OFFERING-JAVA-JAMES";

    String expected = "REG-COURSE-ANDY-JAVA ACCEPTED";

    when(registrationService.registerToEmployee(email, offeringId)).thenReturn(expected);

    registerCommand.invoke(List.of("REGISTER", email, offeringId));

    verify(registrationService).registerToEmployee(email, offeringId);

    assertEquals(expected, outContent.toString().trim());
  }

  @Test
  void testRegistrationWOO() throws InputDataException, CourseFullException {

    String email = "WOO@GMAIL.COM";
    String offeringId = "OFFERING-JAVA-JAMES";

    String expectedOutput = "REG-COURSE-WOO-JAVA ACCEPTED";

    when(registrationService.registerToEmployee(email, offeringId)).thenReturn(expectedOutput);

    registerCommand.invoke(List.of("REGISTER", email, offeringId));

    verify(registrationService).registerToEmployee(email, offeringId);

    assertEquals(expectedOutput, outContent.toString().trim());
  }

  @Test
  void testRegistrationCourseFull() throws InputDataException, CourseFullException {

    String email = "ALICE@GMAIL.COM";
    String offeringId = "OFFERING-JAVA-JAMES";

    String expectedOutput = "COURSE_FULL_ERROR";

    when(registrationService.registerToEmployee(email, offeringId))
        .thenThrow(new CourseFullException(expectedOutput));

    registerCommand.invoke(List.of("REGISTER", email, offeringId));

    verify(registrationService).registerToEmployee(email, offeringId);

    assertEquals(expectedOutput, outContent.toString().trim());
  }

  @Test
  void testRegistrationInputError() throws InputDataException, CourseFullException {

    registerCommand.invoke(List.of("REGISTER", "JON"));

    verify(registrationService, never()).registerToEmployee(anyString(), anyString());

    assertEquals("INPUT_DATA_ERROR", outContent.toString().trim());
  }

  @Test
  void testRegisterInputNull() throws InputDataException, CourseFullException {

    registerCommand.invoke(List.of("REGISTER"));

    verify(registrationService, never()).registerToEmployee(anyString(), anyString());

    assertEquals("INPUT_DATA_ERROR", outContent.toString().trim());
  }

  @AfterEach
  void restoreStreams() {
    System.setOut(originalOut);
  }
}
