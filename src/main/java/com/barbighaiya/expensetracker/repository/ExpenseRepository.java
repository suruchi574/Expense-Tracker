package com.barbighaiya.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.barbighaiya.expensetracker.model.Expense;

@Repository
/*
 * @Repository: Marks this interface as a spring data repository*/
/*
 * JpaRepository<Expense, Long> : It is an Spring data JPA interface that provides
 * CRUD (create, read, update, delete ) operations and
 * More advanced querying capabilities
 * By extending JpaRepository ExpenseRepository inherits several methods
 * that can be used to interact with the database
 * Expense is type of entity and Long is type of entity's primary key
 * By extending JpaRepository ExpenseRepository inherits many method like
 * Save(), findById(),findAll(), deleteById(), count() etc. */
public interface ExpenseRepository extends JpaRepository<Expense, Long>{
	

}
