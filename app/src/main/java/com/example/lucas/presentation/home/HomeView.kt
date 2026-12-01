package com.example.lucas.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.TextButton
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lucas.presentation.login.LoginViewModel
import com.example.lucas.ui.theme.primary
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun ShowHome(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {

    val user = viewModel.user
    val account = viewModel.account
    val lastTransfers = viewModel.lastTransfers


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Text(
            text = "Hola ${user?.name}",
            fontSize = 28.sp,
            modifier = Modifier
                .padding(top = 32.dp)
        )

        CardBalance(account?.balance)

        Column(

        ) {

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionButton(
                    label = "Transferir",
                    icon = Icons.AutoMirrored.Rounded.Send,
                    onClick = { navController.navigate("transfer/${viewModel.userId}") },
                    modifier = Modifier.weight(1f)
                )
                QuickActionButton(
                    label = "Mi perfil",
                    icon = Icons.Outlined.Badge,
                    onClick = { navController.navigate("profile/${viewModel.userId}") },
                    modifier = Modifier.weight(1f)
                )
            }

            Text("Movimientos recientes", fontSize = 28.sp)

            TextButton(onClick = { navController.navigate("transfers/${account!!.id}")}) {
                Text("Ver todos")
            }

            Column(Modifier.padding(16.dp)) {
                lastTransfers.forEach { t ->
                    RowTransfer(t, account?.id)
                }
            }
        }
    }
}

@Composable
fun QuickActionButton(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFF1F4F9))
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null)
        }
        Spacer(Modifier.height(8.dp))
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun CardBalance(
    balance: Long?
) {
    var showBalance by remember { mutableStateOf(true) }

    Box(
        Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(primary)
    ) {
        Column(Modifier.padding(24.dp)) {
            Text("Saldo disponible", color = Color.White.copy(0.8f), fontSize = 13.sp)
            Text(
                if (showBalance) "$ ${balance.toString()}" else "$ ••••••",
                color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { showBalance = !showBalance },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(0.15f))
            ) {
                Spacer(Modifier.width(8.dp))
                Text(if (showBalance) "Ocultar saldo" else "Mostrar saldo")
            }
        }
    }
}

@Composable
fun RowTransfer(transfer: Transfer, currentAccountId: String?) {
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
                contentDescription = if (isSend) "Enviado" else "Recibido"
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = if (isSend) "Enviado a ${transfer.destinationName}" else "Recibido de ${transfer.sourceName}",
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text =  transfer.description,
                fontWeight = FontWeight.Bold, fontSize = 16.sp,
            )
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
    ShowHome(
        navController = navController,
    )
}