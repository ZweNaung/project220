package com.example.project220.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.project220.BottomNavigationBar
import com.example.project220.FilmList
import com.example.project220.FilmUiState
import com.example.project220.R
import com.example.project220.SearchBar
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
        MainContent(onItemClick)
    }
}

@Composable
fun MainContent(
    onItemClick: (FilmItemModel) -> Unit,
    viewModel: MainViewModel = viewModel(
        factory =  MainViewModelFactory(MainRepository())

    )
    ) {

    val upcomingState by viewModel.upcomingUiState.collectAsStateWithLifecycle()
    val items by viewModel.items.collectAsStateWithLifecycle()



    when(val state = upcomingState){
        is FilmUiState.Loading ->{
            CircularProgressIndicator()
        }
        is FilmUiState.Success ->{
            val filmList = state.films
            FilmList(films = filmList)
        }
        is FilmUiState.Error ->{
            Text(text = state.message)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(top=60.dp, bottom = 100.dp)
    ) {
        Text(
            text = "What would you like to watch?",
            style = TextStyle(
                color = Color.White,
                fontSize = 25.sp,
            ),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(start = 16.dp, bottom = 16.dp)
                .fillMaxWidth()
        )
        SearchBar(hint = "Search Movies...")

        SelectionTitle("New Movies")
    }
}

@Composable
fun SelectionTitle(title: String){
    Text(text = title,
        style = TextStyle(color = Color(0xffffc107), fontSize = 18.sp),
        modifier = Modifier.padding(start = 16.dp, top = 32.dp, bottom = 8.dp),
        fontWeight = FontWeight.Bold
    )
}

