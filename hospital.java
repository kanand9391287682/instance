public class hospital {

  static String hospitalanme;
  String patientname;
  int age;


  hospital(String patientname, int age){
    this.patientname=patientname;
    this.age=age;

    hospitalanme="the great muncipal hosptal";

  }


  void dispaly(){
    System.out.println("hsopital name:"+  hospitalanme);
    System.out.println("patientanme:"+ patientname);
    System.out.println("patient age:"+age);
    System.out.println("_____________________");
  }

  public static void main(String[] args) {
    


  hospital nn1= new hospital("amith kumar", 78);
  hospital p2=new hospital("pankajkmar", 87);


  nn1.dispaly();
  p2.dispaly();


    
}}
