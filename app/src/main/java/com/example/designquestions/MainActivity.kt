package com.example.designquestions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                FlashCardApp()
            }
        }
    }
}

data class FlashCard(val question: String, val answer: String)

@Composable
fun FlashCardApp() {
    val allCards = remember { getFlashCards() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var isAnswerVisible by remember { mutableStateOf(false) }
    val currentCard = allCards[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(8.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isAnswerVisible) currentCard.answer else currentCard.question,
                    fontSize = 24.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { isAnswerVisible = !isAnswerVisible },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isAnswerVisible) "Скрыть ответ" else "Показать ответ")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                currentIndex = (currentIndex + 1) % allCards.size
                isAnswerVisible = false
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Следующий вопрос →")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "${currentIndex + 1} / ${allCards.size}",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

fun getFlashCards(): List<FlashCard> {
    return listOf(
        FlashCard(
            "Что такое веб-дизайн?",
            "Проектирование внешнего вида сайтов"
        ),
        FlashCard(
            "Что важнее: UX или UI?",
            "Оба одинаково важны"
        ),
        FlashCard(
            "Что такое UX?",
            "Опыт взаимодействия пользователя"
        ),
        FlashCard(
            "Что такое UI?",
            "Визуальная часть интерфейса"
        ),
        FlashCard(
            "Что такое адаптивный дизайн?",
            "Подстройка под разные экраны"
        ),
        FlashCard(
            "Что такое wireframe?",
            "Схематичный макет страницы"
        ),
        FlashCard(
            "Что такое прототип?",
            "Кликабельная модель сайта"
        ),
        FlashCard(
            "Что такое Figma?",
            "Инструмент для дизайна интерфейсов"
        ),
        FlashCard(
            "Что такое цветовая палитра?",
            "Набор цветов проекта"
        ),
        FlashCard(
            "Что такое типографика?",
            "Оформление текста на сайте"
        ),
        FlashCard(
            "Что такое CTA?",
            "Кнопка или призыв к действию"
        ),
        FlashCard(
            "Что такое landing page?",
            "Одностраничный сайт"
        ),
        FlashCard(
            "Что такое grid?",
            "Сетка размещения элементов"
        ),
        FlashCard(
            "Что такое white space?",
            "Пустое пространство в дизайне"
        ),
        FlashCard(
            "Что такое usability?",
            "Удобство использования сайта"
        ),
        FlashCard(
            "Что такое accessibility?",
            "Доступность для всех пользователей"
        ),
        FlashCard(
            "Что такое favicon?",
            "Иконка сайта"
        ),
        FlashCard(
            "Что такое хедер?",
            "Верхняя часть страницы"
        ),
        FlashCard(
            "Что такое футер?",
            "Нижняя часть страницы"
        ),
        FlashCard(
            "Что такое дизайн-система?",
            "Набор правил и компонентов."
        ),
    ).toMutableList().apply {
        while (size < 20) {
            addAll(take(20 - size))
        }
    }.toList()
}