//user of the system
//Interface: Users must login and logout
//Abstract class: ALL users (student, Instructor, and Administrator) has userId, name, email, password
//question-1
public interface UserI{
    void login(String email, String password);
    void logout();
}

public abstract class User implements UserI{
    String userId;
    String name;
    String email;
    String password;
}
public class Student extends User{
    String major;
    int year;
    void enrollcourse(String courseId){

    }
}
public class Instructor extends User{
    String department;


}
public class Administrator extends User{

}
//question-2
public abstract class Course{
    String courseId;
    String title;
    String description;
    float duration;
}
public class OnlineCourse extends Course{
    String platform;
    String videolink;
 OnlineCourse(String courseId, String title, String description, float duration, String platform, String videolink){
    this.courseId=courseId;
    this.title=title;
    this.description=description;
    this.duration=duration;
    this.platform=platform;
    this.videolink=videolink;
 }

}
public class OfflineCourse extends Course{
    String Location;
    String schedule;
    OfflineCourse(String courseId, String title, String description, float duration, String Location, String schedule){
        this.courseId=courseId;
        this.title=title;
        this.description=description;
        this.duration=duration;
        this.Location=Location;
        this.schedule=schedule;
    }
}
//question-3
public class enrollcourse{
    String enrollmentId;
    String courseId;
    String userId;
    Date enrollmentDate;
    String status;
    enrollcourse(String enrollmentId, String courseId, String userId, Date enrollmentDate, String status){
        this.enrollmentId=enrollmentId;
        this.courseId=courseId;
        this.userId=userId;
        this.enrollmentDate=enrollmentDate;
        this.status=status;
    }
    public void enrolled( String courseId, String userId, Date enrollmentDate);{
        this.courseId=courseId;
        this.userId=userId;
        this.enrollmentDate=enrollmentDate;
    }


}
//question-4
public class Certification{
    private String certificateId;
    private String studentId;
    private Student s;
    private Course course;
   private  Date issueDate;
   public void dounloadable(){
//logic
   }
   public void verifiable(){
    //logic
   }
  
}
//question-5
public interface PaymentI{
    boolean pay(float amount);
    boolean refund(float amount);

}
public class CreditCard implements PaymentI{
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;
     @Override
    public boolean pay(float amount){
        //logic
        return true;
}
    @Override
    public boolean refund(float amount){
        //logic
        return true;
    }

}
public class PayPal implements PaymentI{
    private String email;
    
     @Override
    public boolean pay(float amount){
        //logic
        return true;
}
    @Override
    public boolean refund(float amount){
        //logic
        return true;
    }

}
public class UPI implements PaymentI{
    private String upiId;
     @Override
    public boolean pay(float amount){
        //logic
        return true;
}
    @Override
    public boolean refund(float amount){
        //logic
        return true;
    }

}

//User: Student, Instructor, Administrator
//Course: OnlineCourse, OfflineCourse
//Enrollment: enrollcourse
//payment [Interface]: CreditCard, PayPal, UPI
//Certification: student, course