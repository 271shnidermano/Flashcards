import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> flashcards = new HashMap<>();
        
        // Set up file reading   
        String fileName = "numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info;
        String valueInfo = info.next();
        info.nextLine();

        
        String key;
        String value;

        boolean done = false;
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info;  
            value = info.next();
            info.nextLine();
            
            //Add the <key, value> pair to the map
            flashcards.put(key,value);
            
        }

        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        
    }
} 
