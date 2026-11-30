package ua.edu.lab.dao;

import ua.edu.lab.model.Record;

import java.util.List;

public interface RecordDAO {

    void add(Record record);

    List<Record> getAll();

    boolean update(Record record);

    boolean delete(int id);

    Record getById(int id);
}