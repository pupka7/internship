package ru.aston.hometask.module3.builder;

import java.util.Objects;

public class WeaponDirector {

    public Weapon m416builder(WeaponBuilder builder) {
    	Objects.requireNonNull(builder, "WeaponBuilder для M416 не может быть null");
        return builder
                .buildScope(new Scope6x())
                .buildMuzzle(new Compensator())
                .buildMagazine(new ExtendedMagazine())
                .build();
    }

    public Weapon akmBuilder(WeaponBuilder builder) {
    	Objects.requireNonNull(builder, "WeaponBuilder для AKM не может быть null");

        return builder
                .buildMuzzle(new Compensator())
                .build();
    }
}
