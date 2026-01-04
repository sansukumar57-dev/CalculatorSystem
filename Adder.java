package OOps.Calculator;

public class Adder extends Calculator implements AdderInterface {

    public Adder(){}
    public Adder(String calculatorId){

        this.setCalculatorId(calculatorId);

    }
    @Override
    public int  compute(){
        return  getUser().getNum1() + getUser().getNum2()+ getUser().getNum3();
    }


}
