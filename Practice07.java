package semester1.practice07;

import java.util.Arrays;

public class Practice07 {

    public static void main(String[] args) {
        task1();  task2();  task3();  task4();  task5();
        task6();  task7();  task8();  task9();  task10();
        task11(); task12(); task13(); task14(); task15();
        task16(); task17(); task18(); task19(); task20();
        task21(); task22(); task23(); task24(); task25();
        task26(); task27(); task28(); task29(); task30();
        task31(); task32(); task33(); task34(); task35();
        task36(); task37(); task38(); task39(); task40();
    }

    static void task1() {
        System.out.println("\nЗавдання 1: Клас Book");
        Book defaultBook = new Book();
        Book kobzar = new Book("Кобзар", "Тарас Шевченко", 1840, 250.0);
        Book invalidBook = new Book("Тест", "Автор", -5, -10.0);
        defaultBook.printInfo();
        kobzar.printInfo();
        invalidBook.printInfo();
    }

    static void task2() {
        System.out.println("\nЗавдання 2: Клас Student");
        Student s1 = new Student("Олена", 19, 4.8);
        Student s2 = new Student("Максим", 200, 7.5);
        Student s3 = new Student("Ірина", 20, 4.0);
        s1.printStudent();
        s2.printStudent();
        s3.printStudent();
    }

    static void task3() {
        System.out.println("\nЗавдання 3: Клас BankAccount");
        BankAccount account = new BankAccount("UA001", "Андрій", 1000);
        account.printAccount();
        account.deposit(500);
        account.printAccount();
        boolean ok = account.withdraw(300);
        System.out.println("Зняття 300 грн: " + ok);
        boolean tooMuch = account.withdraw(5000);
        System.out.println("Зняття 5000 грн: " + tooMuch);
        account.printAccount();
    }

    static void task4() {
        System.out.println("\nЗавдання 4: Клас Point2D");
        Point2D origin = new Point2D();
        Point2D p = new Point2D(3, 4);
        origin.printPoint();
        p.printPoint();
        System.out.println("Відстань p до початку координат: " + p.distanceToOrigin());
        System.out.println("Відстань p до (6; 8): " + p.distanceTo(6, 8));
        System.out.println("Відстань початку до (1; 1): " + origin.distanceTo(1, 1));
    }

    static void task5() {
        System.out.println("\nЗавдання 5: Клас Product");
        Product laptop = new Product("Ноутбук", 30000, 4, "Електроніка");
        laptop.printProduct();
        laptop.applyDiscount(20);
        laptop.printProduct();
        laptop.applyDiscount(150);
    }

    static void task6() {
        System.out.println("\nЗавдання 6: Клас Time");
        Time time = new Time(23, 59, 58);
        for (int i = 0; i < 4; i++) {
            System.out.println(time.toUniversalString() + " | " + time.toStandardString());
            time.tick();
        }
        Time invalid = new Time(30, 70, 80);
        System.out.println("Некоректний час: " + invalid.toUniversalString());
    }

    static void task7() {
        System.out.println("\nЗавдання 7: Клас Rectangle");
        Rectangle unit = new Rectangle();
        Rectangle square = new Rectangle(5);
        Rectangle rect = new Rectangle(4, 6);
        System.out.println("Одиничний: площа " + unit.getArea() + ", периметр " + unit.getPerimeter()
                + ", квадрат: " + unit.isSquare());
        System.out.println("Квадрат: площа " + square.getArea() + ", периметр " + square.getPerimeter()
                + ", квадрат: " + square.isSquare());
        System.out.println("Прямокутник: площа " + rect.getArea() + ", периметр " + rect.getPerimeter()
                + ", квадрат: " + rect.isSquare());
    }

    static void task8() {
        System.out.println("\nЗавдання 8: Клас Employee");
        Employee employee = new Employee(1, "Петренко Іван", "Програміст", 40000);
        employee.printBadge();
        employee.raiseSalary(15);
        employee.printBadge();
        System.out.printf("Річний дохід: %.2f грн%n", employee.getAnnualSalary());
    }

    static void task9() {
        System.out.println("\nЗавдання 9: Клас User");
        User u1 = new User("admin", "admin@site.com", "ADMIN", true);
        User u2 = new User("alex", "alex@mail.com");
        User u3 = new User("maria");
        User u4 = new User();
        u1.printProfile();
        u2.printProfile();
        u3.printProfile();
        u4.printProfile();
    }

