package ru.aston.hometask.module3.builder;

public class Weapon {
	private final String name;

	private Scope scope;
	private Muzzle muzzle;
	private Magazine magazine;
	private Foregrip foregrip;
	private Stock stock;

	public Weapon(String name) {
		this.name = name;
	}

	void setScope(Scope scope) {
		this.scope = scope;
	}

	void setMuzzle(Muzzle muzzle) {
		this.muzzle = muzzle;
	}

	void setMagazine(Magazine magazine) {
		this.magazine = magazine;
	}

	void setForegrip(Foregrip foregrip) {
		this.foregrip = foregrip;
	}

	void setStock(Stock stock) {
		this.stock = stock;
	}

	public void showSpecs() {
		System.out.printf("--обвесы оружия %s: \n", name);
		System.out.println("прицел: " + (scope != null ? scope.getName() : "стандартный прицел"));
		System.out.println("дуло: " + (muzzle != null ? muzzle.getName() : "нет дула"));
		System.out.println("магазин: " + (magazine != null ? magazine.getName() : "стандартный ммагазин"));
		System.out.println("рукоять: " + (foregrip != null ? foregrip.getName() : "нет рукоятки"));
		System.out.println("приклад: " + (stock != null ? stock.getName() : "нет приклада"));
	}
}
