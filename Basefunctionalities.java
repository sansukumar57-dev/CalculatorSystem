package Calculator;

public abstract class  Basefunctionalities {
   private int n1;
   private int n2;
   private int choice;

  public  int getNum1(){
        return this.n1;
    }
 public   int getNum2(){
        return this.n2;
    }
 public   int getChoice(){
        return this.choice;
    }

  public  void setNum1(int n1){
        this.n1=n1;
    }
 public   void setNum2(int n2){
        this.n2=n2;
    }
  public  void setChoice(int choice){
        this.choice=choice;
    }
}
