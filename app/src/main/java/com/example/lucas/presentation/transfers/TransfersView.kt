package com.example.lucas.presentation.transfers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.lucas.presentation.home.RowTransfer
import com.example.lucas.ui.theme.primary

@Composable
fun ShowTransfers(
    navController: NavController,
    viewModel: TransfersViewModel = viewModel()
) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(primary)
                .padding(24.dp)
                .padding(top = 32.dp)
        ) {
            IconButton(
                onClick = {
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.offset(x = (-12).dp)
            ) {
                Icon(
                    Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Atrás",
                    tint = Color.White
                )
            }
            Text("LUCAS",
                color = Color.White.copy(0.8f), fontSize = 13.sp)
            Text(
                "Tus movimientos",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }


        Column(Modifier.padding(16.dp)) {
            when {
                viewModel.isLoading -> CircularProgressIndicator()
                viewModel.error != null -> Text(viewModel.error!!, color = Color.Red)
                viewModel.transfers.isEmpty() -> Text("No tienes movimientos")
                else -> viewModel.transfers.forEach { t ->
                    RowTransfer(t, viewModel.accountId)
                }
            }
        }
    }
}
