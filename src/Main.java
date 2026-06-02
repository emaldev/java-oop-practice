//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public abstract class Main {
   public String firstName = "Reza";

   public String lastName = "Rezaei";

   public abstract void CallMe();

}

   class Students extends Main{
         public int entryYear = 2023;
         @Override
      public void CallMe(){
            System.out.println("I,m Heare !");
         }

        }
