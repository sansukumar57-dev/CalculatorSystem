package OOps.Calculator;

public class User implements   UserInterface {
    private int num1, num2, num3;
private String calculatorType;
//private int calculatorId, result;
//private CalculatorInterface adder;
//private CalculatorInterface multiplier;

private CalculatorInterface[] calculatorInterfaces= new CalculatorInterface[2];


    public User() {

    }
    public User(int num1,int  num2,int num3,String calculatorType) {

        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
        this.calculatorType = calculatorType;
    }


    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public int getNum3() {
        return num3;
    }

    public void setNum3(int num3) {
        this.num3 = num3;
    }

    public String getCalculatorType() {
        return calculatorType;
    }

    public void setCalculatorType(String calculatorType) {
        this.calculatorType = calculatorType;
    }

//    public CalculatorInterface getAdder() {
//        return adder;
//    }
//
//    public void setAdder(CalculatorInterface adder) {
//        this.adder = adder;
//    }
//
//    public CalculatorInterface getMultiplier() {
//        return multiplier;
//    }
//
//    public void setMultiplier(CalculatorInterface multiplier) {
//        this.multiplier = multiplier;
//    }

    public CalculatorInterface[] getCalculatorInterfaces() {
        return calculatorInterfaces;
    }

    public void setCalculatorInterfaces(CalculatorInterface[] calculatorInterfaces) {
        this.calculatorInterfaces = calculatorInterfaces;
    }
}
