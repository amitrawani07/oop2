class LocalCall {

    // Private variables
    private int duration; // in minutes

    // Default Constructor
    public LocalCall() {
        this.duration = 0;
    }

    // Parameterized Constructor
    public LocalCall(int duration) {
        this.duration = duration;
    }

    // Getter & Setter
    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration >= 0) {
            this.duration = duration;
        } else {
            System.out.println("Invalid duration!");
        }
    }

    // Method to calculate units
    public int calculateUnits() {
        return (int) Math.ceil(duration / 3.0);
    }
}
//long-call

class LongCall {

    // Private variables
    private int duration;
    private String stdCode;
    private boolean isDayTime;

    // Default Constructor
    public LongCall() {
        this.duration = 0;
        this.stdCode = "011";
        this.isDayTime = true;
    }

    // Parameterized Constructor
    public LongCall(int duration, String stdCode, boolean isDayTime) {
        this.duration = duration;
        this.stdCode = stdCode;
        this.isDayTime = isDayTime;
    }

    // Getters and Setters
    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration >= 0) {
            this.duration = duration;
        }
    }

    public String getStdCode() {
        return stdCode;
    }

    public void setStdCode(String stdCode) {
        this.stdCode = stdCode;
    }

    public boolean isDayTime() {
        return isDayTime;
    }

    public void setDayTime(boolean isDayTime) {
        this.isDayTime = isDayTime;
    }

    // Method to calculate bill
    public double calculateBill() {

        double rate = 0;

        // Day Time Rates
        if (isDayTime) {
            if (stdCode.equals("011")) rate = 1.0;
            else if (stdCode.equals("022")) rate = 1.5;
            else if (stdCode.equals("044")) rate = 0.75;
        }
        // Night Time Rates
        else {
            if (stdCode.equals("011")) rate = 0.5;
            else if (stdCode.equals("022")) rate = 0.5;
            else if (stdCode.equals("044")) rate = 0.4;
        }

        // Units (per 2 minutes)
        int units = (int) Math.ceil(duration / 2.0);

        return units * rate;
    }
}
public class tele {
     public static void main(String[] args) {
        // Local Call Example
        LocalCall local = new LocalCall(7);
        System.out.println("Local Call Duration: " + local.getDuration() + " minutes");
        System.out.println("Local Call Units: " + local.calculateUnits());

        // Long Call Example
        LongCall std = new LongCall(5, "022", true);

        System.out.println("\nSTD Call Details:");
        System.out.println("Duration: " + std.getDuration());
        System.out.println("STD Code: " + std.getStdCode());
        System.out.println("Day Time: " + std.isDayTime());

        System.out.println("Total Bill: Rs " + std.calculateBill());
    }
}
