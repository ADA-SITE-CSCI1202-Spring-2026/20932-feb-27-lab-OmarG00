import java.util.Arrays;

class Person {

    private String firstName;
    private String lastName;
    private String gender;

   
    public Person() {}

   
    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.gender    = gender;
    }

   
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public String getGender()    { return gender;    }

   
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName)   { this.lastName  = lastName;  }
    public void setGender(String gender)       { this.gender    = gender;    }

    @Override
    public String toString() {
        return "Person{" +
               "firstName='" + firstName + '\'' +
               ", lastName='"  + lastName  + '\'' +
               ", gender='"    + gender    + '\'' +
               '}';
    }

    public boolean equals(Person p) {
        if (p == null) return false;
        if (this == p) return true;
        return this.firstName.equalsIgnoreCase(p.firstName) &&
               this.lastName.equalsIgnoreCase(p.lastName)  &&
               this.gender.equalsIgnoreCase(p.gender);
    }
}


class Teacher extends Person {

    private String   department;
    private String[] courses;

   
    public Teacher() {
        super();
    }

    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses    = courses;
    }

    
    public String   getDepartment() { return department; }
    public String[] getCourses()    { return courses;    }

   
    public void setDepartment(String department) { this.department = department; }
    public void setCourses(String[] courses)     { this.courses    = courses;    }

    @Override
    public String toString() {
        return "Teacher{" +
               "firstName='"  + getFirstName()  + '\'' +
               ", lastName='" + getLastName()   + '\'' +
               ", gender='"   + getGender()     + '\'' +
               ", department='" + department    + '\'' +
               ", courses="   + Arrays.toString(courses) +
               '}';
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (this == t) return true;
        return super.equals(t) &&
               this.department.equalsIgnoreCase(t.department) &&
               Arrays.equals(this.courses, t.courses);
    }
}


public class Inheritance {
    public static void main(String[] args) {

        // ── Person demo ──────────────────────
        Person p1 = new Person("Ali", "Aliyev", "male");
        Person p2 = new Person("Azer", "Azerov", "male");
        Person p3 = new Person("Kamale",   "Gulmemmedova", "Female");

        System.out.println(p1);
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // true
        System.out.println("p1.equals(p3): " + p1.equals(p3)); // false

        System.out.println();

        // ── Teacher demo ─────────────────────
        Teacher t1 = new Teacher("Abbas", "Aliyev", "Male",
                                 "Computer Science",
                                 new String[]{"PP2", "PP1", });

        Teacher t2 = new Teacher("Azar", "Aliyev", "Male",
                                 "Computer Science",
                                 new String[]{"PP1", "PP2", });

        Teacher t3 = new Teacher("Elchin", "Hasanzade", "Male",
                                 "Mathematics",
                                 new String[]{"Number Theory", "Linear Algebra"});

        System.out.println(t1);
        System.out.println("t1.equals(t2): " + t1.equals(t2)); // true
        System.out.println("t1.equals(t3): " + t1.equals(t3)); // false

        // Setter demo
        t3.setDepartment("Applied Math");
        System.out.println("Updated department: " + t3.getDepartment());
    }
}