package com.course_scheduling.backend.commands;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.course_scheduling.backend.commands.AddCourseOfferingCommand;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.services.CourseOfferingService;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AddCourseOfferingCommandTest {

  private CourseOfferingService courseOfferingService;
  private AddCourseOfferingCommand addCourseOfferingCommand;

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @BeforeEach
  void setUp() {

    courseOfferingService = mock(CourseOfferingService.class);
    addCourseOfferingCommand = new AddCourseOfferingCommand(courseOfferingService);

    System.setOut(new PrintStream(outContent));
  }
  
  @Test
  void testAddCourseOfferingJAMES() throws InputDataException{

    String courseName = "JAVA";
    String instructorName = "JAMES";
    String date = "15062022";

    String expected = "OFFERING-JAVA-JAMES";

    when(courseOfferingService.addCourseOffering(any())).thenReturn(expected);

    addCourseOfferingCommand
        .invoke(List.of("ADD-COURSE-OFFERING", courseName, instructorName, date, "1", "2"));
        
    verify(courseOfferingService).addCourseOffering(any());

    assertEquals(expected, outContent.toString().trim());
  }
  
  @Test
  void testAddCourseOfferingInputDataError() throws InputDataException{

    addCourseOfferingCommand.invoke(List.of("ADD-COURSE-OFFERING", "JAVA"));
    
    verify(courseOfferingService, never()).addCourseOffering(any());

    assertEquals("INPUT_DATA_ERROR", outContent.toString().trim());
  }
  
  @Test
  void testAddCourseOfferingWOODY() throws InputDataException{

    String courseName = "KUBERNETES";
    String instructorName = "WOODY";
    String date = "16062022";

    String expected = "OFFERING-KUBERNETES-WOODY";

    when(courseOfferingService.addCourseOffering(any())).thenReturn(expected);

    addCourseOfferingCommand
        .invoke(List.of("ADD-COURSE-OFFERING", courseName, instructorName, date, "2", "5"));
        
    verify(courseOfferingService).addCourseOffering(any());

    assertEquals(expected, outContent.toString().trim());
  }

  @AfterEach
  void restoreStreams() {
    System.setOut(originalOut);
  }
}
