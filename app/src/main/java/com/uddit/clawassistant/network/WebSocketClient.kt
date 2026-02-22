package com.uddit.clawassistant.network

import com.google.gson.Gson
import com.uddit.clawassistant.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WebSocketClient @Inject constructor() {

    private val client = OkHttpClient.Builder()
        .retryOnConnectionFailure(true)
        .build()

    private var webSocket: WebSocket? = null
    private val gson = Gson()
    private val deviceId = "android-${android.os.Build.MODEL}"

    private var onMessageCallback: ((String) -> Unit)? = null
    private var onConnectedCallback: (() -> Unit)? = null
    private var onDisconnectedCallback: (() -> Unit)? = null

    suspend fun connect(
        onConnected: () -> Unit = {},
        onDisconnected: () -> Unit = {},
        onMessage: (String) -> Unit = {}
    ) = withContext(Dispatchers.IO) {
        onMessageCallback = onMessage
        onConnectedCallback = onConnected
        onDisconnectedCallback = onDisconnected

        val serverUrl = "${BuildConfig.SERVER_URL}/ws/chat/$deviceId"
        val request = Request.Builder().url(serverUrl).build()

        webSocket = client.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                onConnectedCallback?.invoke()
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                try {
                    val data = gson.fromJson(text, Map::class.java)
                    val type = data["type"] as? String
                    when (type) {
                        "chat" -> {
                            val chatData = data["data"] as? Map<*, *>
                            val message = chatData?.get("message") as? String ?: ""
                            onMessageCallback?.invoke(message)
                        }
                        "reminder" -> {
                            val reminderData = data["data"] as? Map<*, *>
                            val title = reminderData?.get("title") as? String ?: "Reminder"
                            val body = reminderData?.get("body") as? String ?: ""
                            onMessageCallback?.invoke("⏰ $title: $body")
                        }
                    }
                } catch (e: Exception) {
                    onMessageCallback?.invoke(text)
                }
            }

            override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
                onDisconnectedCallback?.invoke()
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                onDisconnectedCallback?.invoke()
                // Auto-reconnect after 5 seconds
                Thread.sleep(5000)
                connect(onConnected, onDisconnected, onMessage)
            }
        })
    }

    fun send(message: String) {
        val payload = gson.toJson(mapOf("text" to message))
        webSocket?.send(payload)
    }

    fun disconnect() {
        webSocket?.close(1000, "User disconnected")
        webSocket = null
    }
}
