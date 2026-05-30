import java.util.Scanner;
import java.util.*;
public class Avg {
    
    public static Sample checkBy(Sample[] arr,String dname)
    {
    	if(arr==null || arr.length==0)
    	{
    		return null;
    	}
    	Sample c=null;
    	for(int i=0;i<arr.length;i++)
    	{
    		if(arr[i].getM3().equals(dname))
    		{
    			c= arr[i];
    			return c;
    		}
    	}
    	System.out.println("Not found");
    	 return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Sample[] arr = new Sample[n];
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            int id = sc.nextInt();
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            sc.nextLine();
            String m3 = sc.nextLine();

            arr[i] = new Sample(name, id, m1, m2, m3);
        }
        
        
        String dname=sc.nextLine();
        Sample re=checkBy(arr,dname);
        if(re!=null)
        {
        	System.out.println(re.getName());
        	System.out.println(re.getId());
        	System.out.println(re.getM1());
        	System.out.println(re.getM2());
        	System.out.println(re.getM3());
        }
        
       
    }
}

class Sample {
    private String name;
    private int id;
    private int m1;
    private int m2;
    private String m3;

    public Sample(String name, int id, int m1, int m2, String m3) {
        this.name = name;
        this.id = id;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getM1() {
        return m1;
    }

    public void setM1(int m1) {
        this.m1 = m1;
    }

    public int getM2() {
        return m2;
    }

    public void setM2(int m2) {
        this.m2 = m2;
    }

    public String getM3() {
        return m3;
    }

    public void setM3(String m3) {
        this.m3 = m3;
    }
}
