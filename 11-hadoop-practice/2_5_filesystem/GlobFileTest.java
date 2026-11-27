import java.util.*; 
import org.junit.*; 
import java.io.IOException;   
import java.text.ParseException; 
import org.apache.hadoop.fs.Path;  
import java.text.SimpleDateFormat; 
import org.apache.hadoop.fs.FileUtil; 
import org.apache.hadoop.fs.PathFilter; 
import org.apache.hadoop.fs.FileSystem; 
import org.apache.hadoop.conf.Configuration; 
import static org.junit.Assert.*; 
import static org.hamcrest.CoreMatchers.*; 
public class GlobFileTest  
{ 
private FileSystem filesystem; 
private static final String STR_DIR = "/tmp/" + 
GlobFileTest.class.getSimpleName();

@Before 
public void setUp() throws Exception  // 디렉터리 생성 
{ 
filesystem = FileSystem.get(new Configuration()); 
filesystem.mkdirs(new Path(STR_DIR, "2007/12/30")); 
filesystem.mkdirs(new Path(STR_DIR, "2007/12/31")); 
filesystem.mkdirs(new Path(STR_DIR, "2008/01/01")); 
filesystem.mkdirs(new Path(STR_DIR, "2008/01/02")); 
} 
@After 
public void tearDown() throws Exception  
{ 
// 기본 디렉터리 삭제 
filesystem.delete(new Path(STR_DIR), true); 
}

@Test 
public void glob() throws Exception  
{ 
assertThat(glob("/*"), is(paths("/2007", "/2008"))); 
assertThat(glob("/*/*"), is(paths("/2007/12", "/2008/01"))); 
assertThat(glob("/*/12/*"), is(paths("/2007/12/30", "/2007/12/31"))); 
assertThat(glob("/200?"), is(paths("/2007", "/2008"))); 
assertThat(glob("/200[78]"), is(paths("/2007", "/2008"))); 
assertThat(glob("/200[7-8]"), is(paths("/2007", "/2008"))); 
assertThat(glob("/200[^01234569]"), is(paths("/2007", "/2008"))); 
assertThat(glob("/*/*/{31,01}"), is(paths("/2007/12/31", "/2008/01/01"))); 
assertThat(glob("/*/*/3{0,1}"), is(paths("/2007/12/30", "/2007/12/31"))); 
assertThat(glob("/*/{12/31,01/01}"), is(paths("/2007/12/31", 
"/2008/01/01"))); 
}

private Set<Path> glob(String pattern) throws IOException  
{ 
return new HashSet<Path>(Arrays.asList( 
FileUtil.stat2Paths(filesystem.globStatus(new Path(STR_DIR + pattern))))); 
} 
private Set<Path> glob(String pattern, PathFilter pathFilter)  
throws IOException { 
return new HashSet<Path>(Arrays.asList( 
FileUtil.stat2Paths( 
filesystem.globStatus(new Path(STR_DIR + pattern), 
pathFilter)))); 
}


private Set<Path> paths(String... pathStrings)  
{ 
Path[] paths = new Path[pathStrings.length]; 
for (int i = 0; i < paths.length; i++)  
{ 
paths[i] = new Path("file:" + STR_DIR + pathStrings[i]); 
} 
return new HashSet<Path>(Arrays.asList(paths)); 
} 
}    

