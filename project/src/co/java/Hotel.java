package co.java;

public class Hotel {
   static int total_amount=0;
	void vegItems() {
		int dal=120;
		System.out.println("dal:"+dal);
		total_amount=total_amount+dal;
		
	}
	void nonvegItems() {
		int chiken=200;
		System.out.println("chiken:"+chiken);
		total_amount=total_amount+chiken;
	}
	void desserts() {
		int mango=75;
		System.out.println("mango:"+mango);
		total_amount=total_amount+mango;
	}
	void display() {
		System.out.println("total_amount:"+total_amount);
	}
	

	public static void main(String[] args) {
		Hotel h=new Hotel();
		h.vegItems();
		h.nonvegItems();
		h.desserts();
		h.display();

	}

}
