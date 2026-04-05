package box1;

class Tesla{
	String color;
	double speed;
	int price;
	
	void display() {
		System.out.println(color+" "+speed+" "+price);
	}
}
public class Car {
	public static void main(String[] args) {
		Tesla t1 = new Tesla();
		System.out.println(t1);
		t1.display();
		t1.color = "Red";
		t1.speed = 300.23;
		t1.price = 800000;
		t1.display();
		
		System.out.println("-----------------");
		
		Tesla t2 = new Tesla();
		t2.display();
	}
}
