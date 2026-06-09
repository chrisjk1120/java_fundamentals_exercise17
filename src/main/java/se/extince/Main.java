package se.extince;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        String password = "";
        IO.println("Write password:");
        password = IO.readln();

        switch (checkStrength(password)) {
            case 1:
                IO.println("Weak password!");
                break;
            case 2:
                IO.println("Medium password!");
                break;
            case 3:
                IO.println("Strong password!");
                break;
            default:
                IO.println("Unknown result:" + checkStrength(password));
        }
    }


     static public int checkStrength(String password) {
         int length = 0;
         int uppercase = 0;
         int digit = 0;
         for (int i=0;i<=password.length()-1;i++) {
            if(password.charAt(i)>='A' && password.charAt(i) <='Z') {
                uppercase=1;
            } else if(password.charAt(i)>='0' && password.charAt(i)<='9') {
                digit=1;
            }
            }
         if(password.length() >=8){ length=1; }
         return (length+uppercase+digit);
    }

}
