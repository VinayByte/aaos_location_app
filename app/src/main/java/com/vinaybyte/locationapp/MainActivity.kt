package com.vinaybyte.locationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.vinaybyte.locationapp.di.AppContainer
import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.ui.compose.PoiListScreen
import com.vinaybyte.locationapp.ui.theme.LocationappTheme
import com.vinaybyte.locationapp.ui.viewmodel.PoiViewModel

class MainActivity : ComponentActivity() {
    private val appContainer by lazy { AppContainer() }

    private val viewModel: PoiViewModel by viewModels {
        PoiViewModel.provideFactory(
            appContainer.getFilteredPoisUseCase,
            appContainer.getHistoricalPoisUseCase
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LocationApp(viewModel)
//            LocationappTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }

            // Trigger an initial load with a fake location.
            // In a real AAOS app, you would get this from the LocationManager
            // or CarPropertyManager.
            viewModel.loadPois(CarLocation(40.7128, -74.0060))
        }
    }
}

@Composable
fun LocationApp(viewModel: PoiViewModel) {
    // Collect the state from the ViewModel
    val poiListState by viewModel.poiListState.collectAsState()
    val historicalPois by viewModel.historicalPois.collectAsState()

    // A real app would have navigation (e.g., BottomNav) to switch
    // between these screens. For simplicity, we just show the main list.

    PoiListScreen(
        uiState = poiListState,
        onRefresh = {
            // Re-load with the (mocked) location
            viewModel.loadPois(CarLocation(40.7128, -74.0060))
        }
    )

    // HistoricalPoisScreen(historicalPois = historicalPois)
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LocationappTheme {
        Greeting("Android")
    }
}