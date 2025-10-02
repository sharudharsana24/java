import java.util.Scanner;
class EmployeeDetails{
public static void main(String args[])
{
int empNo[]={1001,1002,1003,1004,1005,1006,1007};
String empName[]={"Arun","Siva","Kumar","Mani","Vinoth","Kanna","Anuja"};
String joinDate[]={"01/04/2009","12/12/2009","12/04/2009","13/04/2009","01/04/2009","01/04/2009","01/04/2009","01/04/2009"};
char desCode[]={'e','c','k','r','m','e','c'};
String dept[]={"R&D","PM","Acct","Frontdesk","Eng","Manufacture","Pm"};
int basic[]={20000,30000,10000,12000,50000,23000,29000};
int hra[]={8000,12000,8000,6000,20000,9000,12000};
int it[]={3000,9000,1000,2000,20000,4400,10000};

//without this 3 also we can run the code(optional)
char designationCode[]={'e','c','k','r','m'};
String designationName[]={"Engineer","Consaltant","Clerk","Receptionlist","Manager"};
int da[]={20000,32000,12000,15000,40000};



Scanner sc=new Scanner(System.in);
System.out.print("Enter Employee no:");
int empCode=sc.nextInt();
int index=-1;

for(int i=0;i<7;i++)
{
if(empNo[i]==empCode)
{
index=i;
break;
}
}
String designation="";
int dValue=0;
switch(desCode[index])
{
case 'e':
designation="Engineer";
dValue=20000;
break;
case 'c':
designation="Consultant";
dValue=32000;
break;
case 'k':
designation="Clerk";
dValue=12000;
break;
case 'r':
designation="Receptionest";
dValue=15000;
break;
case 'm':
designation="Manager";
dValue=40000;
}
int salary=basic[index]+hra[index]+dValue-it[index];
System.out.println("Emp.No.\t Emp.Name \t Department \t Designation \t Salary");
System.out.println(empNo[index] +"\t"+empName[index]+"\t"+dept[index]+"\t"+designation+"\t"+salary);
}
}
