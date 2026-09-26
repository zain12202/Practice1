public class Date{
       private int day;
	private int month;
	private int year;
  
  Date(){
         day=04;
         month=12;
         year=2006;
}
  public void display(){
  	System.out.printf("%d-%d-%d",day,month,year);
}
}