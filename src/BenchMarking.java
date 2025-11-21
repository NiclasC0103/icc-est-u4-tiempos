import java.util.concurrent.Callable;
import models.Results;

public class BenchMarking {
    public static Results medir_tiempo (Callable func, int sampleSize, String functionName){
        try {
            long inicio = System.nanoTime();
            func.call();
            long fin = System.nanoTime();
            Results result = new Results(
                sampleSize, 
                functionName, 
                ((fin-inicio)/Math.pow(10, 9)));
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Error midiendo tiempo", e);
        }
    }
}
