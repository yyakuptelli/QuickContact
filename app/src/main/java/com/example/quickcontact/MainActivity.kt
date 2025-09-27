package com.example.quickcontact

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quickcontact.ui.contacts.ContactsScreen
import com.example.quickcontact.ui.newcontact.NewContactScreen
import com.example.quickcontact.ui.profile.ProfileScreen
import com.example.quickcontact.ui.editcontact.EditContactScreen
import com.example.quickcontact.ui.theme.QuickContactTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuickContactTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "contacts"
                    ) {
                        // Contacts Screen
                        composable("contacts") {
                            ContactsScreen(
                                onNavigateToNewContact = {
                                    navController.navigate("new_contact")
                                },
                                onNavigateToProfile = { contactId ->
                                    navController.navigate("profile/$contactId")
                                },
                                onNavigateToEdit = { contactId ->
                                    navController.navigate("edit_contact/$contactId")
                                }
                            )
                        }

                        // New Contact Screen
                        composable("new_contact") {
                            NewContactScreen(
                                onNavigateBack = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        // Profile Screen
                        composable("profile/{contactId}") { backStackEntry ->
                            val contactId = backStackEntry.arguments?.getString("contactId") ?: ""
                            ProfileScreen(
                                contactId = contactId,
                                onNavigateBack = {
                                    navController.popBackStack()
                                },
                                onNavigateToEdit = { editContactId ->
                                    navController.navigate("edit_contact/$editContactId")
                                }
                            )
                        }

                        // Edit Contact Screen
                        composable("edit_contact/{contactId}") { backStackEntry ->
                            val contactId = backStackEntry.arguments?.getString("contactId") ?: ""
                            EditContactScreen(
                                contactId = contactId,
                                onNavigateBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}