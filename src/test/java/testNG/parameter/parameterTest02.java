package testNG.parameter;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterTest02 {
    @Test
    @Parameters({"val01","val02"})
    public void diff(int v1, int v2){
        int diffsum = v1 -v2 ;
        System.out.println(diffsum);
    }
}
