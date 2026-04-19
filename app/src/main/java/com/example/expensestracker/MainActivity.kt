package com.example.expensestracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCard
import androidx.compose.material.icons.filled.AirplanemodeActive
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensestracker.data.Expense
import com.example.expensestracker.data.ExpenseViewModel
import com.example.expensestracker.data.TransactionType
import com.example.expensestracker.ui.theme.ExpensesTrackerTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpensesTrackerTheme {
                ExpenseApp()
            }
        }
    }
}

@Composable
fun ExpenseApp(viewModel: ExpenseViewModel = viewModel()) {
    var currentScreen by remember { mutableStateOf("Dashboard") }
    var showAddTransaction by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Transactions") },
                    label = { Text("Transactions") },
                    selected = currentScreen == "Transactions",
                    onClick = { currentScreen = "Transactions" }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") },
                    label = { Text("Dashboard") },
                    selected = currentScreen == "Dashboard",
                    onClick = { currentScreen = "Dashboard" }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") },
                    selected = currentScreen == "Settings",
                    onClick = { currentScreen = "Settings" }
                )
            }
        },
        floatingActionButton = {
            if (currentScreen != "Settings") {
                FloatingActionButton(
                    onClick = { showAddTransaction = true },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White,
                    shape = CircleShape
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Transaction")
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "Dashboard" -> DashboardScreen(
                    viewModel = viewModel,
                    onSeeAllClick = { currentScreen = "Transactions" }
                )
                "Transactions" -> {
                    val expenses by viewModel.allExpenses.collectAsState(initial = emptyList())
                    TransactionsScreen(expenses, onDelete = { viewModel.deleteExpense(it) })
                }
                "Settings" -> SettingsScreen()
            }
        }

        if (showAddTransaction) {
            AddTransactionDialog(
                onDismiss = { showAddTransaction = false },
                onSave = { title, amount, category, type, notes, date ->
                    viewModel.addExpense(title, amount, category, type, notes, date)
                    showAddTransaction = false
                }
            )
        }
    }
}

@Composable
fun DashboardScreen(viewModel: ExpenseViewModel, onSeeAllClick: () -> Unit) {
    val expenses by viewModel.allExpenses.collectAsState(initial = emptyList())
    val totalIncome by viewModel.totalIncome.collectAsState(initial = 0.0)
    val totalExpenses by viewModel.totalExpenses.collectAsState(initial = 0.0)
    val balance by viewModel.balance.collectAsState(initial = 0.0)
    val categoryBreakdown by viewModel.expensesByCategory.collectAsState(initial = emptyMap())

    DashboardContent(
        expenses = expenses,
        totalIncome = totalIncome,
        totalExpenses = totalExpenses,
        balance = balance,
        categoryBreakdown = categoryBreakdown,
        onSeeAllClick = onSeeAllClick,
        onDeleteExpense = { viewModel.deleteExpense(it) }
    )
}

@Composable
fun DashboardContent(
    expenses: List<Expense>,
    totalIncome: Double,
    totalExpenses: Double,
    balance: Double,
    categoryBreakdown: Map<String, Double>,
    onSeeAllClick: () -> Unit,
    onDeleteExpense: (Expense) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Dashboard",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = SimpleDateFormat("EEEE, MMM d", Locale.getDefault()).format(Date()),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryCard(
                    title = "Income",
                    amount = totalIncome,
                    color = Color(0xFFE8F5E9),
                    contentColor = Color(0xFF2E7D32),
                    icon = Icons.Default.ArrowDownward,
                    modifier = Modifier.weight(1f)
                )
                SummaryCard(
                    title = "Expenses",
                    amount = totalExpenses,
                    color = Color(0xFFFFEBEE),
                    contentColor = Color(0xFFC62828),
                    icon = Icons.Default.ArrowUpward,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            BalanceCard(balance = balance, totalIncome = totalIncome, totalExpenses = totalExpenses)
        }

        item {
            Text(
                text = "Category Breakdown",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(categoryBreakdown.toList()) { (category, amount) ->
            CategoryProgressItem(category, amount, totalExpenses)
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Transactions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                TextButton(onClick = onSeeAllClick) {
                    Text("See All")
                }
            }
        }

        items(expenses.take(5)) { expense ->
            TransactionItem(expense, onDelete = { onDeleteExpense(expense) })
        }
    }
}


