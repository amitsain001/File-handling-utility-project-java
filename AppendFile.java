import java.io.FileWriter;
import java.io.IOException;

public class AppendFile {

    public static void main ( String args[] ) {

        try {

            String data = "\n this is the new data i.e, appended" ;

            FileWriter output = new FileWriter("file1.txt" , true) ;
            output.write(data); 
            System.out.println ("data appended successfully") ;
            output.close() ;


        } catch ( IOException e ) {
            System.out.println ("Some error occured in appending file ") ;
            e.printStackTrace(); 
        }
    }
    
}
