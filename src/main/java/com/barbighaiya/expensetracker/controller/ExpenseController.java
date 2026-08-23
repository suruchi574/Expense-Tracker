package com.barbighaiya.expensetracker.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.barbighaiya.expensetracker.model.Expense;
import com.barbighaiya.expensetracker.service.ExpenseService;

@Controller
/*
 * @Controller marks this class as a Spring MVC Controller.
 * It handles HTTP requests and returns views/pages.
 */
public class ExpenseController {

    @Autowired
    /*
     * @Autowired performs Dependency Injection.
     * Spring automatically provides the ExpenseService object.
     */
    private ExpenseService expenseService;


    @GetMapping("/")
    /*
     * Handles GET request for the home page.
     * Example: http://localhost:8080/
     */
    public String viewHomePage(Model model) {

        /*
         * Retrieves all expenses from the database
         * through the Service layer.
         */
        List<Expense> expenses = expenseService.getAllExpense();

        /*
         * Calculates the total amount of all expenses.
         *
         * stream() -> processes the expense list
         * map() -> extracts the amount from each expense
         * reduce() -> adds all amounts
         * BigDecimal.ZERO -> starting value
         */
        BigDecimal totalAmount = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        /*
         * Adds expenses to the Model so that the view
         * can access and display them.
         */
        model.addAttribute("expenses", expenses);

        /*
         * Adds the calculated total amount to the Model.
         */
        model.addAttribute("totalAmount", totalAmount);

        /*
         * Returns the name of the view to display.
         */
        return "index";
    }


    @GetMapping("/addExpense")
    /*
     * Displays the form used to add a new expense.
     */
    public String showAddExpensePage(Model model) {

        /*
         * Creates an empty Expense object for form binding.
         */
        Expense expense = new Expense();

        /*
         * Adds the empty Expense object to the Model.
         * The form can bind its fields to this object.
         */
        model.addAttribute("expense", expense);

        /*
         * Displays the add-expense view.
         */
        return "add-expense";
    }


    @PostMapping("/saveExpense")
    /*
     * Handles the form submission for creating a new expense.
     */
    public String saveExpense(
            @ModelAttribute("expense") Expense expense,
            Model model) {

        /*
         * @ModelAttribute binds form data to the Expense object.
         *
         * Then the expense is passed to the Service layer
         * which saves it into the database.
         */
        expenseService.saveExpense(expense);

        /*
         * Redirects to the home page after saving.
         * This prevents duplicate form submission on refresh.
         */
        return "redirect:/";
    }


    @GetMapping("/editExpense/{id}")
    /*
     * Displays the edit form for an existing expense.
     *
     * Example:
     * /editExpense/5
     *
     * Here, 5 is the expense ID.
     */
    public String showUpdateExpensePage(
            @PathVariable("id") long id,
            Model model) {

        /*
         * @PathVariable extracts the ID from the URL.
         *
         * The Service then retrieves the corresponding
         * expense from the database.
         */
        Expense expense = expenseService.getExpenseById(id);

        /*
         * Sends the existing expense to the update form.
         */
        model.addAttribute("expense", expense);

        /*
         * Displays the update-expense view.
         */
        return "update-expense";
    }


    @PostMapping("/updateExpense/{id}")
    /*
     * Handles the submission of the edit form.
     */
    public String updateExpense(
            @PathVariable("id") long id,
            @ModelAttribute("expense") Expense expense) {

        /*
         * Find the existing expense using its ID.
         */
        Expense existingExpense = expenseService.getExpenseById(id);

        /*
         * Update the existing expense with the new
         * description and amount submitted by the user.
         */
        existingExpense.setDescription(expense.getDescription());
        existingExpense.setAmount(expense.getAmount());

        /*
         * Save the updated entity.
         * JPA/Hibernate updates the existing database record.
         */
        expenseService.saveExpense(existingExpense);

        /*
         * Redirect back to the home page.
         */
        return "redirect:/";
    }


    @GetMapping("/deleteExpense/{id}")
    /*
     * Handles deletion of an expense.
     *
     * Example:
     * /deleteExpense/5
     */
    public String deleteExpense(@PathVariable("id") long id) {

        /*
         * Deletes the expense with the given ID
         * through the Service and Repository layers.
         */
        expenseService.deleteExpenseById(id);

        /*
         * Redirects back to the home page after deletion.
         */
        return "redirect:/";
    }
}