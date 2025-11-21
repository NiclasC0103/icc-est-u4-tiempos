package models;

public class Results {
    private int sampleSize;
    private String functionName;
    private double timeResult;

    public Results(int sampleSize, String functionName, double timeResult) {
        this.sampleSize = sampleSize;
        this.functionName = functionName;
        this.timeResult = timeResult;
    }

    public int getSampleSize() {
        return sampleSize;
    }

    public void setSampleSize(int sampleSize) {
        this.sampleSize = sampleSize;
    }

    public String getFunctionName() {
        return functionName;
    }

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    public double getTimeResult() {
        return timeResult;
    }

    public void setTimeResult(double timeResult) {
        this.timeResult = timeResult;
    }

    @Override
    public String toString() {
        return "La funcion " +  functionName + ", ejecutada " + sampleSize 
        + " veces, tuvo una duracion de " + timeResult + " segundos";
    }

    
    
}
