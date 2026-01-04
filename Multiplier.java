package OOps.Calculator;

public class Multiplier  extends Calculator implements  MultiplierInterface{


    public Multiplier(){}
    public Multiplier(String calculatorId){

        this.setCalculatorId(calculatorId);

    }
    @Override
    public int  compute(){
        return  getUser().getNum1() + getUser().getNum2()+ getUser().getNum3();
    }

}
