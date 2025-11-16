package com.tarunthakur.amphibian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.tarunthakur.amphibian.data.AmphibianRepository
import com.tarunthakur.amphibian.data.RetrofitInstance
import com.tarunthakur.amphibian.ui.screens.AmphibianListScreen
import com.tarunthakur.amphibian.ui.theme.AmphibianTheme
import com.tarunthakur.amphibian.ui.viewmodel.AmphibianViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AmphibianTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel = remember {
                        val repository = AmphibianRepository(RetrofitInstance.apiService)
                        AmphibianViewModel(repository)
                    }

                    AmphibianListScreen(
                        viewModel = viewModel,
                        onAmphibianClick = { amphibian ->
                            println("Clicked on: ${amphibian.name}")
                        }
                    )
                }
            }
        }
    }
}