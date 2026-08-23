package com.barbighaiya.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.barbighaiya.expensetracker.model.Expense;
import com.barbighaiya.expensetracker.repository.ExpenseRepository;

@Service
/*
 * @Service marks this class as a Spring Bean.
 * It tells Spring that this class contains business logic.
 * Spring creates and manages the object of this class.
 */
public class ExpenseService {

    @Autowired
    /*
     * @Autowired performs Dependency Injection.
     * Spring automatically provides the ExpenseRepository object here.
     * This allows the service to communicate with the database.
     */
    private ExpenseRepository expenseRepository;

    /*
     * Retrieves all expenses from the database.
     * findAll() is provided by Spring Data JPA.
     */
    public List<Expense> getAllExpense() {
        return expenseRepository.findAll();
    }

    /*
     * Saves an expense into the database.
     * save() is provided by Spring Data JPA.
     */
    public void saveExpense(Expense expense) {
        expenseRepository.save(expense);
    }

    /*
     * Finds an expense using its ID.
     * findById() returns an Optional.
     * orElse(null) returns the Expense if found,
     * otherwise it returns null.
     */
    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id).orElse(null);
    }

    /*
     * Deletes an expense using its ID.
     * deleteById() is provided by Spring Data JPA.
     */
    public void deleteExpenseById(Long id) {
        expenseRepository.deleteById(id);
    }
}

/*
 * Behind the scenes, Spring Data JPA/Hibernate performs
 * database operations similar to:
 *
 * SELECT * FROM expense;
 *
 * INSERT INTO expense (description, amount)
 * VALUES ('description_value', amount_value);
 *
 * SELECT * FROM expense WHERE id = ?;
 *
 * DELETE FROM expense WHERE id = ?;
 *
 * These operations are performed against the H2 database.
 */