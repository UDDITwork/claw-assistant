package com.uddit.clawassistant.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uddit.clawassistant.network.WebSocketClient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val wsClient: WebSocketClient
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected

    init {
        connectWebSocket()
    }

    private fun connectWebSocket() {
        viewModelScope.launch {
            wsClient.connect(
                onConnected = { _isConnected.value = true },
                onDisconnected = { _isConnected.value = false },
                onMessage = { response ->
                    val aiMessage = ChatMessage(
                        id = UUID.randomUUID().toString(),
                        text = response,
                        sender = "ai"
                    )
                    _messages.value = _messages.value + aiMessage
                }
            )
        }
    }

    fun sendMessage(text: String) {
        val userMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = text,
            sender = "user"
        )
        _messages.value = _messages.value + userMessage

        viewModelScope.launch {
            wsClient.send(text)
        }
    }

    override fun onCleared() {
        super.onCleared()
        wsClient.disconnect()
    }
}
