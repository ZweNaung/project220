package com.example.project220.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project220.BottomNavigationBar
import com.example.project220.R
import com.example.project220.domain.FilmItemModel
import com.example.project220.repository.MainRepository
import com.example.project220.viewmodel.MainViewModel
import com.example.project220.viewmodel.MainViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory(MainRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

        }
    }
}

@Preview
@Composable
fun MainScreen(
    onItemClick:(FilmItemModel)-> Unit = {}
){
    Scaffold(
        bottomBar = {
            BottomNavigationBar()
        },

        floatingActionButton = {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(colorResource(R.color.pink),colorResource(R.color.green))
                        ),
                        shape = CircleShape
                    )
                    .padding(3.dp)
                    
            ){
                FloatingActionButton(
                    onClick = {},
                    containerColor = colorResource(R.color.black3),
                    modifier = Modifier
                        .size(58.dp),
                    shape = CircleShape,
                    contentColor = Color.White,
                    ){
                        Icon(
                            painter = painterResource(R.drawable.float_icon),
                            contentDescription = null,
                            modifier = Modifier.size(25.dp)
                        )
                    }
            }
        },

        isFloatingActionButtonDocked = true,
    ) {paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .background(colorResource(R.color.blackBackground))

        ) {
            Image(
                painterResource(R.drawable.btn_1),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
        }
    }
}