    static void task10() {
        System.out.println("\nЗавдання 10: Клас Fraction");
        Fraction f1 = new Fraction(6, 8);
        Fraction f2 = new Fraction(5);
        Fraction f3 = new Fraction();
        Fraction f4 = new Fraction(3, -6);
        Fraction f5 = new Fraction(1, 0);
        f1.print();
        f2.print();
        f3.print();
        f4.print();
        f5.print();
        System.out.println("6/8 у десятковому вигляді: " + f1.toDouble());
    }

    static void task11() {
        System.out.println("\nЗавдання 11: Клас Car");
        Car newCar = new Car("Toyota", "Camry", 2024);
        newCar.printCar();
        newCar.drive(50);
        newCar.startEngine();
        newCar.drive(150);
        newCar.stopEngine();
        newCar.printCar();
        Car defaultCar = new Car();
        defaultCar.printCar();
    }

    static void task12() {
        System.out.println("\nЗавдання 12: Клас SmartBulb");
        SmartBulb master = new SmartBulb(80, 3000, false);
        SmartBulb short1 = new SmartBulb(30);
        SmartBulb def = new SmartBulb();
        SmartBulb outOfRange = new SmartBulb(150, 9000, true);
        master.printStatus();
        short1.printStatus();
        def.printStatus();
        outOfRange.printStatus();
    }

    static void task13() {
        System.out.println("\nЗавдання 13: Клас QueryBuilder");
        String sql = new QueryBuilder("users").select("id, name, email").where("age >= 18").build();
        System.out.println(sql);
        String simpleSql = new QueryBuilder("orders").build();
        System.out.println(simpleSql);
    }

    static void task14() {
        System.out.println("\nЗавдання 14: Клас CoffeeOrder");
        CoffeeOrder full = new CoffeeOrder("Лате", "Large", 2, true);
        CoffeeOrder withSize = new CoffeeOrder("Капучино", "Small");
        CoffeeOrder basic = new CoffeeOrder("Еспресо");
        full.printReceipt();
        withSize.printReceipt();
        basic.printReceipt();
    }

    static void task15() {
        System.out.println("\nЗавдання 15: Клас Box");
        Box cube = new Box(3, "Картон");
        Box copy = new Box(cube);
        Box custom = new Box(2, 3, 4, "Дерево");
        cube.printBox();
        copy.printBox();
        custom.printBox();
        System.out.println("Об'єми куба і копії однакові: " + (cube.getVolume() == copy.getVolume()));
        System.out.println("Це один і той самий об'єкт: " + (cube == copy));
        System.out.println("Площа поверхні куба: " + cube.getSurfaceArea());
    }

    static void task16() {
        System.out.println("\nЗавдання 16: Клас FlightTicket");
        FlightTicket ticket = new FlightTicket("T-1001", "Ірина Коваль", "PS101", "Київ", "Львів");
        ticket.assignSeat("12A");
        ticket.printBoardingPass();
        FlightTicket withBaggage = new FlightTicket("T-1002", "Олег Мельник", "PS202", "Одеса", "Київ", "7C", true);
        withBaggage.printBoardingPass();
    }

    static void task17() {
        System.out.println("\nЗавдання 17: Клас MathOperations");
        MathOperations math = new MathOperations();
        System.out.println("add(int, int): " + math.add(2, 3));
        System.out.println("add(double, double): " + math.add(2.5, 3.5));
        System.out.println("add(int, int, int): " + math.add(1, 2, 3));
        System.out.println("add(String, String): " + math.add("Hello", "world"));
        System.out.println("multiply(int, int): " + math.multiply(4, 5));
        System.out.println("multiply(double, double): " + math.multiply(1.5, 4.0));
        System.out.println("multiply(String, int): " + math.multiply("ab", 3));
    }

    static void task18() {
        System.out.println("\nЗавдання 18: Клас DocumentPrinter");
        DocumentPrinter printer = new DocumentPrinter();
        printer.print("Звичайний рядок");
        printer.print(123);
        printer.print(3.14159265, 3);
        printer.print(new String[]{"перший рядок", "другий рядок", "третій рядок"});
        printer.print("великими літерами", true);
        printer.print("без змін", false);
    }

