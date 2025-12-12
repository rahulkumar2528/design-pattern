package abstract_factory.car;

public class CarFactoryClient {

	public static void main(String[] args) {
		CarFactory northAmericaCarFactory = new NorthAmericaCarFactory();
		Car northAmericaCar = northAmericaCarFactory.createCar();
		CarSpecification northAmericaSpec = northAmericaCarFactory.createSpecification();
		
		northAmericaCar.assemble();
		northAmericaSpec.display();
		
		  // Creating cars for Europe
        CarFactory europeFactory = new EuropeCarFactory();
        Car europeCar = europeFactory.createCar();
        CarSpecification europeSpec = europeFactory.createSpecification();

        europeCar.assemble();
        europeSpec.display();
	}
	

}
