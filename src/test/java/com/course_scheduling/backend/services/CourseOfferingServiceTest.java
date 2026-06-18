package com.course_scheduling.backend.services;

import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;
import com.course_scheduling.backend.services.CourseOfferingService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CourseOfferingServiceTest {

  private CourseOfferingService courseOfferingService;
  private ICourseOfferingRepository icourseOfferingRepository;

  @BeforeEach
  void setUp() {

    icourseOfferingRepository = mock(ICourseOfferingRepository.class);

    courseOfferingService = new CourseOfferingService(icourseOfferingRepository);

    lenient().when(icourseOfferingRepository.existsCourseOffering(any(), any(), any()))
        .thenReturn(false);
  }

  @Test
  void testAddCourseOfferingJava() throws InputDataException {

    String courseName = "JAVA";
    String instructorName = "JAMES";
    String date = "15062022";
    int minEmployees = 1;
    int maxEmployees = 2;

    String expectedOutput = "OFFERING-JAVA-JAMES";

    CourseOffering courseOffering =
        new CourseOffering(courseName, instructorName, date, minEmployees, maxEmployees);

    doNothing().when(icourseOfferingRepository).saveCourseOffering(any(CourseOffering.class));

    String courseOfferingId = courseOfferingService.addCourseOffering(courseOffering);

    verify(icourseOfferingRepository).saveCourseOffering(any(CourseOffering.class));

    assertEquals(expectedOutput, courseOfferingId);
  }

  @Test
  void testAddCourseOfferingInvalidInputFormat() {

    CourseOffering courseOffering = new CourseOffering("JAVA", "", "", 0, 0);

    Exception exception = assertThrows(Exception.class,
        () -> courseOfferingService.addCourseOffering(courseOffering));

    verify(icourseOfferingRepository, never()).saveCourseOffering(any(CourseOffering.class));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testAddCourseOfferingKubernetes() throws InputDataException {

    String courseName = "KUBERNETES";
    String instructorName = "WOODY";
    String date = "16062022";
    int minEmployees = 2;
    int maxEmployees = 5;

    String expectedOutput = "OFFERING-KUBERNETES-WOODY";

    doNothing().when(icourseOfferingRepository).saveCourseOffering(any(CourseOffering.class));

    CourseOffering courseOffering =
        new CourseOffering(courseName, instructorName, date, minEmployees, maxEmployees);

    String courseOfferingId = courseOfferingService.addCourseOffering(courseOffering);

    verify(icourseOfferingRepository).saveCourseOffering(any(CourseOffering.class));

    assertEquals(expectedOutput, courseOfferingId);
  }

  @Test
  void testDuplicateCourseOffering() {

    String courseName = "JAVA";
    String instructorName = "JAMES";
    String date = "15062022";
    int minEmployees = 1;
    int maxEmployees = 2;

    when(icourseOfferingRepository.existsCourseOffering(courseName, instructorName, date))
        .thenReturn(true);

    CourseOffering courseOffering =
        new CourseOffering(courseName, instructorName, date, minEmployees, maxEmployees);

    InputDataException exception = assertThrows(InputDataException.class,
        () -> courseOfferingService.addCourseOffering(courseOffering));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testMinEmployeesGreaterThanMaxEmployees() {

    CourseOffering courseOffering = new CourseOffering("JAVA", "JAMES", "15062022", 5, 2);

    InputDataException exception = assertThrows(InputDataException.class,
        () -> courseOfferingService.addCourseOffering(courseOffering));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testIncrementRegisterCount() {

    CourseOffering course = new CourseOffering("JAVA", "JAMES", "15062022", 1, 2);

    course.registerEmployee();

    assertEquals(1, course.getRegisteredEmployees());
  }

  @Test
  void testAddCourseOfferingNullCourse() {

    Exception exception =
        assertThrows(InputDataException.class, () -> courseOfferingService.addCourseOffering(null));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testAddCourseOfferingEmptyCourseName() {

    CourseOffering courseOffering = new CourseOffering("", "JAMES", "15062022", 1, 2);

    InputDataException exception = assertThrows(InputDataException.class,
        () -> courseOfferingService.addCourseOffering(courseOffering));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

@Test
void testAddCourseOfferingRepositoryDuplicate() {

when(icourseOfferingRepository.existsCourseOffering("JAVA","JAMES","15062022"))
.thenReturn(true);

CourseOffering courseOffering =
new CourseOffering("JAVA", "JAMES", "15062022", 1, 2);

InputDataException exception = assertThrows(InputDataException.class,
() -> courseOfferingService.addCourseOffering(courseOffering));

assertEquals("INPUT_DATA_ERROR", exception.getMessage());
}

  @Test
  void testRegisterCountMultipleTimes() {

    CourseOffering course = new CourseOffering("JAVA", "JAMES", "15062022", 1, 5);

    course.registerEmployee();
    course.registerEmployee();

    assertEquals(2, course.getRegisteredEmployees());
  }
}
