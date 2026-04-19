package com.example.expensestracker.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val expenseDao: ExpenseDao = ExpenseDatabase.getDatabase(application).expenseDao()
    val allExpenses: Flow<List<Expense>> = expenseDao.getAllExpenses()

    val totalIncome: Flow<Double> = allExpenses.map { expenses ->
        expenses.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
    }

    val totalExpenses: Flow<Double> = allExpenses.map { expenses ->
        expenses.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
    }

    val balance: Flow<Double> = allExpenses.map { expenses ->
        expenses.sumOf { if (it.type == TransactionType.INCOME) it.amount else -it.amount }
    }

    val expensesByCategory: Flow<Map<String, Double>> = allExpenses.map { expenses ->
        expenses.filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .mapValues { entry -> entry.value.sumOf { it.amount } }
    }

    private val _selectedPeriod = MutableStateFlow("Week")
    val selectedPeriod: StateFlow<String> = _selectedPeriod.asStateFlow()

    fun setSelectedPeriod(period: String) {
        _selectedPeriod.value = period
    }

    fun addExpense(title: String, amount: Double, category: String, type: TransactionType = TransactionType.EXPENSE, notes: String = "", date: Long = System.currentTimeMillis()) {
        viewModelScope.launch {
            val newExpense = Expense(
                title = title,
                amount = amount,
                category = category,
                type = type,
                notes = notes,
                date = date
            )
            expenseDao.insertExpense(newExpense)
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            expenseDao.deleteExpense(expense)
        }
    }
}
