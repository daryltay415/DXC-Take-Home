
package src.Main;
import src.Ciphers.Encoder;
/**
 * The Main class runs the Encoder
 */
public class Main {
    public static void main(String[] args){
        Encoder encoder = new Encoder('B');
        // set up encoder
        System.out.println(encoder.encode("HELLO WORLD"));
        // set up decoder
        System.out.println(encoder.decode("BGDKKN VNQKC"));
        
    }
}
