
package src.Main;
import src.Ciphers.Encoder;

public class Main {
    public static void main(String[] args){
        // set up encoder
        Encoder encoder = new Encoder('P');
        System.out.println(encoder.encode("BRUH"));
        //System.out.println(encoder.decode("BAQTG B/KL CNVM"));
        // set up decoder
    }
}
