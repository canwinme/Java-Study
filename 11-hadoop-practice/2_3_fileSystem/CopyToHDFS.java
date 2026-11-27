import java.net.URI;
import java.io.FileInputStream;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.io.IOUtils;

public class CopytoHDFS
{
    public static void main(String[] args) throws Exception
    {
        String local = args[0];
        String uri = args[1];

        Configuration conf = new Configuration();

        FileSystem filesystem = FileSystem.get(URI.create(uri), conf);

        FileInputStream in = null;
        FSDataOutputStream out = null;

        try
        {
            in = new FileInputStream(local);

            out = filesystem.create(new Path(uri));

            IOUtils.copyBytes(in, out, 4096, false);
        }
        finally
        {
            IOUtils.closeStream(in);
            IOUtils.closeStream(out);
        }
    }
}
