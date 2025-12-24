package com.example.lab1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun MyApplicationApp(viewModel: MainViewModel = viewModel()) {
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = { Icon(it.icon, contentDescription = it.label) },
                    label = { Text(it.label) },
                    selected = it == viewModel.currentDestination,
                    onClick = { viewModel.currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            when (viewModel.currentDestination) {
                AppDestinations.PROFILE -> ProfileScreen(
                    text = viewModel.profileText,
                    onButtonClick = { viewModel.changeProfileText() },
                    modifier = Modifier.padding(innerPadding)
                )
                AppDestinations.SETTINGS -> CatalogScreen(
                    text = viewModel.settingsText,
                    onButtonClick = { viewModel.changeSettingsText() },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}