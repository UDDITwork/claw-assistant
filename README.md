# 🦞 Claw Assistant — AI Personal Assistant Android App

A custom Android application that connects directly to your OpenClaw AI agent, replacing WhatsApp with a dedicated interface featuring push notifications, alarms, reminders, and real-time chat.

## Features

- 💬 **Real-time Chat** — WebSocket-based instant messaging with your AI
- 🔔 **Push Notifications** — Firebase Cloud Messaging for important alerts
- ⏰ **Smart Alarms** — AI-triggered alarms that wake you up with context
- 📋 **Toast Notifications** — Quick info overlays
- 🎯 **Quick Actions** — One-tap commands (check email, job status, etc.)
- 📊 **Dashboard** — Job applications, reminders, credentials at a glance
- 🔑 **Encrypted Vault** — Secure credential storage on-device
- 🎙️ **Voice Input** — Talk to your AI assistant
- 🌙 **Smart DND** — AI respects your sleep schedule

## Architecture

```
┌──────────────────────────┐
│   Android App (Kotlin)   │
│  ┌────────────────────┐  │
│  │ Jetpack Compose UI │  │
│  ├────────────────────┤  │
│  │ WebSocket Client   │  │
│  │ FCM Receiver       │  │
│  │ AlarmManager       │  │
│  │ NotificationManager│  │
│  │ Room Database      │  │
│  └────────────────────┘  │
└──────────┬───────────────┘
           │ WSS + HTTPS
┌──────────▼───────────────┐
│   Backend (FastAPI)      │
│  ┌────────────────────┐  │
│  │ WebSocket Server   │  │
│  │ FCM Push Service   │  │
│  │ REST API           │  │
│  │ OpenClaw Bridge    │  │
│  └────────────────────┘  │
└──────────┬───────────────┘
           │
┌──────────▼───────────────┐
│   OpenClaw Gateway       │
│   (AI Agent)             │
└──────────────────────────┘
```

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **UI** | Kotlin, Jetpack Compose, Material 3 |
| **Networking** | OkHttp WebSocket, Retrofit |
| **Push** | Firebase Cloud Messaging |
| **Local DB** | Room (SQLite) |
| **DI** | Hilt |
| **Backend** | Python FastAPI, WebSockets |
| **Push Service** | Firebase Admin SDK |
| **Auth** | JWT + device pairing |

## Setup

### Backend
```bash
cd backend
pip install -r requirements.txt
python main.py
```

### Android
1. Open in Android Studio
2. Add `google-services.json` from Firebase Console
3. Build & Run

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| WS | `/ws/chat` | Real-time chat |
| POST | `/api/send` | Send message to AI |
| POST | `/api/reminder` | Set a reminder |
| POST | `/api/alarm` | Set an alarm |
| GET | `/api/history` | Chat history |
| POST | `/api/fcm/register` | Register FCM token |
| GET | `/api/dashboard` | Dashboard data |
