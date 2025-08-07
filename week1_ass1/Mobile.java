package week1_ass1;

public class Mobile {

	public static void main(String[] args) {
		Mobile obj=new Mobile();
		obj.MobileDetails();
	}
		String mobileModel ="Apple";
		Float mobileWeight = 701.2f;
		boolean FullCharged = true;
		int mobileCost=100;
		public void MobileDetails() {
			System.out.println(mobileModel);
			System.out.println(mobileWeight);
			System.out.println(FullCharged);
			System.out.println(mobileCost);
	}

}
