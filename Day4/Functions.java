package Day4;

class Testing{

  int pin = 1234;

  public static void displayName(String name){
    System.out.println("Name is "+name);
  }

  public void displayAge(int age){
    System.out.println("Age is "+age);
  }

  public  String greetings(int time){

    String greets;

    if(time<12){
      greets = "Good Morning";

    }
    else if(time<16){
      greets = "Good Afternoon";

    }
    else{
       greets = "Good Night";
    }

    return greets;
  }
}

public class Functions {
    public static void main(String[] args) {
        String name = "Harish";
        Testing.displayName(name);
        Testing.displayName("Kamalesh");
        Testing t = new Testing();
        t.displayAge(16);
        System.out.println(t.greetings(11)
);
System.out.println(t.pin);


    }

}
