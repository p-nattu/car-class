package assignment;

class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Kate", "Jones", 27, 1.6, 50.0);
        Person person2 = new Person("John", "Christopher", "Smith", 65, 1.75, 80.0);

        Car car = new Car("フェラーリ", "赤");
        Bicycle bicycle = new Bicycle("ビアンキ", "緑");

        person1.buy(car);
        person2.buy(bicycle);

        // 仮：速度20
        car.setVelocity(20);
        // 仮：速度10
        bicycle.setVelocity(10);

        // 仮：時間3
        car.go(3);
        // 仮：時間1
        car.back(0);

        // 仮：時間0
        bicycle.go(0);
        // 仮：時間1
        bicycle.back(1);


        System.out.println("【車の情報】");
        car.printData();
        System.out.println("-----------------");
        System.out.println("【車の所有者の情報】");
        car.getOwner().printData();

        System.out.println("=================");
        System.out.println("【自転車の情報】");
        bicycle.printData();
        System.out.println("-----------------");
        System.out.println("【自転車の所有者の情報】");
        bicycle.getOwner().printData();

        System.out.println("=================");
        System.out.println("現在地の差：" + Vehicle.diff(car.getX(), bicycle.getX()));
    }
}