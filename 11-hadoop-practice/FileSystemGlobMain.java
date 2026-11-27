import java.io.*;
import org.junit.*;

public class FileSystemGlobMain
{
        public static void main(String[] args) throws Exception
        {
                FileSystemGlobTest test = new FileSystemGlobTest();

                test.setUp();

                test.glob();

                test.tearDown();
        }
}



