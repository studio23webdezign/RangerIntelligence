package com.rangerintelligence
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rangerintelligence.ui.RangerDashboard
import com.rangerintelligence.ui.RangerViewModel
import com.rangerintelligence.ui.theme.RangerIntelligenceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RangerIntelligenceTheme {
                val rangerViewModel: RangerViewModel = viewModel()
                RangerDashboard(viewModel = rangerViewModel)
            }
        }
    }
}
