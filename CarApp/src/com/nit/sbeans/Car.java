package com.nit.sbeans;

public class Car {
private Engine engineType;

public Car(Engine engineType) {
	super();
	this.engineType = engineType;
}
public String toString() {
	return "Car is running with "+engineType +" engine";
}
}
