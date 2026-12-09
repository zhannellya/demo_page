package com.example.rebuildkz.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

private data class Page(val title: String, val body: String)

private val pages = listOf(
    Page("Қайта пайдалану", "Қазақстан бойынша құрылыс материалдарын сатыңыз немесе тегін беріңіз."),
    Page("Тегін немесе сатылады", "Артық кірпіш, ағаш, плитка — көршіге беріңіз, қалдықты азайтыңыз."),
    Page("Әкімші тексереді", "Жаңа хабарлама алдымен күтуде болады, содан кейін басты бетке шығады.")
)

@Composable
fun OnboardingScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    val pager = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        HorizontalPager(state = pager, modifier = Modifier.weight(1f)) { index ->
            val page = pages[index]
            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
                Text(page.title, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(12.dp))
                Text(page.body, style = MaterialTheme.typography.bodyLarge)
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (pager.currentPage < pages.lastIndex) {
                Button(
                    onClick = { scope.launch { pager.animateScrollToPage(pager.currentPage + 1) } },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Келесі") }
            } else {
                Button(onClick = onRegister, modifier = Modifier.fillMaxWidth()) { Text("Тіркелу") }
                OutlinedButton(onClick = onLogin, modifier = Modifier.fillMaxWidth()) { Text("Кіру") }
            }
        }
    }
}
