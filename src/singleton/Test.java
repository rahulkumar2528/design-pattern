package singleton;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Test {
	
	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, FileNotFoundException, IOException, ClassNotFoundException, CloneNotSupportedException {
//		Singleton obj1 = Singleton.getInstance();
//		System.out.println(obj1.hashCode());
//		
//		Singleton obj2 = Singleton.getInstance();
//		System.out.println(obj2.hashCode());
		
//		//1- singleton break using reflextion api
//		Constructor<Singleton> constructor = Singleton.class.getDeclaredConstructor();
//		constructor.setAccessible(true);
//		Singleton newInstance = constructor.newInstance();
//		System.out.println(newInstance.hashCode());
		
//		// 2- singletton break using deserialization
//		Singleton obj = Singleton.getInstance();
//		System.out.println(obj.hashCode());
//		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("abc.ob"));
//		oos.writeObject(obj);
//		System.out.println("serialzation done");
//		
//		ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ob"));
//		Singleton obj1 = (Singleton) ois.readObject();
//		System.out.println(obj1.hashCode());
		
		//3 - cloning break using singleton 
		
		Singleton obj = Singleton.getInstance();
		System.out.println(obj.hashCode());
		Singleton obj2 = (Singleton) obj.clone();
		System.out.println(obj2.hashCode());
		
		
	}
}
