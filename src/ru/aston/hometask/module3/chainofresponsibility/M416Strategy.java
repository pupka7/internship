package ru.aston.hometask.module3.chainofresponsibility;

public class M416Strategy implements WeaponStrategy {
	private boolean hasScope = false;

	@Override
	public String getName() {
		return "M416";
	}

	@Override
	public boolean hasScope() {
		return hasScope;
	}

	@Override
	public void setScope(boolean hasScope) {
		this.hasScope = hasScope;
	}

}
