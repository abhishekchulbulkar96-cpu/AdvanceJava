package com.abhi;


import java.util.Arrays;

public class DynamicaClassLoading {
	
	public static void main(String[] args) throws ClassNotFoundException {
	//	String name = IO.readln("Enter the class name ");
		Class cls = Class.forName("A");
		
		//IO.println(cls.getPackageName());
		
		System.out.println("module name: "	+ cls.getModule());
		System.out.println("package name: "	+ cls.getPackageName());
		System.out.println("annotations: "	+ Arrays.toString(cls.getAnnotations()));
	//	System.out.println("modifiers: "	+ Modifier.toString(cls.getModifiers()));

	}

}
