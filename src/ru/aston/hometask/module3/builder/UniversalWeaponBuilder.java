package ru.aston.hometask.module3.builder;

public class UniversalWeaponBuilder implements WeaponBuilder {
	private final Weapon weapon;

	public UniversalWeaponBuilder(String weaponName) {
		this.weapon = new Weapon(weaponName);
	}

	@Override
	public WeaponBuilder buildScope(Scope scope) {
		if (scope != null) {
			this.weapon.setScope(scope);
		}
		return this;
	}

	@Override
	public WeaponBuilder buildMuzzle(Muzzle muzzle) {
		if (muzzle != null) {
			this.weapon.setMuzzle(muzzle);
		}
		return this;
	}

	@Override
	public WeaponBuilder buildMagazine(Magazine magazine) {
		if (magazine != null) {
			this.weapon.setMagazine(magazine);
		}
		return this;
	}

	@Override
	public WeaponBuilder buildForegrip(Foregrip foregrip) {
		if (foregrip != null) {
			this.weapon.setForegrip(foregrip);
		}
		return this;
	}

	@Override
	public WeaponBuilder buildStock(Stock stock) {
		if (stock != null) {
			this.weapon.setStock(stock);
		}
		return this;
	}

	@Override
	public Weapon build() {
		return this.weapon;
	}
}
