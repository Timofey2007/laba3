package exeptionsPackage;

public class WhatsMeaningExeption extends Exception {

    public WhatsMeaningExeption() {
        super("Оба пребывают в пункт назначения через 100 часов.\n"
                + "Местная охрана отводит их в зал суда, где находятся Вригль и Дригль");
    }

}