    static void task19() {
        System.out.println("\nЗавдання 19: Клас AreaCalculator");
        AreaCalculator calc = new AreaCalculator();
        System.out.println("Квадрат (сторона 4): " + calc.calculateArea(4.0));
        System.out.println("Прямокутник (3 x 5): " + calc.calculateArea(3.0, 5.0));
        System.out.printf("Круг (радіус 2): %.2f%n", calc.calculateArea(2.0, true));
        System.out.println("Трикутник (3, 4, 5): " + calc.calculateArea(3.0, 4.0, 5.0));
        System.out.println("Трапеція (основи 4 і 6, висота 3): " + calc.calculateArea(4.0, 6.0, 3.0, true));
    }

    static void task20() {
        System.out.println("\nЗавдання 20: Клас Logger");
        Logger logger = new Logger();
        logger.log("Програму запущено");
        logger.log("WARN", "Мало вільної пам'яті");
        logger.log("ERROR", 404, "Файл не знайдено");
        logger.log("DB", "З'єднання встановлено", true);
    }

    static void task21() {
        System.out.println("\nЗавдання 21: Клас ArraySearcher");
        ArraySearcher searcher = new ArraySearcher();
        int[] numbers = {5, 8, 12, 8, 20};
        String[] words = {"Java", "Python", "Kotlin"};
        System.out.println("Число 8: " + searcher.find(numbers, 8));
        System.out.println("Число 8 починаючи з індексу 2: " + searcher.find(numbers, 8, 2));
        System.out.println("Число 99: " + searcher.find(numbers, 99));
        System.out.println("Слово Python: " + searcher.find(words, "Python"));
        System.out.println("Слово python без ігнорування регістру: " + searcher.find(words, "python", false));
        System.out.println("Слово python з ігноруванням регістру: " + searcher.find(words, "python", true));
    }

    static void task22() {
        System.out.println("\nЗавдання 22: Клас DateService");
        DateService date = new DateService(15, 3, 2024);
        date.printDate();
        date.add(20);
        date.printDate();
        date.add(0, 3);
        date.printDate();
        date.add(5, 2, 1);
        date.printDate();
    }

    static void task23() {
        System.out.println("\nЗавдання 23: Клас SalaryCalculator");
        SalaryCalculator calc = new SalaryCalculator();
        System.out.println("Лише ставка: " + calc.calculate(30000.0));
        System.out.println("Ставка + премія 5000: " + calc.calculate(30000.0, 5000.0));
        System.out.printf("Ставка + 10%% бонус без податку: %.2f%n", calc.calculate(30000.0, 10.0, false));
        System.out.printf("Ставка + 10%% бонус з податком 19.5%%: %.2f%n", calc.calculate(30000.0, 10.0, true));
        System.out.println("Ставка + 8 год понаднормових по 250: " + calc.calculate(30000.0, 8, 250.0));
    }

    static void task24() {
        System.out.println("\nЗавдання 24: Клас ArrayFilter");
        ArrayFilter filter = new ArrayFilter();
        int[] data = {12, 5, 8, 19, 24, 3, 16};
        System.out.println("Масив: " + Arrays.toString(data));
        System.out.println("Більші за 10: " + Arrays.toString(filter.filter(data, 10)));
        System.out.println("У діапазоні [5; 16]: " + Arrays.toString(filter.filter(data, 5, 16)));
        System.out.println("Парні: " + Arrays.toString(filter.filter(data, true)));
        System.out.println("Непарні: " + Arrays.toString(filter.filter(data, false)));
    }

    static void task25() {
        System.out.println("\nЗавдання 25: Клас UserAccount");
        UserAccount a1 = new UserAccount("olena", "olena@mail.com");
        UserAccount a2 = new UserAccount("maksym", "maksym@mail.com");
        UserAccount a3 = new UserAccount("iryna", "iryna@mail.com");
        a1.printAccount();
        a2.printAccount();
        a3.printAccount();
        System.out.println("Наступний вільний ID: " + UserAccount.getNextAvailableId());
        UserAccount.resetIdSequence(5000);
        UserAccount a4 = new UserAccount("petro", "petro@mail.com");
        a4.printAccount();
    }

    static void task26() {
        System.out.println("\nЗавдання 26: Клас ServerConfig");
        for (int user = 1; user <= 6; user++) {
            boolean connected = ServerConfig.connect();
            if (connected) {
                System.out.println("Користувач " + user + ": підключено");
            } else {
                System.out.println("Користувач " + user + ": відмова, ліміт вичерпано");
            }
        }
        ServerConfig.printServerStatus();
        ServerConfig.disconnect();
        ServerConfig.printServerStatus();
    }

