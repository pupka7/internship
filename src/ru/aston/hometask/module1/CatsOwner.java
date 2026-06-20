package ru.aston.hometask.module1;

public class CatsOwner
{
	
	public String catsOwnersName;
	public String catsOwnersPhone;
	
	public CatsOwner(String catsOwnersName, String catsWonersPhone)  //конструктор
	{
		super();
		this.catsOwnersName = catsOwnersName;
		this.catsOwnersPhone = catsWonersPhone;
	}
	
	public CatsOwner(CatsOwner duplicateCatsOwner) //создаем конструктор глубокого копирования из копии исходного владельца кота, чтобы
												//при изменении данных исходного владельца кота в объект класса Cat попала его первая неизмененная
												// версия
	{
		this.catsOwnersName = duplicateCatsOwner.catsOwnersName;
		this.catsOwnersPhone = duplicateCatsOwner.catsOwnersPhone;
	}
	
}
