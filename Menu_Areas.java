import java.util.Scanner;
public class Menu_Areas {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
   final double PI=3.1416;
   int respuesta;
   double lado, a_cuadrado, base, altura, a_triangulo, radio, a_circulo;
   char salir = 's';
   do {
    System.out.println("-----Menu de Áreas-----");
    System.out.println("Ingrese 1 para Cuadrado");
    System.out.println("Ingrese 2 para Triangulo");
    System.out.println("Ingrese 3 para Circulo");
    respuesta=sc.nextInt();
    switch (respuesta){
        case 1:
            System.out.println("-----Area del cuadrado-----");
            System.out.println("Ingrese el valor de un lado");
            lado=sc.nextDouble();
            a_cuadrado=lado*lado;
            System.out.println("El area del cuadrado es: "+a_cuadrado);
            System.out.println("---------------------------");
break;
        case 2:
            System.out.println("-----Area del triangulo-----");
            System.out.println("Ingrese el valor de la base");
            base=sc.nextDouble();
            System.out.println("Ingrese el valor de la altura");
            altura=sc.nextDouble();
            a_triangulo=(base*altura)/2;
            System.out.println("El area del triangulo es: "+a_triangulo);
            System.out.println("---------------------------");
break;
            case 3:
            System.out.println("-----Area del circulo-----");
            System.out.println("Ingrese el valor del radio");
            radio=sc.nextDouble();
            a_circulo=PI*(radio*radio);
            System.out.println("El area del circulo es: "+a_circulo);
            System.out.println("---------------------------"); 
break;
default:
              System.out.println("Opcion no valida"); 
  

    }

   } while (salir!='s');
}
    
}