import java.util.*;
import java.time.LocalTime;
class GoodMorning{
	public static void main(String[] args){
	
	LocalTime now = LocalTime.now();

	LocalTime start = LocalTime.of(5,0);
	LocalTime end = LocalTime.of(12,0);

	if((now.isAfter(start) || now.equals(start)) && now.isBefore(end)){
		System.out.println("Good Morning !");
	}else{
		System.out.println("Not Good Morning");
	}
}
}