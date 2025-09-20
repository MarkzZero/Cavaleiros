package view;

import java.util.ArrayList;
import java.util.List;

import model.Cavaleiros;

public class Index {

    public static void main(String[] args) {
        List<Cavaleiros> cavaleiros = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            cavaleiros.add(new Cavaleiros(i));
        }

        for (Cavaleiros c : cavaleiros) {
            c.start();
        }
    }
    
    

}
