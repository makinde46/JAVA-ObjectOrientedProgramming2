private static void runCarRentalSystem() {
    RentalAgency agency = new RentalAgency();

    agency.addCar(new Car("TY1", "Mahindra", "India", 70));
    agency.addCar(new Car("HC", "Isuzu", "D-max", 90));
    agency.addCar(new Car("FF", "Ford", "Murstung", 35));

    agency.addCustomer(new Customer("Customer1", "Jeff", "jeff@gmail.com"));
    agency.addCustomer(new Customer("Customer2", "Makinde", "makinde@gmail.com"));

    Scanner sc = new Scanner(System.in);
    int choice;

    do {
        System.out.println("\nCar Rental System");
        System.out.println("1. View Available Cars");
        System.out.println("2. Rent a Car");
        System.out.println("3. Return a Car");
        System.out.println("4. View Rental Records");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");

        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            sc.next();
        }
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                agency.viewAvailableCars();
                break;
            case 2:
                System.out.print("Enter Car ID: ");
                String carId = sc.next();
                System.out.print("Enter Customer ID: ");
                String custId = sc.next();
                System.out.print("Enter rental days: ");
                while (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Enter a number for days.");
                    sc.next();
                }
                int days = sc.nextInt();
                agency.rentCar(carId, custId, days);
                break;
            case 3:
                System.out.print("Enter Car ID to return: ");
                String returnCarId = sc.next();
                agency.returnCar(returnCarId);
                break;
            case 4:
                agency.viewRentals();
                break;
            case 0:
                System.out.println("Exiting System...");
                break;
            default:
                System.out.println("Invalid choice. Try again.");
        }
    } while (choice != 0);

}