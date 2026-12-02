import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> flashcards = new HashMap<>();
        
        // Set up file reading   
        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        info.nextLine();

        
        String key;
        String value;

        boolean done = false;
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            if(info.hasNext())
            {
                key = info.next();  
                value = info.next();
                info.nextLine();
                flashcards.put(key,value);
            }
            else
            {
                done = true;
            }
            //Add the <key, value> pair to the map
        
        }

        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        boolean go = true;
        while(go)
        {
            System.out.println("Enter a key: ");
            String requested = scan.next();
             
                try
                {
                    if (flashcards.containsKey(requested.trim()))
                    {
                        System.out.println(flashcards.get(requested.trim()));
                    }
                    else
                    {
                        System.out.println("No information available.");
                        System.out.println("Add a new pair? (Y for Yes, N for No) ");
                        String answer = scan.next().trim();
                        while(!answer.toLowerCase().equals("n")&&!answer.toLowerCase().equals("y"))
                        {
                            System.out.println("Not a valid response, Y for Yes, N for No: ");
                            answer = scan.next().trim();
                        }
                        if(answer.toLowerCase().equals("y"))
                        {
                            System.out.println("What is the pair for "+requested+"? ");
                            String pair = scan.next().trim();
                            flashcards.put(requested,pair);
                            try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/numbers.txt", true))) {
                                writer.newLine();
                                writer.write(""+requested+"#"+pair);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                catch (Exception e)
                {
                    System.out.println("Invalid input. ");
                    continue;
                }
            System.out.println("Keep Reviewing? (Y for Yes, N for No) ");
            String answer = scan.next().trim();
            while(!answer.toLowerCase().equals("n")&&!answer.toLowerCase().equals("y"))
            {
                System.out.println("Not a valid response, Y for Yes, N for No: ");
                answer = scan.next().trim();
            }
            if(answer.toLowerCase().equals("n"))
            {
                go = false;
            }
        }
        
    }
} 
