// Personal Expense Tracker: JavaScript builtin objects, map,set, and npm packages only

const readline = require("readline-sync");

// Map stores expenses: id -> {amount, category}
let expenses = new Map();

// Set stores unique categories
let categories = new Set();

function addExpense(id, amount, category) {
    expenses.set(id, {amount, category });
    categories.add(category);
    console.log("Expense added!");
}

function showExpenses() {
    console.log("\nAll Expenses:");
    for (let [id, data] of expenses) {
        console.log(id, data.amount, data.category);
    }
}

function showCategories() {
    console.log("\nCategories:");
    for (let c of categories) {
        console.log(c);
    }
}

function totalExpenses() {
    let total = 0;
    for (let e of expenses.values()) {
        total += e.amount;
    }
    console.log("\nTotal:", total);
}

// Simple menu loop
while (true) {
    console.log("\n1.Add  2.Show  3.Categories  4.Total  5.Exit");
    let choice = readline.question("Enter choice: ");

    if (choice === "1") {
        let id = readline.question("ID: ");
        let amt = parseFloat(readline.question("Amount: "));
        let cat = readline.question("Category: ");
        addExpense(id, amt, cat);
        
    } else if (choice === "2") {
        showExpenses();
    } else if (choice === "3") {
        showCategories();
    } else if (choice === "4") {
        totalExpenses();
    } else if (choice === "5") {
        console.log("Bye!");
        break;
    } else {
        console.log("Invalid choice");
    }
}