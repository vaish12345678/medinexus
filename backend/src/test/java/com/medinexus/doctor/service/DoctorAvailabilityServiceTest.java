
package com.medinexus.doctor.service;

import com.medinexus.doctor.dto.DoctorAvailabilityRequestDto;
import com.medinexus.doctor.dto.DoctorAvailabilityResponseDto;
import com.medinexus.doctor.entity.DoctorAvailability;
import com.medinexus.doctor.repository.DoctorAvailabilityRepository;
import com.medinexus.user.entity.DoctorProfile;
import com.medinexus.user.entity.VerificationStatus;
import com.medinexus.user.repository.DoctorProfileRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DoctorAvailabilityServiceTest {

    @Mock
    private DoctorAvailabilityRepository availabilityRepository;

    @Mock
    private DoctorProfileRepository doctorProfileRepository;

    @InjectMocks
    private DoctorAvailabilityService availabilityService;

    @Test
    void addAvailability_shouldSaveAndReturnResponse() {

        // Arrange
        Long doctorId = 1L;

        DoctorProfile doctor = DoctorProfile.builder()
                .id(doctorId)
                .verificationStatus(VerificationStatus.VERIFIED)
                .build();

        DoctorAvailabilityRequestDto dto =
                DoctorAvailabilityRequestDto.builder()
                        .dayOfWeek(DayOfWeek.MONDAY)
                        .startTime(LocalTime.of(9, 0))
                        .endTime(LocalTime.of(17, 0))
                        .build();

        DoctorAvailability saved = DoctorAvailability.builder()
                .id(10L)
                .doctor(doctor)
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .active(true)
                .build();

        when(doctorProfileRepository.findById(doctorId))
                .thenReturn(Optional.of(doctor));

        when(availabilityRepository.save(any(DoctorAvailability.class)))
                .thenReturn(saved);

        // Act
        DoctorAvailabilityResponseDto response =
                availabilityService.addAvailability(doctorId, dto);

        // Assert
        assertNotNull(response);
        assertEquals(10L, response.getId());
        assertEquals(doctorId, response.getDoctorId());
        assertEquals(DayOfWeek.MONDAY, response.getDayOfWeek());
        assertEquals(LocalTime.of(9, 0), response.getStartTime());
        assertEquals(LocalTime.of(17, 0), response.getEndTime());
        assertTrue(response.getActive());

        verify(availabilityRepository, times(1))
                .save(any(DoctorAvailability.class));
    }



    @Test
    void addAvailability_shouldRejectUnverifiedDoctor() {

        Long doctorId = 1L;

        DoctorProfile doctor = DoctorProfile.builder()
                .id(doctorId)
                .verificationStatus(VerificationStatus.PENDING)
                .build();

        DoctorAvailabilityRequestDto dto =
                DoctorAvailabilityRequestDto.builder()
                        .dayOfWeek(DayOfWeek.MONDAY)
                        .startTime(LocalTime.of(9, 0))
                        .endTime(LocalTime.of(17, 0))
                        .build();

        when(doctorProfileRepository.findById(doctorId))
                .thenReturn(Optional.of(doctor));

        assertThrows(RuntimeException.class,
                () -> availabilityService.addAvailability(doctorId, dto));

        verify(availabilityRepository, never())
                .save(any(DoctorAvailability.class));
    }

    @Test
    void addAvailability_shouldRejectInvalidTimeRange() {

        Long doctorId = 1L;

        DoctorProfile doctor = DoctorProfile.builder()
                .id(doctorId)
                .verificationStatus(VerificationStatus.VERIFIED)
                .build();

        DoctorAvailabilityRequestDto dto =
                DoctorAvailabilityRequestDto.builder()
                        .dayOfWeek(DayOfWeek.MONDAY)
                        .startTime(LocalTime.of(18, 0))
                        .endTime(LocalTime.of(9, 0))
                        .build();

        when(doctorProfileRepository.findById(doctorId))
                .thenReturn(Optional.of(doctor));

        assertThrows(RuntimeException.class,
                () -> availabilityService.addAvailability(doctorId, dto));

        verify(availabilityRepository, never())
                .save(any(DoctorAvailability.class));
    }


    @Test
    void deleteAvailability_shouldRejectAnotherDoctorsRecord() {

        Long doctorId = 1L;
        Long availabilityId = 10L;

        DoctorProfile anotherDoctor = DoctorProfile.builder()
                .id(2L)
                .verificationStatus(VerificationStatus.VERIFIED)
                .build();

        DoctorAvailability availability = DoctorAvailability.builder()
                .id(availabilityId)
                .doctor(anotherDoctor)
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .active(true)
                .build();

        when(availabilityRepository.findById(availabilityId))
                .thenReturn(Optional.of(availability));

        assertThrows(RuntimeException.class,
                () -> availabilityService.deleteAvailability(
                        doctorId, availabilityId));

        verify(availabilityRepository, never())
                .delete(any(DoctorAvailability.class));
    }


}
