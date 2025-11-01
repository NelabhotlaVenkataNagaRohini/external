
public interface Currency { 
public void converter();
}
class DollarToINR implements Currency{ 
@Override
public void converter() { 
System.out.println("Enter the Dollar Price"); 
Scanner scanner = new Scanner(System.in); 
int currency = scanner.nextInt();
System.out.println("The INR price is %.2f", (double) currency*75);
}
}
 class EuroToINR implements Currency{ 
@Override
public void converter() { 
System.out.println("Enter the EURO Price"); 
Scanner scanner = new Scanner(System.in); 
int currency = scanner.nextInt();
System.out.println("The INR price is %.2f" , (double) currency*88);
}
}
 class INRToDollar implements Currency{ 
@Override
public void converter() { 
System.out.println("Enter the INR Price"); 
Scanner scanner = new Scanner(System.in); 
int currency = scanner.nextInt();
System.out.println("The Dollar price is %.2f", (double)currency/75);
}
}
 class INRToEuro implements Currency{ 
@Override
public void converter() { 
System.out.println("Enter the INR Price"); 
Scanner scanner = new Scanner(System.in); 
int currency = scanner.nextInt();
System.out.println("The EURO price is %.2f" , (double) currency/88);
} 
}
 class INRToYen implements Currency{ 
@Override
public void converter() { 
System.out.println("Enter the INR Price"); 
Scanner scanner = new Scanner(System.in); 
int currency = scanner.nextInt();
System.out.println("The Yen price is %.2f" , (double) currency*1.50);
}
}
 class YenToINR implements Currency{ 
@Override
public void converter() { 
System.out.println(“Enter the Yen Price”); 
Scanner scanner = new Scanner(System.in); 
int currency = scanner.nextInt();
System.out.println(“The INR price is %.2f” , (double) currency*0.67);
}
}
 class Main {
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
while (true) {
System.out.println("\n Menu For Currency Conversion"); 
System.out.println("1. Dollar to INR"); 
System.out.println("2. INR to Dollar"); 
System.out.println("3. Euro to INR"); 
System.out.println("4. INR to Euro"); 
System.out.println("5. Yen to INR"); 
System.out.println("6. INR to Yen"); 
System.out.println("7. Exit");
System.out.println("Enter your choice: "); 
int choice = scanner.nextInt(); 
switch (choice) {
case 1:
new dollarToINR().converter(); break;
case 2:
new INRToDollar().converter(); break;
case 3:
new euroToINR().converter();break; 
case 4:
new INRToEuro().converter(); break;
case 5:
new YenToINR().converter(); break;
case 6:
new INRToYen().converter(); break;
case 7:
System.exit(0); 
default:
System.out.println("Please select from above list");
}//switch close
}// while close
}//main method close
}