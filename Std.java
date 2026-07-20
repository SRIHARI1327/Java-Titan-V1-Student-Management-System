import java.util.*;
public class Std{
    int id,year;
    String name,dep;
    int[] arrid;
    String[] arrname;
    int[] arryear;
    String[] ardep;

    static Scanner x = new Scanner(System.in);

public void setvalue(int n){
    arrid = new int[n];
    arrname = new String[n];
    arryear = new int[n];
    ardep = new String[n];
}
public void impoid(int p,int Id){
    arrid[p]=Id;
}
public void impSt(int p,String an){
    arrname[p]=an;
}
public void impY(int p,int y){
    arryear[p]=y;
}
public void impdep(int p,String d){
    ardep[p]=d;
}

public void discall(){
    if(arrid == null){
        System.out.println("There is no Data the Base is empty");
        return;
    }

    for(int i=0; i<arrid.length; i++){
        System.out.println("ID: " + arrid[i]);
        System.out.println("Name: " + arrname[i]);
        System.out.println("Year: " + arryear[i]);
        System.out.println("Department: " + ardep[i]);
        System.out.println();
    }
}

public void disc(int key1){
    int god = -1;
    if(arrid == null){
        System.out.println("There is no Data the Base is empty");
        return;
    }else{
        for(int i=0;i<arrid.length;i++){
        if(arrid[i]==key1){
            god=i;
            break;
        }
    }
}
    if(god == -1){
       System.out.println("Student not found");
        return;
    }else{
        System.out.println("ID :"+key1);
        System.out.println("Name :"+arrname[god]);
        System.out.println("Year :"+arryear[god]);
        System.out.println("Department :"+ardep[god]);
    }
}

public void getinfo(int n){
    for(int i=0;i<n;i++){
        System.out.println();
        System.out.println("Enter id of student "+(i+1)+":");
        id=x.nextInt();
        x.nextLine();
        impoid(i,id);
        System.out.println("Enter Name of student "+(i+1)+":");
        name=x.nextLine();
        impSt(i,name);
        System.out.println("Enter Year of student "+(i+1)+":");
        year=x.nextInt();
        x.nextLine();
        impY(i,year);
        System.out.println("Enter Department of student "+(i+1)+":");
        dep=x.nextLine();
        impdep(i,dep);  
        System.out.println("Inserted succesful of student "+(i+1)+":");

    }

}

public void getmoreinfo(){
    if(arrid == null) {
        System.out.println("There is no Data the Base is empty");
        return;
    }

    System.out.println("Enter the number of students to insert more:");
    int r = x.nextInt();
    x.nextLine();

    int oldSize = arrid.length;
    int newSize = oldSize + r;

    
    int[] newArrId = new int[newSize];
    String[] newArrName = new String[newSize];
    int[] newArrYear = new int[newSize];
    String[] newArrDep = new String[newSize];

    
    for(int i = 0; i < oldSize; i++) {
        newArrId[i] = arrid[i];
        newArrName[i] = arrname[i];
        newArrYear[i] = arryear[i];
        newArrDep[i] = ardep[i];
    }

    
    arrid = newArrId;
    arrname = newArrName;
    arryear = newArrYear;
    ardep = newArrDep;

    
    for(int i = oldSize; i < newSize; i++) {

        System.out.println("\nEnter id of student " + (i + 1) + ":");
        arrid[i] = x.nextInt();
        x.nextLine();

        System.out.println("Enter Name of student " + (i + 1) + ":");
        arrname[i] = x.nextLine();

        System.out.println("Enter Year of student " + (i + 1) + ":");
        arryear[i] = x.nextInt();
        x.nextLine();

        System.out.println("Enter Department of student " + (i + 1) + ":");
        ardep[i] = x.nextLine();

        System.out.println("Inserted successfully!");
    }
}


    public static void main(String[]args){
        Std o=new Std();
        while(true){
           System.out.println();
           System.out.println("---------------Main Menu---------------------");
           System.out.println("Enter 1 to insert ");
           System.out.println("Enter 2 to Display All");
           System.out.println("Enter 3 to search and Display");
           System.out.println("Enter 4 insert More value");
           System.out.println("Enter 5 to exit");
           System.out.println();

           int info=x.nextInt();
           int key1;
           switch(info){
            case 1:
               System.out.println("Enter number of students:");
               int n = x.nextInt();
               o.setvalue(n);
               o.getinfo(n);
               break;
            case 2:
                if(o.arrid==null){
                   System.out.println("There is no Data the Base is empty"); 
                }else{
                  o.discall();
                }    
                break; 
            case 3:
                if(o.arrid==null){
                   System.out.println("There is no Data the Base is empty"); 
                }else{
                   System.out.println("Enter student id:");
                   key1=x.nextInt();
                   o.disc(key1);
                }   
                break;
            case 4:
                o.getmoreinfo();
                break;    
            case 5:
                System.out.println("exited.....");
                System.exit(0);
            default :
               System.out.println("Invalid choice");
            
            }
        }
    }
       
        


}
    
