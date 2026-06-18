package com.course_scheduling.backend.commands;

import com.course_scheduling.backend.commands.AllotCommand;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.CourseAllotmentService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AllotCommandTest {

  private CourseAllotmentService courseAllotmentService;
  private AllotCommand allotCommand;

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @BeforeEach
  void setUp() {

    courseAllotmentService = mock(CourseAllotmentService.class);

    allotCommand = new AllotCommand(courseAllotmentService);

    System.setOut(new PrintStream(outContent));
  }

  @Test
  void testCourseAllotmentConfirm() throws InputDataException {

    String offeringId = "OFFERING-JAVA-JAMES";

    List<String> serviceOutput = Arrays.asList(
        "REG-COURSE-ANDY-JAVA ANDY@GMAIL.COM OFFERING-JAVA-JAMES JAVA JAMES 15062022 CONFIRMED",
        "REG-COURSE-WOO-JAVA WOO@GMAIL.COM OFFERING-JAVA-JAMES JAVA JAMES 15062022 CONFIRMED");

    when(courseAllotmentService.allotmentConfirmList(offeringId)).thenReturn(serviceOutput);

    allotCommand.invoke(List.of("ALLOT", offeringId));

    verify(courseAllotmentService).allotmentConfirmList(offeringId);

    String expectedOutput =
        "REG-COURSE-ANDY-JAVA ANDY@GMAIL.COM OFFERING-JAVA-JAMES JAVA JAMES 15062022 CONFIRMED\n"
            + "REG-COURSE-WOO-JAVA WOO@GMAIL.COM OFFERING-JAVA-JAMES JAVA JAMES 15062022 CONFIRMED";

    assertEquals(expectedOutput, outContent.toString().trim());
  }

  @Test
  void testAllotInvalidInput() {

    allotCommand.invoke(List.of("ALLOT"));

    assertEquals("INPUT_DATA_ERROR", outContent.toString().trim());
  }

  @AfterEach
  void restoreStreams() {
    System.setOut(originalOut);
  }
}
