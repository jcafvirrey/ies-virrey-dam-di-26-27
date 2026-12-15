package com.example.myfirstcomposeapp.components.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.TextButton
import com.example.myfirstcomposeapp.ConfirmDialog

@Composable
fun DeleteScreen() {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var deleted by rememberSaveable { mutableStateOf(false) }
    Column(modifier = Modifier.padding(16.dp)){
        Button(onClick = {showDialog = true}){Text ("Delete file")}
        if (deleted) Text("The file was deleted")
    }
    if(showDialog){
        AlertDialog(
            onDismissRequest = {showDialog = false},
            icon = {Icon(Icons.Default.Delete, contentDescription = null)},
            title = { Text("Delete file") },
            text = { Text("This action cannot be undone. Do you want to continue?") },
            confirmButton = {
                TextButton(onClick = {
                    deleted = true
                    showDialog = false
                }) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancel") }
            }
        )
    }
    // In the screen that owns the state:
    if (showDialog) {
        ConfirmDialog(
            title = "Delete file",
            message = "This action cannot be undone.",
            onConfirm = { deleted = true; showDialog = false },
            onDismiss = { showDialog = false }
        )
    }
}




@Composable
@Preview
fun MyPreviewAlertDialog(){
    DeleteScreen()
}