    static void task27() {
        System.out.println("\nЗавдання 27: Клас MathUtils");
        System.out.println("PI = " + MathUtils.PI + ", E = " + MathUtils.E);
        System.out.println("5! = " + MathUtils.factorial(5));
        System.out.println("2^10 = " + MathUtils.power(2, 10));
        System.out.println("2^-3 = " + MathUtils.power(2, -3));
        System.out.println("НСД(48, 18) = " + MathUtils.gcd(48, 18));
        System.out.println("clamp(15, 0, 10) = " + MathUtils.clamp(15, 0, 10));
        System.out.println("clamp(-4, 0, 10) = " + MathUtils.clamp(-4, 0, 10));
        System.out.println("clamp(7, 0, 10) = " + MathUtils.clamp(7, 0, 10));
    }

    static void task28() {
        System.out.println("\nЗавдання 28: Клас CurrencyExchange");
        System.out.printf("10000 грн = %.2f USD%n", CurrencyExchange.uahToUsd(10000));
        System.out.printf("100 USD = %.2f грн%n", CurrencyExchange.usdToUah(100));
        System.out.printf("100 EUR = %.2f грн%n", CurrencyExchange.eurToUah(100));
        CurrencyExchange.updateRates(42.0, 46.0);
        System.out.println("Курси оновлено");
        System.out.printf("10000 грн = %.2f USD%n", CurrencyExchange.uahToUsd(10000));
        System.out.printf("100 USD = %.2f грн%n", CurrencyExchange.usdToUah(100));
        System.out.printf("100 EUR = %.2f грн%n", CurrencyExchange.eurToUah(100));
    }

    static void task29() {
        System.out.println("\nЗавдання 29: Клас FleetCar");
        FleetCar car1 = new FleetCar("VIN-001", 10000);
        FleetCar car2 = new FleetCar("VIN-002", 25000);
        FleetCar car3 = new FleetCar("VIN-003", 0);
        car1.addTrip(120);
        car2.addTrip(300);
        car3.addTrip(80);
        car1.printCar();
        car2.printCar();
        car3.printCar();
        FleetCar.printFleetSummary();
    }

    static void task30() {
        System.out.println("\nЗавдання 30: Клас StringUtils");
        System.out.println("\"А роза упала на лапу Азора\" паліндром: " + StringUtils.isPalindrome("А роза упала на лапу Азора"));
        System.out.println("\"Привіт\" паліндром: " + StringUtils.isPalindrome("Привіт"));
        System.out.println("reverse(\"Привіт\") = " + StringUtils.reverse("Привіт"));
        System.out.println("Голосних у \"Програмування\": " + StringUtils.countVowels("Програмування"));
        System.out.println(StringUtils.maskCardNumber("1234 5678 9012 3456"));
    }

    static void task31() {
        System.out.println("\nЗавдання 31: Клас GameSession");
        GameSession[] sessions = new GameSession[4];
        String[] hosts = {"Alex", "Bob", "Carol", "Dave"};
        for (int i = 0; i < sessions.length; i++) {
            sessions[i] = GameSession.createSession(hosts[i]);
            if (sessions[i] == null) {
                System.out.println("Сесію для " + hosts[i] + " не створено (null)");
            } else {
                sessions[i].printSession();
            }
        }
        sessions[0].terminate();
        GameSession again = GameSession.createSession("Dave");
        again.printSession();
    }

    static void task32() {
        System.out.println("\nЗавдання 32: Клас PhysicsEngine");
        double energy = PhysicsEngine.restEnergy(0.001);
        System.out.println("Енергія спокою 1 грама: " + energy + " Дж");
        System.out.printf("Відстань падіння за 5 с: %.2f м%n", PhysicsEngine.freeFallDistance(5));
        System.out.printf("Кінетична енергія 2 кг при 10 м/с: %.2f Дж%n", PhysicsEngine.kineticEnergy(2, 10));
    }

    static void task33() {
        System.out.println("\nЗавдання 33: Point та LineSegment");
        LineSegment segment = new LineSegment(new Point(0, 0), new Point(6, 8));
        segment.printSegment();
        System.out.println("Довжина: " + segment.getLength());
        Point mid = segment.getMidPoint();
        System.out.println("Середина: (" + mid.getX() + "; " + mid.getY() + ")");
        LineSegment second = new LineSegment(1, 1, 4, 5);
        second.printSegment();
        System.out.println("Довжина: " + second.getLength());
    }