@Composable
fun SummaryCard(
    title: String,
    amount: Double,
    color: Color,
    contentColor: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = title, color = contentColor, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(contentColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = String.format(Locale.getDefault(), "$%.2f", amount),
                color = contentColor,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BalanceCard(balance: Double, totalIncome: Double, totalExpenses: Double) {
    val progress = if (totalIncome > 0) (totalIncome - totalExpenses).coerceAtLeast(0.0) / totalIncome else 0.0
    val savedPercentage = (progress * 100).toInt()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F7FF)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Current Balance", color = Color(0xFF1565C0), style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.CreditCard, contentDescription = null, tint = Color(0xFF1565C0))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = String.format(Locale.getDefault(), "$%.2f", balance),
                color = Color(0xFF1565C0),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            LinearProgressIndicator(
                progress = { progress.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = Color(0xFF1E88E5),
                trackColor = Color(0xFFFFCDD2)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$savedPercentage% of income saved",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun CategoryProgressItem(category: String, amount: Double, total: Double) {
    val progress = if (total > 0) amount / total else 0.0
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = category, style = MaterialTheme.typography.bodyMedium)
            Text(text = String.format(Locale.getDefault(), "$%.2f", amount), fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape),
            color = Color(0xFFE91E63),
            trackColor = Color(0xFFF5F5F5)
        )
    }
}

val categories = listOf(
    "Food", "Groceries", "Transport", "Shopping", "Entertainment", 
    "Health", "Utilities", "Education", "Rent", "Insurance", 
    "Travel", "Salary", "Gift", "Investment", "Others"
)

@Composable
fun TransactionItem(expense: Expense, onDelete: () -> Unit = {}) {
    val isIncome = expense.type == TransactionType.INCOME
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showNotes by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Transaction") },
            text = { Text("Are you sure you want to delete '${expense.title}'?") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete()
                    showDeleteDialog = false
                }) { Text("Delete", color = Color.Red) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { if (expense.notes.isNotBlank()) showNotes = !showNotes },
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(modifier = Modifier.padding(vertical = 4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            if (isIncome) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    val icon = when (expense.category) {
                        "Food" -> Icons.Default.Restaurant
                        "Groceries" -> Icons.Default.ShoppingCart
                        "Transport" -> Icons.Default.DirectionsCar
                        "Shopping" -> Icons.Default.ShoppingBag
                        "Entertainment" -> Icons.Default.Movie
                        "Health" -> Icons.Default.MedicalServices
                        "Utilities" -> Icons.Default.Lightbulb
                        "Education" -> Icons.Default.School
                        "Rent" -> Icons.Default.Apartment
                        "Insurance" -> Icons.Default.VerifiedUser
                        "Travel" -> Icons.Default.AirplanemodeActive
                        "Salary" -> Icons.Default.Payments
                        "Gift" -> Icons.Default.CardGiftcard
                        "Investment" -> Icons.AutoMirrored.Filled.TrendingUp
                        else -> if (isIncome) Icons.Default.AddCard else Icons.AutoMirrored.Filled.ReceiptLong
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isIncome) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = expense.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = "${expense.category} • ${SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(expense.date))}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = (if (isIncome) "+ " else "- ") + String.format(Locale.getDefault(), "$%.2f", expense.amount),
                        fontWeight = FontWeight.Bold,
                        color = if (isIncome) Color(0xFF2E7D32) else Color(0xFFC62828),
                        style = MaterialTheme.typography.titleMedium
                    )
                    IconButton(
                        onClick = { showDeleteDialog = true },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Gray.copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
                    }
                }
            }
            if (showNotes && expense.notes.isNotBlank()) {
                Text(
                    text = expense.notes,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 64.dp, top = 4.dp, bottom = 8.dp)
                )
            }
        }
    }
}

