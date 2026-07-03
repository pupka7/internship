package ru.aston.hometask.module3.builder;

public class Main {

	public static void main(String[] args) {

		WeaponDirector director = new WeaponDirector();
		WeaponBuilder m416Builder = new UniversalWeaponBuilder("M416");
		Weapon myM416 = director.m416builder(m416Builder);
		myM416.showSpecs();
		WeaponBuilder akmBuilder = new UniversalWeaponBuilder("AKM");
		Weapon myAkm = director.akmBuilder(akmBuilder);
		myAkm.showSpecs();
	}
}
