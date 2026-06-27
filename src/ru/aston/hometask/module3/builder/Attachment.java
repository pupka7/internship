package ru.aston.hometask.module3.builder;

public interface Attachment {
	String getName();
}

interface Scope extends Attachment {
}

interface Muzzle extends Attachment {
}

interface Magazine extends Attachment {
}

interface Foregrip extends Attachment {
}

interface Stock extends Attachment {
}