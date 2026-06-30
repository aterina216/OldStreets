package com.example.oldstreets.ui.screen

import android.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.room.util.TableInfo
import com.example.oldstreets.ui.viewmodel.SettingsViewModel
import org.osmdroid.library.BuildConfig
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel) {

    val currentTheme by viewModel.darkMode.collectAsStateWithLifecycle()
    val currentStart by viewModel.startActivity.collectAsStateWithLifecycle()
    val notificationsEnabled by viewModel.isNotificationsEnabled.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("О приложении") })
        }
    ) {
        paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            Text(
                text = "OldStreets",
                fontSize = 28.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Версия ${BuildConfig.BUILD_TYPE}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "О проекте",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "OldStreets — это окно в прошлое. Приложение показывает исторические фотографии улиц, " +
                                "собранные из открытых архивов (Wikimedia Commons, PastVu). Всё, что нужно, — " +
                                "указать адрес или просто ткнуть в любую точку на карте, чтобы увидеть, " +
                                "как выглядело это место 50 или 100 лет назад.\n\n" +
                                "Здесь нет рекламы, нет сбора данных и нет коммерции. Только искренняя любовь к истории.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Об авторе",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Привет! Меня зовут Катя. Я начинающий Android-разработчик, " +
                                "и это моё первое приложение, сделанное с душой.\n\n" +
                                "Я обожаю вайб старых фотографий: эту особую тишину на пожелтевших снимках, " +
                                "застывшие взгляды, детали быта, которых больше нет. Мне кажется, " +
                                "что в каждом таком кадре спрятана чья-то маленькая жизнь.\n\n" +
                                "Возможно, те, кто скачал это приложение, чувствуют то же самое. " +
                                "Спасибо, что заглянули в прошлое вместе со мной.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Благодарности",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Спасибо всем, кто сохраняет историю и делится ею.\n\n" +
                                "Фотографии предоставлены Wikimedia Commons и PastVu.\n" +
                                "Карты — OpenStreetMap и osmdroid.\n\n" +
                                "И отдельное спасибо — моим котам, которые терпеливо ждали, пока я дописывала код.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Тема оформления",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentTheme == "light",
                            onClick = {viewModel.setDarkMode("light")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Светлая",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setDarkMode("light")}
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentTheme == "dark",
                            onClick = {viewModel.setDarkMode("dark")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Темная",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setDarkMode("dark")}
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentTheme == "system",
                            onClick = {viewModel.setDarkMode("system")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Системная (как на устройстве)",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setDarkMode("system")}
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor =  MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Стартовый экран",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentStart == "home",
                            onClick = {viewModel.setStartActivity("home")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Главная",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setStartActivity("home")}
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentStart == "history",
                            onClick = {viewModel.setStartActivity("history")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "История",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setStartActivity("history")}
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentStart == "favorites",
                            onClick = {viewModel.setStartActivity("favorites")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Избранное",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setStartActivity("favorites")}
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentStart == "map",
                            onClick = {viewModel.setStartActivity("map")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Карта",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable {viewModel.setStartActivity("map")}
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentStart == "settings",
                            onClick = {viewModel.setStartActivity("settings")}
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Настройки",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable { viewModel.setStartActivity("settings")}
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Уведомления",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Раз в день напоминать о новых фото",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(
                                alpha = 0.6f
                            )
                        )
                    }
                    Switch(
                        checked = notificationsEnabled,
                        onCheckedChange = {viewModel.setNotificationsEnabled(it)}
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}