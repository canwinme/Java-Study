import java.net.URI;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataOutputStream;

public class WriteGreetingFS
{
    public static void main(String[] args) throws Exception
    {
        String uri = args[0];

        Configuration conf = new Configuration();

        FileSystem filesystem = FileSystem.get(URI.create(uri), conf);

        FSDataOutputStream out = null;

        try
        {
            out = filesystem.create(new Path(uri));

            out.write("Hello HDFS!".getBytes());
        }
        finally
        {
            if(out != null)
                out.close();
        }
    }
}
