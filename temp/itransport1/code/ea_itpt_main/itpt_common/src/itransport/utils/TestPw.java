package itransport.utils;

public class TestPw {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ItptEncoder mjcu = new ItptEncoder();
		try {
			System.out.println(mjcu.decode("a2WgoVreAxMEMbmU/x2s8RKmBUZbVznbcCb2GaJrRFw="));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
