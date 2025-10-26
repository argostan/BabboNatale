import java.util.*;

public class Main {
  public static void main(String[] args) {
    System.out.println("Il laboratorio di Babbo Natale");

    Scatola<String> stringBox = new Scatola<>("una stringa");
    Scatola<Integer> intBox = new Scatola<>(42);
    Scatola<Double> doubleBox = new Scatola<>(42.5);

    stringBox.apri();
    intBox.apri();
    doubleBox.apri();

    // il metodo costruttore di default viene ereditato dalla classe Object
    Lego obj1 = new Lego();
    Lego obj2 = new Lego();
    Profumo obj3 = new Profumo();

    Scatola<Lego> box1 = new Scatola<>(obj1);
    Scatola<Profumo> box2 = new Scatola<>(obj3);

    box1.apri();
    box2.apri();

    Folletto buddy = new Folletto("Buddy");

    //Scatola<?>[] regali = {box1, box2};
    ArrayList<Scatola<?>> regali = new ArrayList<>();
    regali.add(box1);
    regali.add(box2);

    for(Scatola<?> r : regali) {
      buddy.incartaRegalo(r);
    }
  }
}