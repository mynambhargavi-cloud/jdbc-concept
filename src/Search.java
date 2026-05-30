import java.util.Scanner;
public class Search {
	public static Match methodName(Match[] arr,String sname)
	{
		if(arr==null || arr.length==0)
		{
			return null;
		}
		for (Match ele : arr) {
            if (ele.getName().equals(sname)) {
                return ele;
            }
        }
        System.out.println("Not found");
        return null;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Match[] arr=new Match[n];
		for(int i=0;i<n;i++)
		{
			int id=sc.nextInt();
			sc.nextLine();
			String name=sc.nextLine();
			double fee=sc.nextDouble();
			int deptno=sc.nextInt();
			arr[i]=new Match(id,name,fee,deptno);
		}
		sc.nextLine();
		String sname=sc.nextLine();
		Match res=methodName(arr,sname);
		if(res!=null)
		{
			System.out.println("id: "+res.getId());
			System.out.println("Name: "+res.getName());
			System.out.println("Fee: "+res.getFee());
			System.out.println("deptno: "+res.getDeptno());
		}

	}

}

class Match
{
	private int id;
	private String name;
	private double fee;
	private int deptno;
	public Match(int id,String name,double fee,int deptno )
	{
		this.id=id;
		this.name=name;
		this.fee=fee;
		this.deptno=deptno;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public String  getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public double getFee()
	{
		return fee;
	}
	public void setFee(double fee)
	{
		this.fee=fee;
	}
	public int getDeptno()
	{
		return deptno;
	}
	public void setDeptno(int deptno)
	{
		this.deptno=deptno;
	}
	
}