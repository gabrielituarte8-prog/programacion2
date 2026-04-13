public class punto4 {
}
void main (){
    Scanner teclado = new Scanner(System.in);
    System.out.print("ingresar el dia: ");
    int dia =
    teclado.nextInt();
    System.out.print("ingresar mes del año: ");
    int mes =
    teclado.nextInt();
    System.out.print("ingresar el año: ");
    int año =
    teclado.nextInt();

    if (mes >= 1 && mes <= 3) {
        System.out.print("la fecha es del primer trimestre: ");
    } else if (mes >=4 && mes <=6) {
        System.out.print("la fecha es del segundo trimestre: ");
    } else if (mes >=7 && mes <=9) {
    System.out.print("la fecha es del tercer trimestre: ");
    } else if (mes >= 10 && mes <=12) {
    System.out.print("la fecha es del cuarto trimestre: ");
    }

    System.out.println(+ dia + "/" + mes + "/" + año );
    teclado.close();
}
