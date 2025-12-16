package encapsulation;

public class ClockMain {

	public static void main(String[] args) {
		ClockTimes ct=new ClockTimes();
		ct.setHours(7,25,40);
		ct.getHours();
		
		
		
		Clock c=new Clock();
		c.setHr(5);
		c.getHr();
		c.setMi(19);
		c.getMi();
	//	c.setSe(61); -- answer 051919
		c.setSe(58);
		c.getSe();
		
		
		
		
		

	}

}
