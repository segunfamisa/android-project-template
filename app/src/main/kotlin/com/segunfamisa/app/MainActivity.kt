package com.segunfamisa.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.segunfamisa.app.di.AppGraph
import com.segunfamisa.app.ui.foundation.TemplateTheme
import dev.zacsweers.metro.createGraph

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val appGraph = createGraph<AppGraph>()
    setContent {
      TemplateTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
          Scaffold { innerPadding ->
            TemplateHome(
              appName = appGraph.appInfo.displayName,
              modifier = Modifier.fillMaxSize().padding(innerPadding),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun TemplateHome(appName: String, modifier: Modifier = Modifier) {
  Column(
    modifier = modifier,
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    Text(text = appName, style = MaterialTheme.typography.headlineMedium)
    Text(text = "com.segunfamisa.app", style = MaterialTheme.typography.bodyMedium)
  }
}

@Preview(showBackground = true)
@Composable
private fun TemplateHomePreview() {
  TemplateTheme { TemplateHome(appName = "Android Template", modifier = Modifier.fillMaxSize()) }
}
