package abstract_factory.car;

public interface CarFactory {
	Car createCar();
    CarSpecification createSpecification();
}
