package com.adcashpro.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.adcashpro.app.ui.components.BalanceCard
import com.adcashpro.app.ui.components.GradientButton
import com.adcashpro.app.ui.components.StatCard
import com.adcashpro.app.viewmodel.AdLoadingState
import com.adcashpro.app.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToEarnings: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToWithdraw: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val user by viewModel.user.collectAsState()
    val adLoadingState by viewModel.adLoadingState.collectAsState()
    val availableAds by viewModel.availableAds.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "AdCash Pro",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToEarnings,
                    icon = { Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Earnings") },
                    label = { Text("Earnings") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToWithdraw,
                    icon = { Icon(Icons.Default.Payment, contentDescription = "Withdraw") },
                    label = { Text("Withdraw") }
                )
            }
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
                BalanceCard(balance = currentUser.balance)
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Daily Streak",
                        value = "${currentUser.dailyStreak} 🔥",
                        modifier = Modifier.weight(1f)
                    )
                    
                    StatCard(
                        title = "Ads Watched",
                        value = "${currentUser.adsWatched}",
                        modifier = Modifier.weight(1f)
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Available Ads Today",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium
                        )
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text(
                            text = "$availableAds / 50",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        when (adLoadingState) {
                            is AdLoadingState.Loading -> {
                                CircularProgressIndicator()
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Loading ad...")
                            }
                            is AdLoadingState.Success -> {
                                val amount = (adLoadingState as AdLoadingState.Success).amount
                                Text(
                                    text = "✅ Earned $${String.format("%.2f", amount)}!",
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            is AdLoadingState.Error -> {
                                val error = (adLoadingState as AdLoadingState.Error).message
                                Text(
                                    text = "❌ $error",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                            else -> {
                                GradientButton(
                                    text = "Watch Ad & Earn $0.05",
                                    onClick = {
                                        viewModel.onAdWatchStarted()
                                        // Simulate ad watch (in real app, load AdMob ad here)
                                        kotlinx.coroutines.GlobalScope.launch {
                                            kotlinx.coroutines.delay(3000)
                                            viewModel.onAdWatchCompleted()
                                        }
                                    },
                                    enabled = availableAds > 0,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "💡 Tips to Maximize Earnings",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        TipItem("Watch ads daily to maintain your streak")
                        TipItem("Higher streaks = bonus earnings")
                        TipItem("Share your referral code to earn more")
                        TipItem("Minimum withdrawal: $10.00")
                    }
                }
            }
        }
    }
}

@Composable
fun TipItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
