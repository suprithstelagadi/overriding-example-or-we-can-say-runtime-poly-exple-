public class Parent{

    public void Bike(){
        System.out.println(" hero bike");
    }

    public void property(){
        System.out.println("10 acres of land");
    }

}

class child extends Parent{
    @Override
    public void Bike(){
        System.out.println("modified bike i have so that i can use ");
    }

    public static void main(String[] args) {
         Parent p = new child();
         p.Bike();
    }
}
