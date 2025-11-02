package com.adcashpro.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.adcashpro.app.data.model.PaymentMethod
import com.adcashpro.app.data.repository.WithdrawalRepository
import com.adcashpro.app.ui.components.GradientButton
import com.adcashpro.app.viewmodel.WithdrawViewModel
import com.adcashpro.app.viewmodel.WithdrawalState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WithdrawScreen(
    onNavigateBack: () -> Unit,
    viewModel: WithdrawViewModel = hiltViewModel()
) {
    val user by viewModel.user.collectAsState()
    val withdrawalState by viewModel.withdrawalState.collectAsState()
    val selectedPaymentMethod by viewModel.selectedPaymentMethod.collectAsState()
    
    var amount by remember { mutableStateOf("") }
    var paymentDetails by remember { mutableStateOf("") }
    var showSuccessDialog by remember { mutableStateOf(false) }

    LaunchedEffect(withdrawalState) {
        if (withdrawalState is WithdrawalState.Success) {
            showSuccessDialog = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Withdraw Funds",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            user?.let { currentUser ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Available Balance",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "$${String.format("%.2f", currentUser.balance)}",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Withdrawal Amount",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount (USD)") },
                    placeholder = { Text("Minimum $${WithdrawalRepository.MINIMUM_WITHDRAWAL}") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    prefix = { Text("$") }
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Payment Method",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                PaymentMethod.values().forEach { method ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedPaymentMethod == method)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surface
                        ),
                        onClick = { viewModel.selectPaymentMethod(method) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedPaymentMethod == method,
                                onClick = { viewModel.selectPaymentMethod(method) }
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = method.name.replace("_", " "),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Payment Details",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                OutlinedTextField(
                    value = paymentDetails,
                    onValueChange = { paymentDetails = it },
                    label = { Text(getPaymentDetailsLabel(selectedPaymentMethod)) },
                    placeholder = { Text(getPaymentDetailsPlaceholder(selectedPaymentMethod)) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                if (withdrawalState is WithdrawalState.Error) {
                    Text(
                        text = (withdrawalState as WithdrawalState.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }
                
                GradientButton(
                    text = if (withdrawalState is WithdrawalState.Loading) "Processing..." else "Request Withdrawal",
                    onClick = {
                        val amountValue = amount.toDoubleOrNull() ?: 0.0
                        viewModel.requestWithdrawal(amountValue, paymentDetails)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = withdrawalState !is WithdrawalState.Loading &&
                            amount.isNotEmpty() &&
                            paymentDetails.isNotEmpty()
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "ℹ️ Important Information",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• Minimum withdrawal: $${WithdrawalRepository.MINIMUM_WITHDRAWAL}\n" +
                                    "• Processing time: 3-5 business days\n" +
                                    "• Ensure payment details are correct\n" +
                                    "• Withdrawals are processed manually",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = {
                showSuccessDialog = false
                viewModel.resetState()
                onNavigateBack()
            },
            icon = { Text("✅", style = MaterialTheme.typography.displaySmall) },
            title = { Text("Withdrawal Requested") },
            text = { Text("Your withdrawal request has been submitted successfully. We'll process it within 3-5 business days.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showSuccessDialog = false
                        viewModel.resetState()
                        onNavigateBack()
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}

fun getPaymentDetailsLabel(method: PaymentMethod): String {
    return when (method) {
        PaymentMethod.PAYPAL -> "PayPal Email"
        PaymentMethod.BANK_TRANSFER -> "Account Number"
        PaymentMethod.CRYPTO -> "Wallet Address"
        PaymentMethod.GIFT_CARD -> "Email Address"
    }
}

fun getPaymentDetailsPlaceholder(method: PaymentMethod): String {
    return when (method) {
        PaymentMethod.PAYPAL -> "your@email.com"
        PaymentMethod.BANK_TRANSFER -> "Enter your account number"
        PaymentMethod.CRYPTO -> "Enter your wallet address"
        PaymentMethod.GIFT_CARD -> "your@email.com"
    }
}
