package ru.aston.hometask.module3.adapter;

public class GVoiceSDK {

	public void joinRoom(String roomName, int playerRole) {
		System.out.println("Сторонняя библиотека GVoice SDK: подключение к аудио-комнате: " + roomName);
		System.out.println("Сторонняя библиотека GVoice SDK: включено 3D-позиционирование звука тиммейтов");
	}

	public void quitRoom() {
		System.out.println("Сторонняя библиотека GVoice SDK: выход из аудио-комнаты. голосовой чат отключен");
	}
}
