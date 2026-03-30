package com.collections;

public class Cricketer implements Comparable<Cricketer> {

	int jerseyno;
	String name;
	int age;
	public Cricketer(int jerseyno, String name, int age) {
		this.jerseyno = jerseyno;
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Cricketer [jerseyno=" + jerseyno + ", name=" + name + ", age=" + age + "]";
	}
	@Override
	public int compareTo(Cricketer o) {
		if(this.jerseyno<o.jerseyno) {
			return -1;
		}else if(this.jerseyno>o.jerseyno) {
			return 1;
		}else {
			return 0;
		}
		//return this.name.compareTo(o.name);
	}
	
    
}
