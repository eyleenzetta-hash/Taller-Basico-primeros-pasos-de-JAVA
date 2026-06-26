package Principal;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author Equipo
 */
public class Ejercicios {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("=== Ejercicios IfElse ===");
        
        //Ejercicio 1: IfElse
        System.out.println("Ejercicio 1");
        System.out.println("Digite el piso al que desea ir:");
        int piso = teclado.nextInt();
        
        Ifelse.ejercicio1 Objejer1 = new Ifelse.ejercicio1(piso);
        Objejer1.verificar_piso();
        
        //Ejercicio 2: IfElse
        System.out.println("Ejercicio 2");
        System.out.println("Digite el peso:");
        int peso = teclado.nextInt();
        System.out.println("Digite el piso al que desea ir:");
        int pisoeje2 = teclado.nextInt();
        
        Ifelse.ejercicio2 Objejer2 = new Ifelse.ejercicio2(peso, pisoeje2);
        Objejer2.ascensor();
        
        //Ejercicio 3: IfElse
        System.out.println("Ejercicio 3");
        System.out.println("Digite la temperatura actual:");
        int temp = teclado.nextInt();
        
        Ifelse.ejercicio3 Objejer3 = new Ifelse.ejercicio3(temp);
        Objejer3.sensor();
        
        //Ejercicio 4: IfElse
        System.out.println("Ejercicio 4");
        System.out.println("Digite la temperatura actual (Ejercicio 4):");
        int tempejer4 = teclado.nextInt();
        
        Ifelse.ejercicio4 Objejer4 = new Ifelse.ejercicio4(tempejer4);
        Objejer4.simular_sensor();
        
        //Ejercicio 5: IfElse
        System.out.println("Ejercicio 5");
        System.out.println("Digite el piso al que desea ir:");
        int pisoeje5 = teclado.nextInt();
        System.out.println("Digite la temperatura actual (Ejercicio 5):");
        int tempejer5 = teclado.nextInt();
        
        Ifelse.ejercicio5 Objejer5 = new Ifelse.ejercicio5(pisoeje5, tempejer5);
        Objejer5.simulador_ascensor();
        
        
        System.out.println("\n=== Ejercicios Switch ===");
        
        //Ejercicio 1: Switch
        System.out.println("Ejercicio 1");
        System.out.println("Digite el tipo de producto (A, V, E):");
        String tipo = teclado.next();
        System.out.println("Digite la cantidad de unidades:");
        int cantidad = teclado.nextInt();
        
        Switch.ejercicio1 Objswic1 = new Switch.ejercicio1(tipo, cantidad);
        Objswic1.calcular_total();
        
        //Ejercicio 2: Switch
        System.out.println("Ejercicio 2");
        System.out.println("Digite su peso en kg:");
        double pesoswitc = teclado.nextDouble();
        System.out.println("Digite su altura en metros:");
        double altura = teclado.nextDouble();
        
        Switch.ejercicio2 Objswic2 = new Switch.ejercicio2(pesoswitc, altura);
        Objswic2.calcular_imc();
        
        //Ejercicio 3: Switch
        System.out.println("Ejercicio 3");
        System.out.println("Digite su edad:");
        int edad = teclado.nextInt();
        
        Switch.ejercicio3 Objswic3 = new Switch.ejercicio3(edad);
        Objswic3.recomendar_pelicula();
        
        //Ejercicio 4: Switch
        System.out.println("Ejercicio 4");
        System.out.println("Digite el resultado del partido (ganado, perdido, empatado):");
        String resultado = teclado.next();
        
        Switch.ejercicio4 Objswic4 = new Switch.ejercicio4(resultado);
        Objswic4.calcular_puntos();
        
        //Ejercicio 5: Switch
        System.out.println("Ejercicio 5"); 
        System.out.println("Digite el numero de plato (1, 2 o 3):");
        int plato = teclado.nextInt();
        System.out.println("Digite el metodo de pago (efectivo, tarjeta, cheque):");
        String pago = teclado.next();
        
        Switch.ejercicio5 Objswic5 = new Switch.ejercicio5(plato, pago);
        Objswic5.calcular_pedido();
       
       
        System.out.println("\n=== Ejercicios While ===");
       
        // Ejercicio 1: While
        System.out.println("Ejercicio 1");
        System.out.print("Ingrese su saldo: ");
        double saldo = teclado.nextDouble();
        while (true) {
            System.out.print("Monto a retirar: ");
            double monto = teclado.nextDouble();
            While.ejercicio1 w1 = new While.ejercicio1(saldo, monto);
            String resW1 = w1.retirar();
            System.out.println(resW1);
            if (!resW1.startsWith("Error")) {
                saldo = w1.getSaldo();
                break;
            }
        }

