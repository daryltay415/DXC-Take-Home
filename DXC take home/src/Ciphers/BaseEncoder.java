package src.Ciphers;

import java.util.HashMap;
import java.util.Map;
import static java.util.Map.entry;

/**
 * The BaseEncoder class is an abstract class that holds the mapping keys and values of the characters to numbers for cipher
 * it also holds the base methods for encoding and decoding
 */
abstract class BaseEncoder {
    Map<Character,Integer> keyToValueMap = new HashMap<>(Map.ofEntries(
        entry('A',0),
        entry('B',1),
        entry('C',2),
        entry('D',3),  
        entry('E',4),
        entry('F',5),
        entry('G',6),
        entry('H',7),
        entry('I',8),
        entry('J',9),
        entry('K',10),
        entry('L',11),
        entry('M',12),
        entry('N',13),
        entry('O',14),
        entry('P',15),
        entry('Q',16),
        entry('R',17),
        entry('S',18),
        entry('T',19),
        entry('U',20),
        entry('V',21),
        entry('W',22),
        entry('X',23),
        entry('Y',24),
        entry('Z',25),
        entry('0',26),
        entry('1',27),
        entry('2',28),
        entry('3',29),
        entry('4',30),
        entry('5',31),
        entry('6',32),
        entry('7',33),
        entry('8',34),
        entry('9',35),
        entry('(',36),
        entry(')',37),
        entry('*',38),
        entry('+',39),
        entry(',',40),
        entry('-',41),
        entry('.',42),
        entry('/',43)
    ));

    Map<Integer,Character> ValueToKeyMap = new HashMap<>(Map.ofEntries(
        entry(0,'A'),
        entry(1,'B'),
        entry(2,'C'),
        entry(3,'D'),  
        entry(4,'E'),
        entry(5,'F'),
        entry(6,'G'),
        entry(7,'H'),
        entry(8,'I'),
        entry(9,'J'),
        entry(10,'K'),
        entry(11,'L'),
        entry(12,'M'),
        entry(13,'N'),
        entry(14,'O'),
        entry(15,'P'),
        entry(16,'Q'),
        entry(17,'R'),
        entry(18,'S'),
        entry(19,'T'),
        entry(20,'U'),
        entry(21,'V'),
        entry(22,'W'),
        entry(23,'X'),
        entry(24,'Y'),
        entry(25,'Z'),
        entry(26,'0'),
        entry(27,'1'),
        entry(28,'2'),
        entry(29,'3'),
        entry(30,'4'),
        entry(31,'5'),
        entry(32,'6'),
        entry(33,'7'),
        entry(34,'8'),
        entry(35,'9'),
        entry(36,'('),
        entry(37,')'),
        entry(38,'*'),
        entry(39,'+'),
        entry(40,','),
        entry(41,'-'),
        entry(42,'.'),
        entry(43,'/')
    ));

    public abstract String encode(String plainText);
    public abstract String decode(String encodedText);
}
