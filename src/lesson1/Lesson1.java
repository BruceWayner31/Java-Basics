//zad 1
//void main(String[] args) {
//
//    Scanner scan = new Scanner(System.in);
//    double radian=Double.parseDouble(scan.nextLine());
//    double radius=radian*180/Math.PI;
//    System.out.println(radius);
//    System.out.println(radius);
//}//
//zad 2

void main() {
    Scanner scan = new Scanner(System.in);
    double depositsum=Double.parseDouble(scan.nextLine());
    int period=Integer.parseInt(scan.nextLine());
    double percent=Double.parseDouble(scan.nextLine());

    double sum=depositsum+period*((depositsum*(percent/100))/12);

    System.out.println(sum);
}
