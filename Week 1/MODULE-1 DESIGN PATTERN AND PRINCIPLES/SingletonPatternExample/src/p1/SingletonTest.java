package p1;

public class SingletonTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Logger logger1=Logger.getInstance();
		Logger logger2=Logger.getInstance();
		logger1.log("Application Started");
		logger2.log("User Logged In");
		if(logger1 == logger2) {
		    System.out.println("Both logger1 and logger2 refer to the same Logger instance.");
		} else {
		    System.out.println("Different Logger instances created.");
		}
	}

}

