package com.barbighaiya.expensetracker.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
/*
 * @Entity tells JPA/Hibernate:
 * This Expense class represents a table in the database.*/

public class Expense {

	@Id
	/*
	 * @Id tells Hibernate:
	 * This field is the primary key of the table.*/
	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	/*This tells Hibernate:
	 * Don't make me manually provide the ID. Let the database generate it automatically*/
	
	private String description;
	private BigDecimal amount;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	
}
