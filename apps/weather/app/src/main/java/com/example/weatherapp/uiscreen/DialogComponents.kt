package com.example.weatherapp.uiscreen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

// Permission Denied Dialog
@Composable
fun PermissionDeniedDialog(
    onDismiss: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Location Permission Denied")
        },
        text = {
            Text("Location permission is required to fetch the weather. Please allow location access in your settings.")
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("OK")
            }
        },
        dismissButton = {
            Button(onClick = onSettingsClick) {
                Text("Settings")
            }
        }
    )
}

// Location Error Dialog
@Composable
fun LocationErrorDialog(
    onDismiss: () -> Unit = {}
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Location Error")
        },
        text = {
            Text("Unable to fetch location. Please check if your GPS is enabled.")
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("OK")
            }
        }
    )
}

// Previews for PermissionDeniedDialog
@Preview(showBackground = true)
@Composable
fun PreviewPermissionDeniedDialog() {
    PermissionDeniedDialog()
}

// Previews for LocationErrorDialog
@Preview(showBackground = true)
@Composable
fun PreviewLocationErrorDialog() {
    LocationErrorDialog()
}
