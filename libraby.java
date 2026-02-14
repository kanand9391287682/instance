public class libraby {

    static String librabyname;
    String titlename;
    String author;
       

    libraby(String titlename, String author){
    this.titlename=titlename;
    this.author=author;
    libraby.librabyname ="anand libabry";

}

    void dispalydetails(){
        System.out.println("libraby:"+librabyname);
        System.out.println("titlename:"+titlename);
        System.out.println("author:"+author);
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
     libraby book1=new libraby("the great novel","aand kumar");
  libraby book2=new libraby("the meow meme","ninja hattori");

        book1.dispalydetails();
        book2.dispalydetails();
    }
    
}
