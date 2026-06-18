package com.course_scheduling.backend.services;

import com.course_scheduling.backend.enums.RegistrationStatus;
import com.course_scheduling.backend.exceptions.CourseFullException;
import com.course_scheduling.backend.exceptions.InputDataException;
import com.course_scheduling.backend.models.CourseOffering;
import com.course_scheduling.backend.models.Registration;
import com.course_scheduling.backend.repository.ICourseOfferingRepository;
import com.course_scheduling.backend.repository.IRegistrationRepository;
import com.course_scheduling.backend.repository.RegistrationRepositoryImpl;
import com.course_scheduling.backend.services.CancelRegistrationService;
import com.course_scheduling.backend.services.CourseAllotmentService;
import com.course_scheduling.backend.services.RegistrationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RegistrationServiceTest {

  private RegistrationService registrationService;
  private CourseAllotmentService courseAllotmentService;
  private CancelRegistrationService cancelRegistrationService;

  private IRegistrationRepository iregistrationRepository;
  private ICourseOfferingRepository icourseOfferingRepository;

  private CourseOffering courseOffering;

  @BeforeEach
  void setUp() {

    iregistrationRepository = mock(IRegistrationRepository.class);
    icourseOfferingRepository = mock(ICourseOfferingRepository.class);

    registrationService =
        new RegistrationService(iregistrationRepository, icourseOfferingRepository);

    courseAllotmentService =
        new CourseAllotmentService(iregistrationRepository, icourseOfferingRepository);

        cancelRegistrationService =
        new CancelRegistrationService(iregistrationRepository, icourseOfferingRepository);

    courseOffering = new CourseOffering("JAVA", "JAMES", "15062022", 1, 2);

    lenient().when(iregistrationRepository.isEmployeeAlreadyRegistered(any(), any()))
        .thenReturn(false);
  }

  @Test
  void testRegisterEmployeeAndy() throws InputDataException, CourseFullException {

    String email = "ANDY@GMAIL.COM";
    String courseOfferingId = "OFFERING-JAVA-JAMES";

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    String registrationResult = registrationService.registerToEmployee(email, courseOfferingId);

    verify(iregistrationRepository).saveRegistration(any(Registration.class));
    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);

    assertEquals("REG-COURSE-ANDY-JAVA ACCEPTED", registrationResult);
  }

  @Test
  void testRegisterEmployeeWoo() throws InputDataException, CourseFullException {

    String email = "WOO@GMAIL.COM";
    String courseOfferingId = "OFFERING-JAVA-JAMES";

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    String registrationResult = registrationService.registerToEmployee(email, courseOfferingId);

    verify(iregistrationRepository).saveRegistration(any(Registration.class));
    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);

    assertEquals("REG-COURSE-WOO-JAVA ACCEPTED", registrationResult);
  }

  @Test
  void testRegisterEmployeeCourseFull() {

    String email = "ALICE@GMAIL.COM";
    String courseOfferingId = "OFFERING-JAVA-JAMES";
    
    courseOffering.registerEmployee();
    courseOffering.registerEmployee();

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    CourseFullException exception = assertThrows(CourseFullException.class,
        () -> registrationService.registerToEmployee(email, courseOfferingId));

    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);

    assertEquals("COURSE_FULL_ERROR", exception.getMessage());
  }

  @Test
  void testRegisterEmployeeInvalidInputFormat() {

    InputDataException exception = assertThrows(InputDataException.class,
        () -> registrationService.registerToEmployee("", ""));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testCourseAllotmentConfirmed() throws InputDataException, CourseFullException {

    String courseOfferingId = "OFFERING-JAVA-JAMES";

    Registration reg1 = new Registration("ANDY@GMAIL.COM", courseOfferingId,
        courseOffering.getCourseName(), RegistrationStatus.ACCEPTED);

    Registration reg2 = new Registration("WOO@GMAIL.COM", courseOfferingId,
        courseOffering.getCourseName(), RegistrationStatus.ACCEPTED);

    List<Registration> registrations = new ArrayList<>();
    registrations.add(reg1);
    registrations.add(reg2);

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);
    when(iregistrationRepository.findByCourseOffering(courseOfferingId)).thenReturn(registrations);

    List<String> confirmResult = courseAllotmentService.allotmentConfirmList(courseOfferingId);

    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);
    verify(iregistrationRepository).findByCourseOffering(courseOfferingId);

    assertEquals(2, confirmResult.size());
    assertEquals(RegistrationStatus.CONFIRMED.toString(), confirmResult.get(0).split(" ")[6]);
  }

  @Test
  void testRegistrationCancelAccepted() throws InputDataException, CourseFullException {

    String registrationId = "REG-COURSE-ANDY-JAVA";

    Registration registration = new Registration("ANDY", "OFFERING-JAVA-JAMES",
        courseOffering.getCourseName(), RegistrationStatus.ACCEPTED);

    when(iregistrationRepository.findByRegistrationId(registrationId)).thenReturn(registration);

    String cacelAcceptResult = cancelRegistrationService.cancelRegistration(registrationId);

    verify(iregistrationRepository).findByRegistrationId(registrationId);

    assertEquals("REG-COURSE-ANDY-JAVA CANCEL_ACCEPTED", cacelAcceptResult);
  }

  @Test
  void testCancelRegistrationRejected() throws InputDataException, CourseFullException {

    String registrationId = "REG-COURSE-ANDY-JAVA";

    Registration registration = new Registration("ANDY", "OFFERING-JAVA-JAMES",
        courseOffering.getCourseName(), RegistrationStatus.CONFIRMED);

    when(iregistrationRepository.findByRegistrationId(registrationId)).thenReturn(registration);

    String cancelRejectResult = cancelRegistrationService.cancelRegistration(registrationId);

    verify(iregistrationRepository).findByRegistrationId(registrationId);

    assertEquals("REG-COURSE-ANDY-JAVA CANCEL_REJECTED", cancelRejectResult);
  }

  @Test
  void testDuplicateRegistration() {

    String email = "ANDY@GMAIL.COM";
    String courseOfferingId = "OFFERING-JAVA-JAMES";

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    when(iregistrationRepository.isEmployeeAlreadyRegistered(email, courseOfferingId))
        .thenReturn(true);

    InputDataException exception = assertThrows(InputDataException.class,
        () -> registrationService.registerToEmployee(email, courseOfferingId));

    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testInvalidCourseId() {

    String email = "ANDY@GMAIL.COM";
    String courseOfferingId = "INVALID-ID";

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(null);

    InputDataException exception = assertThrows(InputDataException.class,
        () -> registrationService.registerToEmployee(email, courseOfferingId));

    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testCancelAfterAllotment() throws InputDataException, CourseFullException {

    String registrationId = "REG-COURSE-ANDY-JAVA";

    Registration registration = new Registration("ANDY@GMAIL.COM", "OFFERING-JAVA-JAMES",
        courseOffering.getCourseName(), RegistrationStatus.CONFIRMED);

    when(iregistrationRepository.findByRegistrationId(registrationId)).thenReturn(registration);

    String result = cancelRegistrationService.cancelRegistration(registrationId);

    assertEquals("REG-COURSE-ANDY-JAVA CANCEL_REJECTED", result);
  }

  @Test
  void testCourseCancellationWhenMinEmpNotReached() throws InputDataException, CourseFullException {

    String courseOfferingId = "OFFERING-JAVA-JAMES";

    courseOffering = new CourseOffering("JAVA", "JAMES", "15062022", 3, 5);

    Registration reg1 = new Registration("ANDY@GMAIL.COM", "OFFERING-JAVA-JAMES",
        courseOffering.getCourseName(), RegistrationStatus.ACCEPTED);

    List<Registration> registrations = new ArrayList<>();
    registrations.add(reg1);

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    when(iregistrationRepository.findByCourseOffering(courseOfferingId)).thenReturn(registrations);

    List<String> result = courseAllotmentService.allotmentConfirmList(courseOfferingId);

    verify(icourseOfferingRepository).getCourseOffering(courseOfferingId);

    assertTrue(result.get(0).contains("COURSE_CANCELED"));
  }

  @Test
  void testCancelRegistrationNotFound() {

    String registrationId = "REG-COURSE-INVALID";

    when(iregistrationRepository.findByRegistrationId(registrationId)).thenReturn(null);

    InputDataException exception = assertThrows(InputDataException.class,
        () -> cancelRegistrationService.cancelRegistration(registrationId));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testRegisterEmployeeNullInput() {

    InputDataException exception = assertThrows(InputDataException.class,
        () -> registrationService.registerToEmployee(null, null));

    assertEquals("INPUT_DATA_ERROR", exception.getMessage());
  }

  @Test
  void testFindByRegistrationId() {

    IRegistrationRepository iRegistrationRepository = new RegistrationRepositoryImpl();

    Registration registration = new Registration("ANDY@GMAIL.COM", "OFFERING-JAVA-JAMES", "JAVA",
        RegistrationStatus.ACCEPTED);

    iRegistrationRepository.saveRegistration(registration);

    String generatedId = registration.getRegistrationId();

    Registration registrationId = iRegistrationRepository.findByRegistrationId(generatedId);

    assertNotNull(registrationId);
  }

  @Test
  void testCourseAllotmentNoRegistrations() throws Exception {

    String courseOfferingId = "OFFERING-JAVA-JAMES";

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    when(iregistrationRepository.findByCourseOffering(courseOfferingId))
        .thenReturn(new ArrayList<>());

    List<String> result = courseAllotmentService.allotmentConfirmList(courseOfferingId);

    assertTrue(result.isEmpty());
  }

  @Test
  void testCancelRegistrationAcceptedStatus() throws Exception {

    String registrationId = "REG-COURSE-TEST-JAVA";

    Registration registration = new Registration("TEST@MAIL.COM", "OFFERING-JAVA-JAMES", "JAVA",
        RegistrationStatus.ACCEPTED);

    when(iregistrationRepository.findByRegistrationId(registrationId)).thenReturn(registration);

    String result = cancelRegistrationService.cancelRegistration(registrationId);

    assertEquals("REG-COURSE-TEST-JAVA CANCEL_ACCEPTED", result);
  }

@Test
void testRegisterEmployeeCourseNotFound() {

when(icourseOfferingRepository.getCourseOffering("OFFERING-INVALID")).thenReturn(null);

InputDataException exception = assertThrows(InputDataException.class,
() -> registrationService.registerToEmployee("TEST@MAIL.COM", "OFFERING-INVALID"));

assertEquals("INPUT_DATA_ERROR", exception.getMessage());
}

  @Test
  void testCourseAllotmentRegistrationsNull() throws Exception {

    String courseOfferingId = "OFFERING-JAVA-JAMES";

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    when(iregistrationRepository.findByCourseOffering(courseOfferingId)).thenReturn(null);

    List<String> result = courseAllotmentService.allotmentConfirmList(courseOfferingId);

    assertTrue(result.isEmpty());
  }

  @Test
  void testCourseAllotmentSkipCancelledRegistration() throws Exception {

    String courseOfferingId = "OFFERING-JAVA-JAMES";

    Registration reg1 = new Registration("ANDY@GMAIL.COM", courseOfferingId,
        courseOffering.getCourseName(), RegistrationStatus.CANCEL_ACCEPTED);

    List<Registration> registrations = new ArrayList<>();
    registrations.add(reg1);

    when(icourseOfferingRepository.getCourseOffering(courseOfferingId)).thenReturn(courseOffering);

    when(iregistrationRepository.findByCourseOffering(courseOfferingId)).thenReturn(registrations);

    List<String> result = courseAllotmentService.allotmentConfirmList(courseOfferingId);

    assertTrue(result.isEmpty());
  }

  @Test
  void testCancelRegistrationOfferingNull() throws Exception {

    String registrationId = "REG-COURSE-ANDY-JAVA";

    Registration registration = new Registration("ANDY@GMAIL.COM", "OFFERING-JAVA-JAMES", "JAVA",
        RegistrationStatus.ACCEPTED);

    when(iregistrationRepository.findByRegistrationId(registrationId)).thenReturn(registration);

    when(icourseOfferingRepository.getCourseOffering("OFFERING-JAVA-JAMES")).thenReturn(null);

    String result = cancelRegistrationService.cancelRegistration(registrationId);

    assertEquals("REG-COURSE-ANDY-JAVA CANCEL_ACCEPTED", result);
  }

}
