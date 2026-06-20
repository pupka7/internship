package ru.aston.hometask.module1;

public final class Cat
{

private final String catsName;
private final int catsAge;
private final CatsOwner catsOwner;


public Cat(String catsName, int catsAge, CatsOwner catsOwner) // это конструктор
{
	this.catsName = catsName;
	this.catsAge = catsAge;
	this.catsOwner = new CatsOwner(catsOwner); // здесь при создании экземпляра класса импользуем конструктор глубокого копирования
	
	
}


public String getCatsName()
{
	return catsName;
}


public int getCatsAge()
{
	return catsAge;
}


public CatsOwner getCatsOwner() //здесь передается не "оригинальный" владелец кота, а его копия, чтобы оригинальный объект нельзя было изменить и
								//экземпляр как  и класс остался иммутабельным
{
	return new CatsOwner(this.catsOwner);
}




}


