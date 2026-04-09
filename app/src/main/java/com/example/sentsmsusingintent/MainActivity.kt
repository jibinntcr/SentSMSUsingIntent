package com.example.sentsmsusingintent

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sentsmsusingintent.ui.theme.SentSMSUsingIntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SentSMSUsingIntentTheme {
                MainAppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen() {
    Scaffold(
        // --- HEADER ---
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "CS 14: Telephony & SMS",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A237E) // Dark Blue
                )
            )
        },
        // --- FOOTER ---
        bottomBar = {
            BottomAppBar(
                containerColor = Color(0xFF1A237E),
                content = {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            "Powered by SDPD Faculty Team",
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        // --- BODY ---
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            SMSActionCard()
        }
    }
}

@Composable
fun SMSActionCard() {
    val context = LocalContext.current

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Implicit SMS Intent",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "This module uses the built-in Android messaging system to send a text.",
                color = Color.Gray,
                fontSize = 14.sp
            )

            Divider(modifier = Modifier.padding(vertical = 16.dp))

            // Action Button
            Button(
                onClick = {
                    sendSMSIntent(
                        context = context,
                        phoneNumber = "9876543210",
                        message = "Hello! This is a test message from SDPD CS 14."
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open Messaging App", color = Color.White)
            }
        }
    }
}

/**
 * Core Logic: Triggering the implicit intent.
 * This does not require any special permissions in AndroidManifest.xml.
 */
fun sendSMSIntent(context: Context, phoneNumber: String, message: String) {
    // 1. Create intent to view the messaging app
    val smsIntent = Intent(Intent.ACTION_VIEW)

    // 2. Set the recipient number
    smsIntent.data = Uri.parse("sms:$phoneNumber")

    // 3. Pre-populate the message text
    smsIntent.putExtra("sms_body", message)

    // 4. Start the activity
    context.startActivity(smsIntent)
}