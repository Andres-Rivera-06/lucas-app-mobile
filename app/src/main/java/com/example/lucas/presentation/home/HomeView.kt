package com.example.lucas.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.lucas.domain.model.Transfer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ShowHome(
    navController: NavController,
    accountBalance: String,
    transfers: List<Transfer>,
    currentAccountId: String,
    currentAccountName: String,
) {

    Column(
        modifier = Modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)

    ) {
        Text(
            text = "Hola $currentAccountName",
            fontSize = 28.sp,
            modifier = Modifier
                .padding(top = 16.dp)

        )

        CardBalance(accountBalance)

        Column(

        ) {
            Text("Movimientos recientes", fontSize = 28.sp)

            Column(Modifier.padding(16.dp)) {
                transfers.forEach { t ->
                    RowTransfer(t, currentAccountId = currentAccountId)
                }
            }
        }
    }
}


@Composable
fun CardBalance(
    balance: String
) {
    var showBalance by remember { mutableStateOf(false) }

    Box(
        Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF1F3B6B))
    ) {
        Column(Modifier.padding(24.dp)) {
            Text("Saldo disponible", color = Color.White.copy(0.8f), fontSize = 13.sp)
            Text(
                if (showBalance) "$ ••••••" else "$ $balance",
                color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { showBalance = !showBalance },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(0.15f))
            ) {
                Spacer(Modifier.width(8.dp))
                Text(if (showBalance) "Mostrar saldo" else "Ocultar saldo")
            }
        }
    }
}

@Composable
fun RowTransfer(transfer: Transfer, currentAccountId: String) {
    val isSend = transfer.sourceAccountId == currentAccountId


    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF1F4F9)),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Send,
                modifier = Modifier.rotate(if (isSend) 270f else 90f),
                contentDescription = if (isSend) "Enviado a " else "Recibido"
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(if (isSend) "Enviado a ${transfer.counterPartName}" else "Recibido desde ${transfer.counterPartName}")
        }
        Text(
            text = "$ " + transfer.amount,
            fontWeight = FontWeight.Bold, fontSize = 17.sp,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TestView() {
    val navController = rememberNavController()
    val miCuenta = "cuenta-1"
    val transfers = listOf(
        Transfer("t1", miCuenta, "cuenta-2", "Andrés", "50.000", "Hoy"),
        Transfer("t2", "cuenta-2", miCuenta, "Sofía", "120.000", "Ayer")
    )
    ShowHome(
        accountBalance = "159753",
        navController = navController,
        currentAccountName = "Andres",
        currentAccountId = miCuenta,
        transfers = transfers
    )
}