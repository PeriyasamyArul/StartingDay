package oops.polymorphism;
//Method Overloading
/*Same method name, but different parameters, in the same class.

📌 It happens at compile-time → also called compile-time polymorphism.

🟦 Method Overriding
Same method name and same parameters, but in parent and child classes.

📌 It happens at runtime → also called runtime polymorphism.*/



class vehicle
{
	void sound()
	{
		System.out.println("liloliloilioloo");
	}
	void sound(String fuel)
	{
		System.out.println("This vehicle runs on " +fuel+ " Type");
	}
}
class truck extends vehicle
{
	void sound()
	{
		System.out.println("BHooooooooooooooooom");
	}
}
class van extends vehicle
{
	void sound()
	{
		System.out.println("kilikililililililililili");
	}
}
class tempo extends vehicle
{
	void sound()
	{
		System.out.println("iririririririririririririi");
	}
}
public class vehicledetails {
	public  static void main(String[]args)
	{
		vehicle v;
		v=new truck();
		v.sound();
		v.sound("Diesel");
		v=new van();
		v.sound();
		v.sound("Petrol");
		v=new tempo();
		v.sound();
		v.sound("Gas");
	}

}
