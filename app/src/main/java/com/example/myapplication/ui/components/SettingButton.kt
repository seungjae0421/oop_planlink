package com.example.myapplication.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingButton(title: String, onClick: () -> Unit = {})
{
    Row(modifier = Modifier.fillMaxWidth().clickable { onClick() }.padding(vertical = 15.dp),
        horizontalArrangement = Arrangement.SpaceBetween)
    {
        Text(text = title)
        Text(text = ">")
    }
}