@Composable
fun TransactionsScreen(expenses: List<Expense>, onDelete: (Expense) -> Unit = {}) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredExpenses = expenses.filter {
        it.title.contains(searchQuery, ignoreCase = true) || it.category.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Transactions",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search transactions") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF5F5F5),
                focusedContainerColor = Color(0xFFF5F5F5),
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent
            )
        )
        Spacer(modifier = Modifier.height(24.dp))

        if (filteredExpenses.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.Inbox,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = Color.LightGray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("No transactions yet.", color = Color.Gray)
                Text("Add your first transaction!", color = Color.Gray)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filteredExpenses) { expense ->
                    TransactionItem(expense, onDelete = { onDelete(expense) })
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionDialog(
    onDismiss: () -> Unit,
    onSave: (String, Double, String, TransactionType, String, Long) -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        AddTransactionContent(onDismiss = onDismiss, onSave = onSave)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionContent(
    onDismiss: () -> Unit,
    onSave: (String, Double, String, TransactionType, String, Long) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Food") }
    var type by remember { mutableStateOf(TransactionType.EXPENSE) }
    var notes by remember { mutableStateOf("") }
    var date by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var expanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = date)

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    date = datePickerState.selectedDateMillis ?: System.currentTimeMillis()
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .padding(bottom = 32.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onDismiss) { Text("Cancel") }
            Text("Add Transaction", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            TextButton(onClick = {
                if (title.isNotBlank() && amount.isNotBlank()) {
                    onSave(title, amount.toDoubleOrNull() ?: 0.0, category, type, notes, date)
                }
            }) { Text("Save") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = type == TransactionType.EXPENSE,
                onClick = { type = TransactionType.EXPENSE },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
            ) { Text("Expense") }
            SegmentedButton(
                selected = type == TransactionType.INCOME,
                onClick = { type = TransactionType.INCOME },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
            ) { Text("Income") }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("DETAILS", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            prefix = { Text("$ ") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = category,
                onValueChange = {},
                readOnly = true,
                label = { Text("Category") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                categories.forEach { selectionOption ->
                    DropdownMenuItem(
                        text = { Text(selectionOption) },
                        onClick = {
                            category = selectionOption
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(date)),
            onValueChange = {},
            readOnly = true,
            label = { Text("Date") },
            trailingIcon = { IconButton(onClick = { showDatePicker = true }) { Icon(Icons.Default.CalendarToday, null) } },
            modifier = Modifier.fillMaxWidth().clickable { showDatePicker = true },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))
        Text("NOTES (OPTIONAL)", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            shape = RoundedCornerShape(12.dp)
        )
    }
}


@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        SettingsGroup(title = "General") {
            SettingsItem(icon = Icons.Default.Language, title = "Language", subtitle = "English")
            SettingsItem(icon = Icons.Default.CurrencyExchange, title = "Currency", subtitle = "USD ($)")
            SettingsItem(icon = Icons.Default.Notifications, title = "Notifications", showSwitch = true)
        }
        
        SettingsGroup(title = "Data Management") {
            SettingsItem(icon = Icons.Default.Backup, title = "Backup & Restore")
            SettingsItem(icon = Icons.Default.FileDownload, title = "Export to CSV")
            SettingsItem(icon = Icons.Default.DeleteForever, title = "Clear All Data", tint = Color.Red)
        }
        
        SettingsGroup(title = "About") {
            SettingsItem(icon = Icons.Default.Info, title = "Version", subtitle = "1.0.0")
            SettingsItem(icon = Icons.Default.Star, title = "Rate the App")
        }
    }
}

@Composable
fun SettingsGroup(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(content = content)
        }
    }
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    showSwitch: Boolean = false,
    tint: Color = Color.Black,
    onClick: () -> Unit = {}
) {
    var checked by remember { mutableStateOf(true) }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = tint.copy(alpha = 0.7f), modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge, color = tint)
            if (subtitle != null) {
                Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
        if (showSwitch) {
            Switch(checked = checked, onCheckedChange = { checked = it })
        } else {
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    val sampleExpenses = listOf(
        Expense(title = "Salary Credit", amount = 5000.0, category = "Salary", type = TransactionType.INCOME, date = System.currentTimeMillis()),
        Expense(title = "Netflix", amount = 15.99, category = "Entertainment", type = TransactionType.EXPENSE, date = System.currentTimeMillis()),
        Expense(title = "Rent", amount = 1200.0, category = "Rent", type = TransactionType.EXPENSE, date = System.currentTimeMillis()),
        Expense(title = "Starbucks", amount = 5.50, category = "Food", type = TransactionType.EXPENSE, date = System.currentTimeMillis())
    )
    val categoryBreakdown = mapOf("Rent" to 1200.0, "Entertainment" to 15.99, "Food" to 5.50)
    
    ExpensesTrackerTheme {
        DashboardContent(
            expenses = sampleExpenses,
            totalIncome = 5000.0,
            totalExpenses = 1221.49,
            balance = 3778.51,
            categoryBreakdown = categoryBreakdown,
            onSeeAllClick = {},
            onDeleteExpense = {}
        )
    }
}


@Preview(showBackground = true)
@Composable
fun TransactionItemPreview() {
    ExpensesTrackerTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Transaction Item Previews", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            TransactionItem(
                expense = Expense(
                    title = "Salary Credit",
                    amount = 5000.0,
                    category = "Salary",
                    type = TransactionType.INCOME,
                    date = System.currentTimeMillis()
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            TransactionItem(
                expense = Expense(
                    title = "Netflix Subscription",
                    amount = 15.99,
                    category = "Entertainment",
                    type = TransactionType.EXPENSE,
                    date = System.currentTimeMillis()
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            TransactionItem(
                expense = Expense(
                    title = "Starbucks Coffee",
                    amount = 5.50,
                    category = "Food",
                    type = TransactionType.EXPENSE,
                    date = System.currentTimeMillis()
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsPreview() {
    ExpensesTrackerTheme {
        SettingsScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun TransactionsPreview() {
    val sampleExpenses = listOf(
        Expense(title = "Salary", amount = 5000.0, category = "Salary", type = TransactionType.INCOME, date = System.currentTimeMillis()),
        Expense(title = "Groceries", amount = 150.0, category = "Groceries", type = TransactionType.EXPENSE, date = System.currentTimeMillis()),
        Expense(title = "Rent", amount = 1200.0, category = "Rent", type = TransactionType.EXPENSE, date = System.currentTimeMillis())
    )
    ExpensesTrackerTheme {
        TransactionsScreen(sampleExpenses)
    }
}

@Preview(showBackground = true)
@Composable
fun TransactionsEmptyPreview() {
    ExpensesTrackerTheme {
        TransactionsScreen(emptyList())
    }
}


@Preview(showBackground = true)
@Composable
fun AddTransactionPreview() {
    ExpensesTrackerTheme {
        AddTransactionContent(onDismiss = {}, onSave = { _, _, _, _, _, _ -> })
    }
}

@Preview(showBackground = true)
@Composable
fun DeleteDialogPreview() {
    ExpensesTrackerTheme {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            AlertDialog(
                onDismissRequest = { },
                title = { Text("Delete Transaction") },
                text = { Text("Are you sure you want to delete 'Starbucks Coffee'?") },
                confirmButton = {
                    TextButton(onClick = { }) { Text("Delete", color = Color.Red) }
                },
                dismissButton = {
                    TextButton(onClick = { }) { Text("Cancel") }
                }
            )
        }
    }
}




