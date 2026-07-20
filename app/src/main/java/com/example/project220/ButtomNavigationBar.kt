package com.example.project220

import android.widget.Toast
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun BottomNavigationBar(){
    val bottomMenuItem = prepareBottomMenu()
    val contextForToast = LocalContext.current.applicationContext
    var selectedItem by remember {
        mutableStateOf("Home")
    }

    BottomAppBar(
        contentColor = colorResource(R.color.white),
        containerColor = colorResource(R.color.black3),
        tonalElevation = 3.dp
    ){
        bottomMenuItem.forEachIndexed { index, bottomMenuItem ->
            if(index == 2){
                BottomNavigationItem(
                    selected = false,
                    onClick = {},
                    icon = {},
                    enabled = false,
                )
            }
            BottomNavigationItem(
                selected = (selectedItem == bottomMenuItem.label),
                onClick = {
                    selectedItem = bottomMenuItem.label
                    Toast.makeText(contextForToast,bottomMenuItem.label, Toast.LENGTH_SHORT).show()
                }, icon = {
                    Icon(
                        painter = bottomMenuItem.icon,
                        contentDescription = bottomMenuItem.label,
                        modifier = Modifier
                            .height(20.dp)
                            .width(20.dp)
                    )
                }, label = {
                    Text(
                        text = bottomMenuItem.label,
                        modifier = Modifier.padding(top=14.dp)
                    )
                }, alwaysShowLabel = true,
                enabled = true
            )
        }
    }
}

data class BottomMenuItem(
    val label: String,
    val icon: Painter
)

@Composable
fun prepareBottomMenu(): List<BottomMenuItem> {
    return listOf(
        BottomMenuItem(
            label = "Home",
            icon = painterResource(R.drawable.btn_1)
        ),
        BottomMenuItem(
            label = "Profile",
            icon = painterResource(R.drawable.btn_2)
        ),
        BottomMenuItem(
            label = "Support",
            icon = painterResource(R.drawable.btn_3)
        ),
        BottomMenuItem(
            label = "Home",
            icon = painterResource(R.drawable.btn_4)
        ),
        )
}