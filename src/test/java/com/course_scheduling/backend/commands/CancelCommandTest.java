package com.course_scheduling.backend.commands;

import com.course_scheduling.backend.commands.CancelCommand;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.CancelRegistrationService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CancelCommandTest {

  private CancelRegistrationService cancelRegistrationService;
  private CancelCommand cancelCommand;

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @BeforeEach
  void setUp() {

    cancelRegistrationService = mock(CancelRegistrationService.class);

    cancelCommand = new CancelCommand(cancelRegistrationService);

    System.setOut(new PrintStream(outContent));
  }

  @Test
  void testCourseCancelAccepted() throws InputDataException {

    String registrationId = "REG-COURSE-ANDY-JAVA";
    String expectedOutput = "REG-COURSE-ANDY-JAVA CANCEL_ACCEPTED";

    when(cancelRegistrationService.cancelRegistration(registrationId)).thenReturn(expectedOutput);

    cancelCommand.invoke(List.of("CANCEL", registrationId));

    verify(cancelRegistrationService).cancelRegistration(registrationId);

    assertEquals(expectedOutput, outContent.toString().trim());
  }

  @Test
  void testCourseCancelRejected() throws InputDataException {

    String registrationId = "REG-COURSE-WOO-JAVA";
    String expectedOutput = "REG-COURSE-WOO-JAVA CANCEL_REJECTED";

    when(cancelRegistrationService.cancelRegistration(registrationId)).thenReturn(expectedOutput);

    cancelCommand.invoke(List.of("CANCEL", registrationId));

    verify(cancelRegistrationService).cancelRegistration(registrationId);

    assertEquals(expectedOutput, outContent.toString().trim());
  }

  @Test
  void testCancelInputError() throws InputDataException {

    cancelCommand.invoke(List.of("CANCEL"));

    verify(cancelRegistrationService, never()).cancelRegistration(anyString());

    assertEquals("INPUT_DATA_ERROR", outContent.toString().trim());
  }

  @AfterEach
  void restoreStreams() {
    System.setOut(originalOut);
  }
}
