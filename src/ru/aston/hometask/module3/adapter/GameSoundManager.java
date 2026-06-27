package ru.aston.hometask.module3.adapter;

public class GameSoundManager {
	private final NativeGameVoiceChat voiceChat;

	public GameSoundManager() {
		String currentMatchId = "match_id:424235";
		GVoiceSDK externalLibrary = new GVoiceSDK();
		this.voiceChat = new VoiceChatAdapter(externalLibrary, currentMatchId);
	}

	public void enableVoice() {
		if (voiceChat == null) {
			System.out.println("Ошибка: голосовой чат не инициализирован");
			return;
		}
		voiceChat.startVoiceCall();
	}

	public void disableVoice() {
		if (voiceChat == null) {
			return;
		}
		voiceChat.stopVoiceCall();
	}
}
