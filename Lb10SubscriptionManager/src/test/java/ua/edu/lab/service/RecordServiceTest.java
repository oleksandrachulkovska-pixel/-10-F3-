package ua.edu.lab.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.edu.lab.dao.RecordDAOImpl;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RecordServiceTest {

    private RecordService service;

    @BeforeEach
    void setUp() {
        service = new RecordService(new RecordDAOImpl());
    }

    @Test
    void addRecordTest() {
        service.addRecord("Ivan", "Premium", LocalDate.now().plusDays(10));

        assertEquals(1, service.getAllRecords().size());
    }

    @Test
    void idAssignedTest() {
        service.addRecord("Ivan", "Premium", LocalDate.now().plusDays(10));

        assertEquals(1, service.getAllRecords().get(0).getId());
    }

    @Test
    void emptyUsernameTest() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addRecord("", "Premium", LocalDate.now().plusDays(10)));
    }

    @Test
    void emptyTypeTest() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addRecord("Ivan", "", LocalDate.now().plusDays(10)));
    }

    @Test
    void nullDateTest() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addRecord("Ivan", "Premium", null));
    }

    @Test
    void pastDateTest() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addRecord("Ivan", "Premium", LocalDate.now()));
    }

    @Test
    void updateRecordTest() {
        service.addRecord("Ivan", "Basic", LocalDate.now().plusDays(10));

        boolean result = service.updateRecord(
                1, "Petro", "Premium", LocalDate.now().plusDays(20)
        );

        assertTrue(result);
        assertEquals("Petro", service.getRecordById(1).getUsername());
    }

    @Test
    void deleteRecordTest() {
        service.addRecord("Ivan", "Basic", LocalDate.now().plusDays(10));

        assertTrue(service.deleteRecord(1));
        assertEquals(0, service.getAllRecords().size());
    }

    @Test
    void updateMissingRecordTest() {
        assertFalse(service.updateRecord(
                100, "Ivan", "Premium", LocalDate.now().plusDays(10)
        ));
    }

    @Test
    void deleteMissingRecordTest() {
        assertFalse(service.deleteRecord(100));
    }
}