package testNG.parameter;
import com.beust.jcommander.Parameter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterTest01 {

    @Test
    @Parameters({"val01","val02"})
    public void sum(int v1, int v2){
        int finalsum = v1 +v2 ;
        System.out.println(finalsum);
    }
}
