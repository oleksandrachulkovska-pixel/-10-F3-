package ua.edu.lab.dao;

import ua.edu.lab.model.Record;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RecordDAOImpl implements RecordDAO {

    private final Map<Integer, Record> records = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public void add(Record record) {
        record.setId(nextId++);
        records.put(record.getId(), record);
    }

    @Override
    public List<Record> getAll() {
        return new ArrayList<>(records.values());
    }

    @Override
    public boolean update(Record record) {
        if (!records.containsKey(record.getId())) {
            return false;
        }

        records.put(record.getId(), record);
        return true;
    }

    @Override
    public boolean delete(int id) {
        return records.remove(id) != null;
    }

    @Override
    public Record getById(int id) {
        return records.get(id);
    }
}