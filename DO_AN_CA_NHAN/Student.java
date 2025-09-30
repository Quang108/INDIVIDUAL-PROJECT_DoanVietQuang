
package DO_AN_CA_NHAN;
import java.util.*;
import java.text.*;
public class Student {
    private String id;
    private String name;
    private Date dateOfBirth;
    private String address;
    private String email;

    

    public Student(String id, String name, Date dateOfBirth, String address, String email) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.email = email;
    }

    
    
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }
    
}
