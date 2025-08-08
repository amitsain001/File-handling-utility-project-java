import java.io.FileWriter;
import java.io.IOException;

public class WritingInFile {

    public static void main ( String args[] ) {

        String data = ( "Rollno. = 101 , Name = Amit Sain , Address = Bhiwadi Alwar ( Raj. )" );

        try {

            FileWriter output = new FileWriter("file1.txt") ;
            output.write(data) ;
            System.out.println ("Data written successfully") ;
            output.close() ;

        } catch ( IOException e ) {

            System.out.println ("Some error occured in writing") ;
            e.printStackTrace();

        }

    }
    
}
