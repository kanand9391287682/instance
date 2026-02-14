public class store {

     static String storename;
     String phone;
     double price;


     store(String phone, double price){
        this.phone=phone;
        this.price=price;

        store.storename="anand mobiles";

     }


     void dispaly(){
        System.out.println("storename:  "+ storename);
        System.out.println("brand:  "+phone);
        System.out.println("price:  "+price);
        System.out.println("----------------------");



        
     }

   

     public static void main(String[] args) {
        store one= new store("samsun", 3243434);
        store two= new store("xiami", 35237);

        one.dispaly();
        two.dispaly();
     
     }
    
}
