 class Staff {

    private int code;
    private String name;

    // Default Constructor
    public Staff() {
        code = 0;
        name = "";
    }

    // Parameterized Constructor
    public Staff(int code, String name) {
        this.code = code;
        this.name = name;
    }

    // Getters & Setters
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Display method
    public void display() {
        System.out.println("Code: " + code);
        System.out.println("Name: " + name);
    }
}

 class Teacher extends Staff {

    private String subject;
    private String publication;

    public Teacher() {
        super();
        subject = "";
        publication = "";
    }

    public Teacher(int code, String name, String subject, String publication) {
        super(code, name);
        this.subject = subject;
        this.publication = publication;
    }

    public void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Publication: " + publication);
    }
}

 class Officer extends Staff {

    private String grade;

    public Officer() {
        super();
        grade = "";
    }

    public Officer(int code, String name, String grade) {
        super(code, name);
        this.grade = grade;
    }

    public void display() {
        super.display();
        System.out.println("Grade: " + grade);
    }
}

class Typist extends Staff {

    private int speed;

    public Typist() {
        super();
        speed = 0;
    }

    public Typist(int code, String name, int speed) {
        super(code, name);
        this.speed = speed;
    }

    public void display() {
        super.display();
        System.out.println("Speed: " + speed + " wpm");
    }
}

 class RegularTypist extends Typist {

    private double remuneration;

    public RegularTypist() {
        super();
        remuneration = 0;
    }

    public RegularTypist(int code, String name, int speed, double remuneration) {
        super(code, name, speed);
        this.remuneration = remuneration;
    }

    public void display() {
        super.display();
        System.out.println("Remuneration: " + remuneration);
    }
}

 class CasualTypist extends Typist {

    private double dailyWages;

    public CasualTypist() {
        super();
        dailyWages = 0;
    }

    public CasualTypist(int code, String name, int speed, double dailyWages) {
        super(code, name, speed);
        this.dailyWages = dailyWages;
    }

    public void display() {
        super.display();
        System.out.println("Daily Wages: " + dailyWages);
    }
}


public class Driver {

    public static void main(String[] args) {
        Staff s = new Staff(3,"Stark");
        Teacher t = new Teacher(1, "Amit", "Math", "XYZ Publication");
        Officer o = new Officer(2, "Rahul", "A");
        RegularTypist rt = new RegularTypist(3, "Sita", 50, 20000);
        CasualTypist ct = new CasualTypist(4, "Ravi", 40, 500);

        System.out.println("staff Datils");
        s.display();
        System.out.println("\nTeacher Details:");
        t.display();

        System.out.println("\nOfficer Details:");
        o.display();

        System.out.println("\nRegular Typist Details:");
        rt.display();

        System.out.println("\nCasual Typist Details:");
        ct.display();
    }
}