        // Ejercicio 2: While
        System.out.println("Ejercicio 2");
        double totalCompra = 0;
        String resumenCompra = "";
        String continuar2 = "si";
        while (continuar2.equals("si")) {
            teclado.nextLine(); 
            System.out.print("Nombre del producto: ");
            String prod = teclado.nextLine();
            System.out.print("Precio: ");
            double precio = teclado.nextDouble();
            System.out.print("Cantidad: ");
            int cantidadProd = teclado.nextInt();
            While.ejercicio2 w2 = new While.ejercicio2(prod, precio, cantidadProd);
            resumenCompra += w2.mostrarProducto() + "\n";
            totalCompra += w2.calcularTotal();
            System.out.print("Agregar otro producto? (si/no): ");
            continuar2 = teclado.next();
        }
        System.out.println(" Compra \n" + resumenCompra + "Total: $" + totalCompra);

        // // Ejercicio 3: While
        System.out.println("Ejercicio 3");
        System.out.print("Papel disponible: ");
        int papel = teclado.nextInt();
        while (papel > 0) {
            System.out.print("Cuantas paginas desea imprimir? ");
            int paginas = teclado.nextInt();
            While.ejercicio3 w3 = new While.ejercicio3(papel, paginas);
            System.out.println(w3.imprimir());
            papel = w3.getPapelDisponible();
            if (papel == 0) break;
        }

        // // Ejercicio 4: While
        System.out.println("Ejercicio 4");
        String continuar4 = "si";
        while (continuar4.equals("si")) {
            System.out.print("Distancia del viaje (km): ");
            double distancia = teclado.nextDouble();
            System.out.print("Velocidad promedio (km/h): ");
            double velocidad = teclado.nextDouble();
            While.ejercicio4 w4 = new While.ejercicio4(distancia, velocidad);
            System.out.println(w4.calcularTiempo());
            System.out.print("Hacer otro viaje? (si/no): ");
            continuar4 = teclado.next();
        }

        // // Ejercicio 5: While
        System.out.println("Ejercicio 5");
        System.out.print("Ingrese un número: ");
        int num5 = teclado.nextInt();
        While.ejercicio5 w5 = new While.ejercicio5(num5);
        System.out.println(w5.cuentaRegresiva());

        // // Ejercicio 6: While
        System.out.println("Ejercicio 6");
        Random rand = new Random();
        int secreto = rand.nextInt(100) + 1;
        While.ejercicio6 w6 = new While.ejercicio6(secreto);
        String resW6 = "";
        while (!resW6.startsWith("Correcto")) {
            System.out.print("Adivina el número (1-100): ");
            int intento = teclado.nextInt();
            resW6 = w6.verificarIntento(intento);
            System.out.println(resW6);
        }

        System.out.println("\n=== EJERCICIOS DO WHILE ===");

        // Ejercicio 1: Do-while
        System.out.println("Ejercicio 1");
        String listaLibros = "";
        String continuar1dw;
        do {
            teclado.nextLine(); 
            System.out.print("Titulo del libro: ");
            String titulo = teclado.nextLine();
            System.out.print("Autor: ");
            String autor = teclado.nextLine();
            System.out.print("Numero de paginas: ");
            int paginas = teclado.nextInt();
            DoWhiles.ejercicio1 dw1 = new DoWhiles.ejercicio1(titulo, autor, paginas);
            listaLibros += dw1.mostrarLibro() + "\n";
            System.out.print("Agregar otro libro? (si/no): ");
            continuar1dw = teclado.next();
        } while (continuar1dw.equals("si"));
        System.out.println(" Libros \n" + listaLibros);

        // Ejercicio 2: Do-while
        System.out.println("Ejercicio 2");
        double totalMenu = 0;
        String continuar2dw;
        do {
            System.out.println("1. Hamburguesa $8000");
            System.out.println("2. Pizza $12000");
            System.out.println("3. Perro $5000");
            System.out.print("Elija una opcion: ");
            String opcion = teclado.next();
            DoWhiles.ejercicio2 dw2 = new DoWhiles.ejercicio2(opcion);
            System.out.println(dw2.mostrarPedido());
            totalMenu += dw2.getPrecio();
            System.out.print("Agregar otro pedido? (si/no): ");
            continuar2dw = teclado.next();
        } while (continuar2dw.equals("si"));
        System.out.println("Total: $" + totalMenu + "\nGracias ");

        // Ejercicio 3: Do-while
        System.out.println("Ejercicio 3");
        DoWhiles.ejercicio3 dw3;
        do {
            System.out.print("Ingrese la temperatura: ");
            double tempDW = teclado.nextDouble();
            dw3 = new DoWhiles.ejercicio3(tempDW);
            System.out.println(dw3.verificar());
        } while (dw3.getTemperatura() < 18 || dw3.getTemperatura() > 25);

        // Ejercicio 4: Do-while
        System.out.println("Ejercicio 4");
        double sumaNotas = 0;
        int cantNotas = 0;
        String continuar4dw;
        do {
            System.out.print("Ingrese nota: ");
            double nota = teclado.nextDouble();
            DoWhiles.ejercicio4 dw4 = new DoWhiles.ejercicio4(nota);
            System.out.println(dw4.verificarNota());
            sumaNotas += nota;
            cantNotas++;
            System.out.print("¿Ingresar otra nota? (si/no): ");
            continuar4dw = teclado.next();
        } while (continuar4dw.equals("si"));
        System.out.println("Promedio: " + (sumaNotas / cantNotas));

