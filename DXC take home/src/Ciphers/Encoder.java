package src.Ciphers;
/**
 * The Encoder class is a class that encodes and decodes text based on a offset character
 */
public class Encoder extends BaseEncoder{
    
    private char offsetChar;
    private Integer offset = 0;
    public Encoder(char offsetChar){
        this.offsetChar = offsetChar;
        this.offset = keyToValueMap.get(offsetChar);
    }
    
    public String encode(String plainText){
        String encodedText = "";
        StringBuilder sb = new StringBuilder();
        sb.append(offsetChar); // Sets the offset character into the encoded string
        for(int i = 0; i<plainText.length();i++){
            Character charToEncode =  plainText.charAt(i);
            // checks if the character is in the reference table before encoding
            if(keyToValueMap.containsKey(charToEncode)){
                Integer intKeyOfChar = keyToValueMap.get(charToEncode) - this.offset; // get the integer value of the encoded character
                if(intKeyOfChar < 0){intKeyOfChar+=44;} // Checks if the value is out of bounds
                Character encodedChar = ValueToKeyMap.get(intKeyOfChar); // Gets the encoded character based on the integer value
                sb.append(encodedChar);
            }
            else{
                sb.append(charToEncode);
            }
            
        }
        encodedText = sb.toString();
        return encodedText;
    }
    
    public String decode(String encodedText){
        String plainText = "";
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i<encodedText.length();i++){
            Character charToDecode =  encodedText.charAt(i);
            // checks if the character is in the reference table before decoding
            if(keyToValueMap.containsKey(charToDecode)){
                Integer intKeyOfChar = keyToValueMap.get(charToDecode) + this.offset; // get the integer value of the decoded character
                if(intKeyOfChar > 43){intKeyOfChar-=44;} // Checks if the value is out of bounds
                Character decodedChar = ValueToKeyMap.get(intKeyOfChar); // Gets the decoded character based on the integer value
                sb.append(decodedChar);
            }
            else{
                sb.append(charToDecode);
            }
        }
        plainText = sb.toString();
        return plainText;
    }
}