    static void task34() {
        System.out.println("\nЗавдання 34: Банківський переказ");
        ClientAccount ivan = new ClientAccount("UA11", "Іван", 10000);
        ClientAccount maria = new ClientAccount("UA22", "Марія", 2000);
        boolean ok = ivan.transferTo(maria, 3500);
        System.out.println("Переказ 3500 грн: " + ok);
        System.out.println("Переказ самому собі: " + ivan.transferTo(ivan, 100));
        System.out.println("Переказ 100000 грн: " + ivan.transferTo(maria, 100000));
        System.out.println("Переказ неіснуючому отримувачу: " + ivan.transferTo(null, 100));
        ivan.printAccount();
        maria.printAccount();
    }

    static void task35() {
        System.out.println("\nЗавдання 35: Автомобіль та Двигун");
        Engine engine = new Engine("ENG-777", 250);
        CarWithEngine car = new CarWithEngine("Audi", "A6", engine);
        car.printSpecs();
        car.startCar();
        car.printSpecs();
        car.turnOff();
        car.printSpecs();
    }

    static void task36() {
        System.out.println("\nЗавдання 36: Комп'ютерний конструктор");
        Processor cpu = new Processor("Ryzen 7", 4.2, 12000);
        Memory ram16 = new Memory(16, 3200, 2500);
        Computer pc = new Computer("Ігровий ПК", cpu, ram16, 3000);
        pc.printSpecs();
        System.out.println("Ціна: " + pc.calculateTotalPrice() + " грн");
        Memory ram32 = new Memory(32, 3600, 5200);
        pc.upgradeMemory(ram32);
        pc.printSpecs();
        System.out.println("Нова ціна: " + pc.calculateTotalPrice() + " грн");
    }

    static void task37() {
        System.out.println("\nЗавдання 37: Дуель героїв");
        Hero knight = new Hero("Лицар", 100, 18, 5);
        Hero orc = new Hero("Орк", 120, 15, 3);
        int round = 1;
        while (knight.isAlive() && orc.isAlive()) {
            System.out.println("Раунд " + round);
            knight.attack(orc);
            if (orc.isAlive()) {
                orc.attack(knight);
            }
            round++;
        }
        if (knight.isAlive()) {
            System.out.println("Переможець: " + knight.getName());
        } else {
            System.out.println("Переможець: " + orc.getName());
        }
    }

    static void task38() {
        System.out.println("\nЗавдання 38: Покупка в магазині");
        ShopProduct phone = new ShopProduct(1, "Смартфон", 15000);
        ShopProduct case1 = new ShopProduct(2, "Чохол", 500);
        ShopProduct charger = new ShopProduct(3, "Зарядка", 800);

        Customer rich = new Customer("Олег", 20000);
        Order order1 = new Order(rich, 5);
        order1.addProduct(phone);
        order1.addProduct(case1);
        order1.addProduct(charger);
        System.out.println("Сума замовлення: " + order1.calculateTotal());
        order1.checkout();

        Customer poor = new Customer("Ірина", 1000);
        Order order2 = new Order(poor, 5);
        order2.addProduct(phone);
        order2.checkout();
    }

    static void task39() {
        System.out.println("\nЗавдання 39: Vector3D");
        Vector3D a = new Vector3D(1, 0, 0);
        Vector3D b = new Vector3D(0, 1, 0);
        Vector3D zero = new Vector3D();
        System.out.print("a + b = ");
        a.add(b).printVector();
        System.out.println("a · b = " + a.dotProduct(b));
        System.out.print("a x b = ");
        a.crossProduct(b).printVector();
        System.out.println("a перпендикулярний b: " + a.isOrthogonalTo(b));
        System.out.println("a дорівнює b: " + a.isEqualTo(b));
        System.out.println("a дорівнює копії a: " + a.isEqualTo(new Vector3D(1, 0, 0)));
        System.out.print("Нульовий вектор: ");
        zero.printVector();
    }

    static void task40() {
        System.out.println("\nЗавдання 40: Бібліотечний фонд");
        LibraryCatalog library = new LibraryCatalog(5);
        library.addBook(new BookItem("111", "Кобзар", "Тарас Шевченко"));
        library.addBook(new BookItem("222", "Лісова пісня", "Леся Українка"));
        library.addBook(new BookItem("333", "Тіні забутих предків", "Михайло Коцюбинський"));
        library.printCatalog();
        library.borrowBook("Кобзар");
        library.printCatalog();
        library.borrowBook("Кобзар");
        library.borrowBook("Енеїда");
    }
}
