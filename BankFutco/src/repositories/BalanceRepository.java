package repositories;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.Balance;

public class BalanceRepository {

    private final Map<String, Balance> database = new HashMap<>();

    public Balance save(Balance balance) {
        // Usamos la fecha como ID (date.toString())
        String id = balance.getDate().toString();
        database.put(id, balance);
        return balance;
    }

    public Optional<Balance> findById(String id) {
        return Optional.ofNullable(database.get(id));
    }

    public Optional<Balance> findById(String id, LocalDate date) {
        return Optional.ofNullable(database.get(id));
    }

    public List<Balance> findAll() {
        return new ArrayList<>(database.values());
    }

    public boolean deleteById(String id) {
        return database.remove(id) != null;
    }

    public boolean deleteById(String id, LocalDate date) {
        return database.remove(id) != null;
    }
}
