import java.util.ArrayList;
import java.util.List;

public class Mailbox {
    private List<String> letters = new ArrayList<>();
    Mailbox() {}
    public void addLetter(String letter) {
        letters.add(letter);
        System.out.println("Dopis dorucen: " + letter);
    }
    public void getLetters(String letter) {
        if  (letters.contains(letter)) {
            System.out.println("Dopis vyzvednut: " + letter);
        }
    }


}