        // Ejercicio 5: Do-while
        System.out.println("Ejercicio 5");
        String listaTareas = "";
        String continuar5dw;
        do {
            teclado.nextLine(); 
            System.out.print("Descripcion de la tarea: ");
            String desc = teclado.nextLine();
            System.out.print("Fecha de vencimiento: ");
            String fecha = teclado.nextLine();
            DoWhiles.ejercicio5 dw5 = new DoWhiles.ejercicio5(desc, fecha);
            listaTareas += dw5.mostrarTarea() + "\n";
            System.out.print("Agregar otra tarea? (si/no): ");
            continuar5dw = teclado.next();
        } while (continuar5dw.equals("si"));
        System.out.println(" Tareas \n" + listaTareas);

        // Ejercicio 6: Do-while
        System.out.println("Ejercicio 6");
        double totalVentas = 0;
        String resumenVentas = "";
        String continuar6dw;
        do {
            teclado.nextLine(); 
            System.out.print("Nombre del producto: ");
            String prodDW = teclado.nextLine();
            System.out.print("Precio: ");
            double precio2 = teclado.nextDouble();
            DoWhiles.ejercicio6 dw6 = new DoWhiles.ejercicio6(prodDW, precio2);
            resumenVentas += dw6.mostrarVenta() + "\n";
            totalVentas += precio2;
            System.out.print("Registrar otra venta? (si/no): ");
            continuar6dw = teclado.next();
        } while (continuar6dw.equals("si"));
        System.out.println(" Ventas \n" + resumenVentas + "Total: $" + totalVentas);

        System.out.println("\n=== EJERCICIOS FOR ===");

        // Ejercicio 1: For
        System.out.println("Ejercicio 1");
        System.out.print("Cuantos vehiculos ingresaran? ");
        int n1 = teclado.nextInt(); 
        teclado.nextLine(); 
        String[] placas = new String[n1];
        String[] horas = new String[n1];
        for (int i = 0; i < n1; i++) {
            System.out.print("Placa vehiculo " + (i+1) + ": ");
            placas[i] = teclado.nextLine();
            System.out.print("Hora de ingreso: ");
            horas[i] = teclado.nextLine();
        }
        fors.ejercicio1 f1 = new fors.ejercicio1(n1, placas, horas);
        System.out.println(f1.mostrarResumen());

        // Ejercicio 2: For
        System.out.println("Ejercicio 2");
        System.out.print("Cuantos productos va a comprar? ");
        int n2 = teclado.nextInt(); 
        teclado.nextLine(); 
        String[] productos2 = new String[n2];
        double[] precios2 = new double[n2];
        for (int i = 0; i < n2; i++) {
            System.out.print("Nombre producto: ");
            productos2[i] = teclado.nextLine();
            System.out.print("Precio: ");
            precios2[i] = teclado.nextDouble(); 
            teclado.nextLine(); 
        }
        fors.ejercicio2 f2 = new fors.ejercicio2(n2, productos2, precios2);
        System.out.println(f2.mostrarCompra());

        // Ejercicio 3: For
        System.out.println("Ejercicio 3");
        System.out.print("Cuantos contactos desea agregar? ");
        int n3 = teclado.nextInt(); 
        teclado.nextLine(); 
        String[] nombres = new String[n3];
        String[] telefonos = new String[n3];
        for (int i = 0; i < n3; i++) {
            System.out.print("Nombre: ");
            nombres[i] = teclado.nextLine();
            System.out.print("Teléfono: ");
            telefonos[i] = teclado.nextLine();
        }
        fors.ejercicio3 f3 = new fors.ejercicio3(n3, nombres, telefonos);
        System.out.println(f3.mostrarContactos());

        // Ejercicio 4: For
        System.out.println("Ejercicio 4");
        System.out.print("Cuantos numeros desea sumar? ");
        int n4 = teclado.nextInt();
        int[] numeros = new int[n4];
        for (int i = 0; i < n4; i++) {
            System.out.print("Numero " + (i+1) + ": ");
            numeros[i] = teclado.nextInt();
        }
        fors.ejercicio4 f4 = new fors.ejercicio4(n4, numeros);
        System.out.println(f4.sumarNumeros());

        // Ejercicio 5: For
        System.out.println("Ejercicio 5");
        System.out.print("Cuantos productos vendio? ");
        int n5 = teclado.nextInt(); 
        teclado.nextLine(); 
        String[] productos5 = new String[n5];
        double[] precios5 = new double[n5];
        int[] cantidades = new int[n5];
        for (int i = 0; i < n5; i++) {
            System.out.print("Nombre producto: ");
            productos5[i] = teclado.nextLine();
            System.out.print("Precio: ");
            precios5[i] = teclado.nextDouble();
            System.out.print("Cantidad vendida: ");
            cantidades[i] = teclado.nextInt(); 
            teclado.nextLine(); 
        }
        fors.ejercicio5 f5 = new fors.ejercicio5(n5, productos5, precios5, cantidades);
        System.out.println(f5.mostrarVentas());
                               
    }
}