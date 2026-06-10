//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    /*Sistema de números pares

Haz un programa que:

Pregunte al usuario si quiere iniciar.
Mientras el usuario escriba 1, el programa sigue funcionando.
Dentro del programa:
pedir un número
mostrar todos los números desde 1 hasta ese número
mostrar SOLO los pares
Al final preguntar:
“¿Desea continuar? 1 = sí, 0 = no”*/

    Scanner sc = new Scanner(System.in);

    int opcion = 1;
    int num = 0;
    System.out.println("quiere iniciar el programa");
    opcion = sc.nextInt();

    while(opcion == 1){
        System.out.println("Ingrese un numero: ");
        num= sc.nextInt();

        for(int i = 1; i <= num; i++){

            if(i % 2==0){
                System.out.println(i);
            }

        }
        System.out.println("Desaa continuar?");
        System.out.println("¿Desea continuar?");
        System.out.println("1 = si");
        System.out.println("0 = no");

        opcion = sc.nextInt();

    }
    System.out.println("Finalizado...");




}
