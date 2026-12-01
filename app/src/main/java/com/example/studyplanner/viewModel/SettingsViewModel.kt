package com.example.studyplanner.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyplanner.data.SettingsRepository
import com.example.studyplanner.reminder.ReminderScheduler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// AndroidViewModel gives access to the Application context, which WorkManager needs
class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    val darkTheme: StateFlow<Boolean> =
        SettingsRepository.darkTheme.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    val remindersEnabled: StateFlow<Boolean> =
        SettingsRepository.remindersEnabled.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            SettingsRepository.setDarkTheme(enabled)
        }
    }

    fun setRemindersEnabled(enabled: Boolean) {
        viewModelScope.launch {
            SettingsRepository.setRemindersEnabled(enabled)
            if (enabled) {
                ReminderScheduler.scheduleDaily(getApplication())
            } else {
                ReminderScheduler.cancelDaily(getApplication())
            }
        }
    }

    fun sendTestReminder() {
        ReminderScheduler.sendNow(getApplication())
    }
}