package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.CarService;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            UserService userService = context.getBean(UserService.class);
            CarService carService = context.getBean(CarService.class);


            userService.add(new User("User1", "Lastname1", "user1@mail.ru"));
            userService.add(new User("User2", "Lastname2", "user2@mail.ru"));
            userService.add(new User("User3", "Lastname3", "user3@mail.ru"));
            userService.add(new User("User4", "Lastname4", "user4@mail.ru"));


            carService.add(new Car("LADA", 2));
            carService.add(new Car("BMW", 6));
            carService.add(new Car("Opel", 1));
            carService.add(new Car("HONDA", 3));

            List<User> users = userService.listUsers();
            List<Car> cars = carService.listCars();

            System.out.println();
            users.forEach(System.out::println);
            System.out.println();

            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                Car car = cars.get(i % cars.size());
                user.setCar(car);
                userService.update(user);
            }

            System.out.println();
            List<User> updatedUsers = userService.listUsers();
            updatedUsers.forEach(user -> System.out.println("ID: " + user.getId() + ", Имя: " + user.getFirstName() + " , " + user.getCar()));
            ;
        }
    }
}
