import java.time.LocalDate;
import java.time.LocalDateTime;

public class User {
    protected String name;
    protected LocalDate dob;

    public User(){
        this.name = null;
        dob = LocalDate.now();
    }
    public User(String n, int year, int month, int day){
        this.name = n;
        dob = LocalDate.of(year,month,day);
    }

    public void displayInfo(){
        System.out.println(name+" was born on "+dob);
    }
    public boolean isBirthday(){
        if(this.dob.getDayOfMonth()==LocalDate.now().getDayOfMonth()&&
                this.dob.getMonth()==LocalDate.now().getMonth()){
            return true;
        }
        else return false;
    }

    public void displayHappyBirthday() {
        if(isBirthday())
            System.out.println("Happy birthday " + this.name + "!");
    }
}
