package ru.aston.hometask.module3.builder;

public interface WeaponBuilder {

	WeaponBuilder buildScope(Scope scope);

	WeaponBuilder buildMuzzle(Muzzle muzzle);

	WeaponBuilder buildMagazine(Magazine magazine);

	WeaponBuilder buildForegrip(Foregrip foregrip);

	WeaponBuilder buildStock(Stock stock);

	Weapon build();
}
