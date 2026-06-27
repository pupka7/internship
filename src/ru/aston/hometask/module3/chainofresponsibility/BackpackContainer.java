package ru.aston.hometask.module3.chainofresponsibility;

import java.util.ArrayList;
import java.util.List;

public class BackpackContainer implements ContainerStrategy {
	private final List<AttachmentStrategy> items = new ArrayList<>();

	@Override
	public boolean tryReceive(AttachmentStrategy attachment) {
		if (attachment == null) {
			return false;
		}
		items.add(attachment);
		System.out.printf("[Рюкзак] Свободных или подходящих слотов нет. Положил %s в рюкзак.\n", attachment.getName());
		return true;
	}

}
