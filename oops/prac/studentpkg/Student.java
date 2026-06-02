package studentpkg;


public class Student {
    private int Roll;
    private String Name;
    private int Maths ;
    private int Physics ;
    private int Chemistry;

    public Student(int Roll, String Name, int Maths, int Physics, int Chemistry) {
        this.Roll = Roll;
        this.Name = Name;
        this.Maths = Maths;
        this.Physics = Physics;
        this.Chemistry = Chemistry;
    }

    public int total(){
        int sum = 0;
        sum = this.Maths+this.Physics+this.Chemistry;
        return sum;
    }

    public double percent(){
        int sum = 0;
        sum = this.Maths+this.Physics+this.Chemistry;
        return (sum/300.0 )* 100;
    }

    public String showData() {
        String details = "Roll: " + Roll + "\n"
                + "Name: " + Name + "\n"
                + "Maths: " + Maths + "\n"
                + "Physics: " + Physics + "\n"
                + "Chemistry: " + Chemistry + "\n"
                + "Total: " + total() + "\n"
                + "Percent: " + percent() + "%";
        //System.out.println(details);
        return details;
    }

}
