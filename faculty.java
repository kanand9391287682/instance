public class faculty {

    static String universityname;
    String proffessor;
    String dept;

    faculty( String proffessor,String dept ){
        this.proffessor=proffessor;
        this.dept=dept;

        faculty.universityname="anand university";
    }

    void dispalydetails(){
        System.out.println("university:"+universityname);
        System.out.println("proffessor:"+proffessor);
        System.out.println("dept:"+dept);
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        faculty sir=new faculty("amith kumar","computer science");
        faculty sir2=new faculty("pankaj kumar","econimics");

        sir.dispalydetails();
        sir2.dispalydetails();
    }
    
    
}
