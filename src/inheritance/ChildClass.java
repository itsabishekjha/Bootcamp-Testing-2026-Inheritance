package inheritance;

public class ChildClass extends BaseClass{

	public void mul() {
		System.out.println("Multiplcation is 250");
	}
	public void div() {
		System.out.println("Division is 100");
	}
	public static void main(String[] args) {
		ChildClass obj1 = new ChildClass();
		obj1.add();
		obj1.subs();
		obj1.mul();
		obj1.div();
		System.out.println("==============");
		
		BaseClass obj2 = new BaseClass();
		obj2.add();
		obj2.subs();
		obj2.mod();
		System.out.println("==============");

	}

}
