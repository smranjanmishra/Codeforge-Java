package ClassWork.Week2.Day9.MavenJunit.test;

public class Customer {
    private int id;
    private String name;
    private String email;

    public Customer(int id, String name, String email) {
        // 1. Check for invalid data
        if(id <= 0) throw new IllegalArgumentException("Invalid ID");

        if(name == null || name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty");

        //if(email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid Email");

        // 2. Initialize the values
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name){
        if(name == null || name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }

    public void setEmail(String email){
        if(email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid Email");
        this.email = email;
    }
}
