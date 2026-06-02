class Myclass{
    private int intVal;
    private float floatVal;
    private double doubleVal;

    Myclass(int intVal,float floatVal,double doubleVal){
        this.intVal = intVal;
        this.floatVal = floatVal;
        this.doubleVal = doubleVal;
    }

    public int getIntVal(){
        return this.intVal;
    }

    public float getFloatVal(){
        return this.floatVal;
    }
    
    public double getDoubleVal(){
        return this.doubleVal;
    }

    public void setIntVal(int val){
        this.intVal = val;
    }

    public void setFloatVal(float val){
        this.floatVal = val;
    }


    public void setDoubleVal(double val){
        this.doubleVal = val;
    }

    //abs
    public int abs(int val){
        if(val<0){
            return -val;
        }
        return val;
    }
    
    public float abs(float val){
        if(val<0){
            return -val;
        }
        return val;
    }

    public double abs(double val){
        if(val<0){
            return -val;
        }
        return val;
    }

}

public class poly{
    public static void main(String args[]){
        Myclass obj = new Myclass(-1,-1.2f,-10.35);
        System.out.println(obj.getDoubleVal());
        System.out.println(obj.getIntVal());
        obj.setIntVal(-2);
        System.out.println(obj.getIntVal());
        System.out.println(obj.abs(-6));
        System.out.println(obj.abs(-2.5f));
        System.out.println(obj.abs(-23.12));
    }
}