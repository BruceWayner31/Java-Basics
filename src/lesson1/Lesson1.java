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

//void main() {
//    Scanner scan = new Scanner(System.in);
//    double depositsum=Double.parseDouble(scan.nextLine());
//    int period=Integer.parseInt(scan.nextLine());
//    double percent=Double.parseDouble(scan.nextLine());
//
//    double sum=depositsum+period*((depositsum*(percent/100))/12);
//
//    System.out.println(sum);
//}

//zad 3

//void main() {
//    Scanner scan = new Scanner(System.in);
//    int pages=Integer.parseInt(scan.nextLine());
//    int pageperhour=Integer.parseInt(scan.nextLine());
//    int days=Integer.parseInt(scan.nextLine());
//
//    int time=pages/pageperhour;
//    int needed=time/days;
//    System.out.println(needed);
//}

//zad 4

//void main(String[] args) {
//    Scanner scan = new Scanner(System.in);
//    double pencil=Double.parseDouble(scan.nextLine());
//    double markers=Double.parseDouble(scan.nextLine());
//    double cleaner=Double.parseDouble(scan.nextLine());
//    double percent=Double.parseDouble(scan.nextLine());
//
//     pencil*=5.80;
//     markers*=7.20;
//     cleaner*=1.20;
//     percent/=100;
//     double sum=pencil+markers+cleaner;
//     sum=sum-(sum*percent);
//    System.out.println(sum);
//
//}

//zad 5
//
//void main() {
//    Scanner scan = new Scanner(System.in);
//    double nailon=Double.parseDouble(scan.nextLine());
//    double paint=Double.parseDouble(scan.nextLine());
//    double optioner=Double.parseDouble(scan.nextLine());
//    int hours=Integer.parseInt(scan.nextLine());
//    nailon=(nailon+2)*1.50;
//    paint=(paint+(paint*0.1))*14.50;
//    optioner*=5;
//    double sum=nailon+paint+optioner+0.4;
//    double work=sum*0.3;
//    work*=hours;
//    double total=sum+work;
//    System.out.println(total);
//
//}
//zad 6
//void main(String[] args) {
//    Scanner scan = new Scanner(System.in);
//    double chikenmeal=Double.parseDouble(scan.nextLine());
//    double fish=Double.parseDouble(scan.nextLine());
//    double vegan=Double.parseDouble(scan.nextLine());
//    chikenmeal*=10.35;
//    fish*=12.4;
//    vegan*=8.15;
//    double sum=chikenmeal+fish+vegan;
//    double desert=sum*0.2;
//
//    double total=sum+desert+2.50;
//    System.out.println(total);
//
//}
//zad 7
//void main() {
//    Scanner scan = new Scanner(System.in);
//    double tax=Double.parseDouble(scan.nextLine());
//    double shoe=tax-(tax*0.4);
//    double ekip=shoe-(shoe*0.2);
//    double ball=ekip*0.25;
//    double accesoarias=ball*0.20;
//    double total=tax+shoe+ekip+ball+accesoarias;
//    System.out.println(total);
//}
//zad 8

//void main() {
//    Scanner scan = new Scanner(System.in);
//
//    double duljina=Double.parseDouble(scan.nextLine());
//    double shirochina=Double.parseDouble(scan.nextLine());
//    double visochina=Double.parseDouble(scan.nextLine());
//    double procent=Double.parseDouble(scan.nextLine());
//    procent=procent/100;
//    double obem=(duljina*shirochina*visochina)/1000;
//    double nujno=obem*(1-procent);
//    System.out.println(nujno);
//}
