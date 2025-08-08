import java.io.File;

public class DeleteFile {

    public static void main ( String args[] ) {

            File myfile = new File("file2.txt") ;

            if ( myfile.delete() ) {
                System.out.println(myfile.getName() + " deleted successfully");
            } else {
                System.out.println ( "Failed to delete file") ;
            }

    }
    
}
