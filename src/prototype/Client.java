package prototype;

public class Client {

	private static final String NetworkConnection = null;

	public static void main(String[] args) throws InterruptedException {
		
		NetworkConnection networkConnection = new NetworkConnection();
		networkConnection.setIp("192.168.4.4");
		networkConnection.loadimportantData();
		System.out.println(networkConnection);
		NetworkConnection networkConnection2 = null;
		NetworkConnection networkConnection3 = null;
		try {
			networkConnection2 = (NetworkConnection) networkConnection.clone();
			System.out.println(networkConnection2);
			networkConnection3 = (NetworkConnection) networkConnection.clone();
			System.out.println(networkConnection3);
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		
		
	}

}
