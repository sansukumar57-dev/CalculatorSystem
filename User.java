package Calculator;

public class User extends Basefunctionalities implements UserInterface {

    private  int lastResult;

    public  int getLastResult(){
        return this.lastResult;
    }
    public void setLastResult(int lastResult){
        this.lastResult=lastResult;

    }
}
