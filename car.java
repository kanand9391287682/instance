public class car {
	
	static  String showroomname;
    String carname;
	int price;
	
	car(String carname,int price){
	    this.carname=carname;
	    this.price=price;
	    
	    car.showroomname="anand motors";
	}
	void dispalydetails() {
		System.out.println("aanddd :"+showroomname);
		System.out.println("carname :"+ carname);
		System.out.println("car price:"+price);
		System.out.println("---------------");
	}
	

	public static void main(String[] args) {
		car car1 =new car("tesla mosel s",787679);
		car car2 =new car("mahindra moselxuv",7887587);
		
		
		car1.dispalydetails();
		car2.dispalydetails();
		// TODO Auto-generated method stub

	}

}
