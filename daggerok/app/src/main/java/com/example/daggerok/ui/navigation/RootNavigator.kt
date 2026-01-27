package com.example.daggerok.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.daggerok.ui.screens.AccountScreen
import com.example.daggerok.ui.screens.HomeScreen

@Composable
fun RootNavigator(modifier: Modifier = Modifier) {
    val backStack: NavBackStack<NavKey> =
        rememberNavBackStack(Route.Home)
    Scaffold()
    { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            backStack = backStack,
            onBack =
                backStack::removeLastOrNull,
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry(key = Route.Home) {
                    HomeScreen(goToAccount = { backStack.add(Route.Account) })
                }
                entry(key = Route.Account) {
                    AccountScreen(
                        goBack = backStack::removeLastOrNull
                    )
                }
            }
        )
    }
}