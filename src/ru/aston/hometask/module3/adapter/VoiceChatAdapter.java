package ru.aston.hometask.module3.adapter;

import java.util.Objects;

public class VoiceChatAdapter implements NativeGameVoiceChat {

	private final GVoiceSDK gVoiceSDK;
	private final String matchId;

	public VoiceChatAdapter(GVoiceSDK sdk, String matchId) {
		this.gVoiceSDK = Objects.requireNonNull(sdk, "GVoiceSDK не может быть null");
		this.matchId = Objects.requireNonNull(matchId, "GVoiceSDK не может быть null");
	}

	@Override
	public void startVoiceCall() {
		gVoiceSDK.joinRoom(matchId, 1);
	}

	@Override
	public void stopVoiceCall() {
		gVoiceSDK.quitRoom();
	}
}
