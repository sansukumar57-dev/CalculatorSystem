package Calculator;

public  class Calculator extends Basefunctionalities implements CalculatorInterface {



    public int operation(){
        if(this.getChoice()==1){
            return this.getNum1()+this.getNum2();
        }
        return 0;

    }

}
