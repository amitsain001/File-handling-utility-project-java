import java.io.File;
import java.io.IOException; 

public class FileHandlingUtility {

    public static void main ( String args[] ) {

        // Creating a file

        try {

            File myfile = new File("file1.txt") ;

            if ( myfile.createNewFile() ) {  // creating new file in local system ( boolean method )
                System.out.println ("New File Created Successfully") ;
            } else {
                System.out.println ("File already exist") ;
            }

        } catch ( IOException e ) {
            System.out.println ("An error occured") ;
            e.printStackTrace();
        }

        
    }
    
}