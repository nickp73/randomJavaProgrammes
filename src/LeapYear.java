void main() {
    Scanner scanner = new Scanner(System.in);

    int year = scanner.nextInt();
    boolean isLeapYear = (year % 4 == 0);
    isLeapYear = isLeapYear && (year % 100 != 0);
    isLeapYear = isLeapYear || (year % 400 == 0);

    IO.println(isLeapYear);

    scanner.close();
}
