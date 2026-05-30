import java.util.Scanner;
public class Fa2 {
  public static double getAvg(Student[] arr)
  {
	  if(arr==null || arr.length==0)
	  {
		  return 0;
	  }
	  int sum=0;int avg=0;
	  for(int i=0;i<arr.length;i++)
	  {
		 sum=sum+arr[i].getFee(); 
	  }
	  avg=sum/arr.length;
	  return avg;
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      Student[] arr=new Student[n];
      for(int i=0;i<n;i++)
      {
    	  int id=sc.nextInt();
    	  sc.nextLine();
    	  String name=sc.nextLine();
    	  int fee=sc.nextInt();
    	  arr[i]=new Student(id,name,fee);
      }
      double res=getAvg(arr);
      if(res!=0)
      {
    	  System.out.println(res);
      }
	}

}
class Student
{
	private int id;
	private String name;
	private int fee;
	public Student(int id,String name,int fee)
	{
		this.id=id;
		this.name=name;
		this.fee=fee;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public int getFee()
	{
		return fee;
	}
	public void setFee(int fee)
{
	this.fee=fee;
}
}
