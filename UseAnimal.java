package com.dynamicex;

public class UseAnimal {

	public static void main(String[] args) {
		Animal a1=new Animal(); //normal object
		a1.sound();
		
		Animal obj1=new Dog();
		obj1.sound(); //calling Dog class method
		
		Animal obj2=new Cat();
		obj2.sound(); //calling Cat class method

	}

}
