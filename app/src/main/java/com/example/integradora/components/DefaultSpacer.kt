package com.example.integradora.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Spacer8() {
    Spacer(modifier = Modifier.height(8.dp).width(8.dp))
}

@Composable
fun Spacer16() {
    Spacer(modifier = Modifier.height(16.dp).width(16.dp))
}

@Composable
fun Spacer24() {
    Spacer(modifier = Modifier.height(24.dp).width(24.dp))
}
