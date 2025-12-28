package Calculator;

public class Main {
    public static void main(String[] args) {

    CalculatorInterface calculator= new Calculator();
    UserInterface user =new User();

    user.setNum1(1);
    user.setNum2(2);
    user.setChoice(1);
    calculator.setNum1(user.getNum1());
    calculator.setNum2(user.getNum2());
    calculator.setChoice(user.getChoice());

    int lastResult= calculator.operation();

    user.setLastResult(lastResult);
    System.out.println(user.getLastResult());





}





}
