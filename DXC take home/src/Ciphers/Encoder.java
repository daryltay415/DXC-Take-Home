package src.Ciphers;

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
        sb.append(offsetChar);
        for(int i = 0; i<plainText.length();i++){
            Character charToEncode =  plainText.charAt(i);
            if(keyToValueMap.containsKey(charToEncode)){
                Integer intKeyOfChar = keyToValueMap.get(charToEncode) - this.offset;
                if(intKeyOfChar < 0){intKeyOfChar+=44;}
                Character encodedChar = ValueToKeyMap.get(intKeyOfChar);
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
            if(keyToValueMap.containsKey(charToDecode)){
                Integer intKeyOfChar = keyToValueMap.get(charToDecode) + this.offset;
                if(intKeyOfChar > 43){intKeyOfChar-=44;}
                Character decodedChar = ValueToKeyMap.get(intKeyOfChar);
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