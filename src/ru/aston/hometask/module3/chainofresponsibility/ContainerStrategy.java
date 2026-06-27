package ru.aston.hometask.module3.chainofresponsibility;

public interface ContainerStrategy {
	boolean tryReceive(AttachmentStrategy attachment);
}
