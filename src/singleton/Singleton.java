package singleton;

import java.io.Serializable;

import javax.management.RuntimeErrorException;

public class Singleton implements Serializable, Cloneable{


	private static final long serialVersionUID = 1L;
	
	private static Singleton singleton;
	
	//avoid creating using reflextion api
	private Singleton() {
		if(singleton != null) {
			throw new RuntimeErrorException(null, "You are trying to break Singleton Pattern");
		}
	}
	
	//avoid to creating multple multiple thread simuntasneuoly
	public static Singleton getInstance() {
		if (singleton == null) {
			synchronized (Singleton.class) {
				if (singleton == null) {
					singleton = new Singleton();
				}
			}
		}
		return singleton;
	}
	
	//avoid from deserizatiion
	public Object readResolve() {
		return singleton;
	}

	//avoid cloning
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return singleton;
	}
	
	
}
