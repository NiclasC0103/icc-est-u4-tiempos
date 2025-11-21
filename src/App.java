
import controllers.SortMethods;
import java.util.concurrent.Callable;
import models.Results;

public class App {
    public static void main(String[] args) throws Exception {
        
        int[] originalArray = generate(100000);

        int[] array1000 = new int[1000];
        System.arraycopy(originalArray, 0, array1000, 0, 1000);

        int[] array5000 = new int[5000];
        System.arraycopy(originalArray, 0, array5000, 0, 5000);

        int[] array10000 = new int[10000];
        System.arraycopy(originalArray, 0, array10000, 0, 10000);


        int[][] arrays = {array1000, array5000, array10000, originalArray};
        SortMethods sorter = new SortMethods();
        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortBubble(array);
                return null;
            };
            Results result = BenchMarking.medir_tiempo(funCallable, size, "medir tiempo sortBubble");
            System.out.println(result);
        }

        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortBubbleAdvance(array);
                return null;
            };
            Results result = BenchMarking.medir_tiempo(funCallable, size, "medir tiempo sortBubbleAvanzando");
            System.out.println(result);
        }

        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortShell(array);
                return null;
            };
            Results result = BenchMarking.medir_tiempo(funCallable, size, "medir tiempo sortShell");
            System.out.println(result);
        }

        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortMerge(array);
                return null;
            };
            Results result = BenchMarking.medir_tiempo(funCallable, size, "medir tiempo sortMerge");
            System.out.println(result);
        }
        
        /*Callable<Void> funCallable = () -> {
            function1();
            return null;
        };

        Results r = BenchMarking.medir_tiempo(funCallable);
        System.out.println(r);*/
    }

    public static void function1(){
        for (int i = 0; i < 100000; i++) {
            String s = "Numero: " + i;
            System.out.println(s);
        }
    }

    public static int[] generate(int size){
        int[] numeros = new int[size];
        for (int i = 0; i < size; i++) {
            numeros[i]= (int) (Math.random()*10000);
        }
        return numeros;
    }


    
}
