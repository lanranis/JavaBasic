public class instanceof1 {
    public static void main(String args[]){
        Pet c = new Czh();
        if(c instanceof Czh)
            System.out.println("c id Czh");
        else
            System.out.println("false");
    }
}

abstract class Pet{

}

class Czh extends Pet{

}
