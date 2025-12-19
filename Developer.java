public class Developer extends Employee{
    String program;
    Developer(String name,int id,double salary,String program)
    {
        super(name,id,salary);
        this.program=program;
    }
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Programming Language:"+program);
    }


    
}
