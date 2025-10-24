public class Main {
    public static void main(String[] args) {
        Car car1 = new Car(); // Создаём объект первого авто Car Toyota Rav4
        car1.model = "Toyota Rav4"; //Названия поля модели первого авто
        car1.year = 2020; // Год выпуска первого авто
        car1.makeBeBe(); // Выведет: Toyota Rav4 делает Be-Be!

        Car car2 = new Car(); // Создаём объект второго авто Car BMW M5
        car2.model = "BMW M5"; //Названия поля модели второго авто
        car2.year = 2018; // Год выпуска второго авто
        car2.makeBeBe(); // Выведет: BMW M5 делает Be-Be!

        // Создаём третий объект Car
        Car car3 = new Car(); // Создаём объект третьего авто Car Lada Vesta
        car3.model = "Lada Vesta"; //Названия поля модели третьего авто
        car3.year = 2025; // Год выпуска третьего авто
        car3.makeBeBe(); // Выведет: Lada Vesta делает Be-Be!
    }
}