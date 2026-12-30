public class student
{
 public static void main(String args[])
  {
  int s1=90; //s=student
  int s2=92;
  int s3=91;
  int total=s1+s2+s3;
   double percentage = (total / 300.0) * 100;
  
   System.out.println("student 1 marks= " + s1);
  System.out.println("student 2 marks=" + s2);
  System.out.println("student 3 marks= " + s3);
   System.out.println("total marks= " + total);
  System.out.println("percentage= " + percentage);
  
  if(percentage>=80){
  System.out.println("Grade A+");
  }
  else if(percentage>=60){
  System.out.println("Grade B+");
  }
  else if(percentage>=40){
  System.out.println("Grade C+");
  }
  else if(percentage>=35){
  System.out.println("Grade D+");
  }
  else {
  System.out.println("Fail");
  }
  }
 }
