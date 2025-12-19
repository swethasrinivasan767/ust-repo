public class Manager extends Employee{
int teamsize;
    Manager(String name, int id, double salary,int teamsize)
    {
        super(name,id,salary);
        this .teamsize=teamsize;
    }
 public void displayDetails(){
      super.displayDetails();
        System.out.println("Team size:"+teamsize);
    }

    
}
