package ru.aston.hometask.module3.chainofresponsibility;

public class M24Strategy implements WeaponStrategy {
	private boolean hasScope = false;

	@Override
	public String getName() {
		return "M24";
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
