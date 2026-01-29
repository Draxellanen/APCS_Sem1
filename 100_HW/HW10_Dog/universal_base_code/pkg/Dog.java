package pkg;
import java.util.Scanner;
import java.util.Random;


public class Dog {
	String name;
	int age;
	String breed;
	
	public Dog() {
		name = "Clifford";
		age = 3;
		breed = "big red dog";
	}
	
	public Dog(String newname) {
		name = name;
		age = 1;
		breed = "dog dog";
	}
	
	public Dog(String newname, String newbreed) {
		name = newname;
		age = 1;
		breed = newbreed;
	}
	
	public Dog(String newname, int newage) {
		name = newname;
		age = newage;
		breed = "dog dog";
	}
	
	public void setName(String newname) {
		name = newname;
	}
	
	public void setAge(int newage) {
		age = newage;
	}
	
	public void setBreed(String newbreed) {
		breed = newbreed;
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getBreed() {
		return breed;
	}
	
	public boolean isSleeping() {
		int sleepingchance = (int) (Math.random() * 2 + 1);
		if (sleepingchance == 1) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void bark() {
		System.out.println(name + " barks!");
	}
}
