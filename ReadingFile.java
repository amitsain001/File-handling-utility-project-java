import java.io.FileReader;
import java.io.IOException;

public class ReadingFile {

    public static void main ( String args[] ) {

        char[] data = new char[100] ;

        try {

            FileReader input = new FileReader("file1.txt") ;
            input.read(data) ;
            System.out.println ("Data successfully received from file") ;
            System.out.println (data) ;
            input.close() ;
            
        } catch ( IOException e ) {
            System.out.println ("error in reading file") ;
        }

    }
    
}
