package ru.aston.hometask.module1;

public class Main
{
	    public static void main(String[] args) {
	    	
	    	
	    	CatsOwner owner = new CatsOwner("Василий", "+78761234567");
	    	System.out.printf("это исходный владелец: %s, и его номер: %s и его identity hash: %s", owner.catsOwnersName, owner.catsOwnersPhone,Integer.toHexString(System.identityHashCode(owner)));
	    	Cat cat = new Cat("Муся", 2, owner);
	    	System.out.printf("%nэто исходная кошка %s, ей %s года и ее владелец %s с номером %s",cat.getCatsName(),cat.getCatsAge(),
	    																					cat.getCatsOwner().catsOwnersName,
	    																					cat.getCatsOwner().catsOwnersPhone);
	    	// меняем имя мутабельного класса владельца на "Сергей"
	    	owner.catsOwnersName="Сергей";
	    	System.out.printf("%nэто измененный владелец: %s, и его номер: %s и его identity hash: %s", owner.catsOwnersName, owner.catsOwnersPhone, Integer.toHexString(System.identityHashCode(owner)));
	    	
	    	System.out.printf("%nэто исходная кошка %s, ей %s года и ее владелец %s с номером %s - она не изменилась",cat.getCatsName(),cat.getCatsAge(),
					cat.getCatsOwner().catsOwnersName,
					cat.getCatsOwner().catsOwnersPhone);

	   
	    	
	    } //
	    
}




