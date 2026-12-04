import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> flashcards = new HashMap<>();
        
        // Set up file reading   
        System.out.println("Which flashcards set would like to review today? Input the name of the file: ");
        Scanner scan = new Scanner(System.in);
        String fileName = scan.next();
        FileReader fin = new FileReader("data/"+fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();

        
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
                flashcards.put(key,value);
            }
            else
            {
                done = true;
            }
            //Add the <key, value> pair to the map
        
        }
        
       
        System.out.println("Welcome to your review center! Select an option from below");
        boolean quit = false;
        while(!quit)
        {
            quit = MainMenu(scan, flashcards, fileName);
        }
        // Interact with user, getting keys and displaying value
       
        
    }
    public static void Option1(Scanner scan, HashMap flashcards, String fileName)
    {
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
                            //the following try catch block, about printing to a file was assisted by gemini
                            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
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
    public static void Option2(Scanner scan, HashMap flashcards)
    {
        int countOfQuestions = 0; 
        boolean go = true;
        int count = 1;
        Set<String> set = flashcards.keySet();
        String[] array = new String[set.size()];
        array = set.toArray(array);
        Collections.shuffle(Arrays.asList(array)); //notation by gemini
        while(go&&count<=set.size())
        {
            countOfQuestions++;
            System.out.println("Term "+count+" is: "+array[count-1]);
            System.out.println("What is its pair? (Don't Forget Capitals!) ");
            boolean correctGuess = false;
            while(!correctGuess)
            {
                String answer = scan.next();
                if(array[count-1].toLowerCase().trim().equals(keyFromValue(flashcards,answer)))
                {
                    System.out.println("Correct!");
                    correctGuess = true;
                }
                else
                {
                    System.out.println("Nope! What's your next guess? ");
                }
            }
            if(countOfQuestions>4){
            System.out.println("Want to keep reviewing? (Y for Yes, N for No)" );
            countOfQuestions = 0;
            String ynanswer = scan.next();
            while(!ynanswer.toLowerCase().equals("n")&&!ynanswer.toLowerCase().equals("y"))
            {
                System.out.println("Not a valid response, Y for Yes, N for No: ");
                ynanswer = scan.next().trim();
            }
            if(ynanswer.toLowerCase().equals("n"))
            {
                go = false;
            }
            }
            count++;
        }
        
    }
    public static String keyFromValue(HashMap flashcards, String value)
    {
        Set<String> set = flashcards.keySet();
        for( String s : set)
        {
            if(flashcards.get(s).equals(value))
            {
                return s;
            }
        }
        return null;
    }
    public static boolean MainMenu(Scanner scan, HashMap flashcards, String fileName)
    {
        System.out.println("1. Practice your terms \n2. Get quizzed current set terms \n3. Quit");
        String selected = scan.next();
        int choice = -1;
        while(choice!=1&&choice!=2&&choice!=3)
        {
            try
                {
                    choice = Integer.parseInt(selected);
                    if (choice == 1)
                    {
                        Option1(scan, flashcards, fileName);
                    }
                    else if(choice ==2)
                    {
                        Option2(scan, flashcards);
                    }
                    else if(choice ==3)
                    {
                        System.out.println("Bye!");
                        return true;
                    }
                    else
                    {
                        System.out.println("Not a valid option.");
                        selected = scan.next();
                    }
                }
                catch (Exception e)
                {
                    System.out.println("Invalid input. ");
                    continue;
                }
        }
        return false;
    }
} 
