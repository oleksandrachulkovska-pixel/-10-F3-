package ua.edu.lab.service;

import ua.edu.lab.dao.RecordDAO;
import ua.edu.lab.model.Record;

import java.time.LocalDate;
import java.util.List;

public class RecordService {

    private final RecordDAO recordDAO;

    public RecordService(RecordDAO recordDAO) {
        this.recordDAO = recordDAO;
    }

    public void addRecord(String username, String subscriptionType, LocalDate endDate) {
        validate(username, subscriptionType, endDate);

        Record record = new Record(username.trim(), subscriptionType.trim(), endDate);
        recordDAO.add(record);
    }

    public List<Record> getAllRecords() {
        return recordDAO.getAll();
    }

    public boolean updateRecord(int id, String username,
                                String subscriptionType, LocalDate endDate) {

        validate(username, subscriptionType, endDate);

        Record record = new Record(id, username.trim(), subscriptionType.trim(), endDate);
        return recordDAO.update(record);
    }

    public boolean deleteRecord(int id) {
        return recordDAO.delete(id);
    }

    public Record getRecordById(int id) {
        return recordDAO.getById(id);
    }

    private void validate(String username, String subscriptionType, LocalDate endDate) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я користувача не може бути порожнім.");
        }

        if (subscriptionType == null || subscriptionType.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип підписки не може бути порожнім.");
        }

        if (endDate == null) {
            throw new IllegalArgumentException("Дата завершення не вказана.");
        }

        if (!endDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Дата завершення підписки має бути пізніше поточної дати."
            );
        }
    }
}