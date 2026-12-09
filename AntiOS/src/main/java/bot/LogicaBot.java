package bot;

// ============================================================
//  LogicaBot.java  ->  ESTE ES EL ARCHIVO DEL ALUMNO
//  Aquí va la lógica de tu bot. Por ahora hace lo más simple:
//  recibe un mensaje y responde con ese mismo mensaje.
//  En clase vamos a crecerlo desde aquí.
// ============================================================


public class LogicaBot {

    String[] nombres = new String[30];
    double[] precios = new double[30];
    int[] existencias = new int[30];
    int contador = 0;

    int activo = 0;
    int pasito = 0;

    String nombreTemp = "";
    double precioTemp = 0;
    int DespuesDeVender = -1;

    public String responder(String mensaje) {
        mensaje = mensaje.trim();

        if (activo == 0) {
            if (mensaje.equalsIgnoreCase("hola") || mensaje.equalsIgnoreCase("menu")) {
                activo = 1;
                pasito = 0;
                return "que onda, yo soy AntiOS Bot y sera un placer el poder ayudarte en lo que necesites.\n\n" + menuInicial();
            }
            return "";
        }

        if (mensaje.equalsIgnoreCase("cancelar")) {
            pasito = 0;
            return "operacion cancelada.\n\n" + recordarMenu();
        }

        if (pasito == 0 && (mensaje.equalsIgnoreCase("hola") || mensaje.equalsIgnoreCase("menu"))) {
            return "que onda, yo soy AntiOS Bot y sera un placer el poder ayudarte en lo que necesites.\n\n" + menuInicial();
        }

        if (pasito == 0) {
            if (mensaje.equals("1")) {
                if (contador >= 30) {
                    return "El inventario ya esta lleno (30 productos maximo).\n\n" + recordarMenu();
                }
                pasito = 1;
                return "Has elegido la opcion de agregar un producto\n\nPor favor escribe el nombre del producto:";
            } else if (mensaje.equals("2")) {
                return mostrar() + "\n\n" + recordarMenu();
            } else if (mensaje.equals("3")) {
                pasito = 4;
                return "Has elegido la opcion de buscar producto\n\nPor favor escribe el nombre del producto:";
            } else if (mensaje.equals("4")) {
                pasito = 5;
                return "Has elegido la opcion de vender\n\nPor favor escribe el nombre del producto:";
            } else if (mensaje.equals("5")) {
                return reporte() + "\n\n" + recordarMenu();
            } else if (mensaje.equals("6")) {
                activo = 0;
                pasito = 0;
                return "ya has terminado. Ha sido un placer ayudarte. Escribe 'hola' cuando quieras volver.";
            } else {
                return "opcion no valida.\n\n" + recordarMenu();
            }
        }

        if (pasito == 1) {
            nombreTemp = mensaje;
            pasito = 2;
            return "por favor ingrese el precio del producto:";
        }

        if (pasito == 2) {
            try {
                double p = Double.parseDouble(mensaje);
                if (p <= 0) {
                    return "El precio debe ser mayor que 0.\n\nPor favor ingrese el precio del producto:";
                }
                precioTemp = p;
                pasito = 3;
                return "Por favor ingrese la cantidad del producto:";
            } catch (Exception e) {
                return "Dato no valido.\n\nPor favor ingrese la cantidad de productos se encuentran disponibles:";
            }
        }

        if (pasito == 3) {
            try {
                int ex = Integer.parseInt(mensaje);
                if (ex < 0) {
                    return "La cantidad no puede ser negativa.\n\nPor favor ingrese la cantidad de productos se encuentran disponibles:";
                }
                agregar(nombreTemp, precioTemp, ex);
                pasito = 0;
                return "Producto registrado correctamente.\n\n" + recordarMenu();
            } catch (Exception e) {
                return "Dato no valido.\n\nPor favor ingrese la cantidad de productos se encuentran disponibles:";
            }
        }

        if (pasito == 4) {
            pasito = 0;
            return buscar(mensaje) + "\n\n" + recordarMenu();
        }

        if (pasito == 5) {
            DespuesDeVender = -1;
            for (int i = 0; i < contador; i++) {
                if (nombres[i].equalsIgnoreCase(mensaje)) {
                    DespuesDeVender = i;
                    break;
                }
            }
            if (DespuesDeVender == -1) {
                pasito = 0;
                return "Ese producto no esta registrado.\n\n" + recordarMenu();
            }
            pasito = 6;
            return "Por favor ingrese cuantas piezas se venden:";
        }

        if (pasito == 6) {
            try {
                int cant = Integer.parseInt(mensaje);
                if (cant <= 0) {
                    return "La cantidad debe ser mayor que 0.\n\nPor favor ingrese cuantas piezas se venden:";
                }
                String res = vender(DespuesDeVender, cant);
                pasito = 0;
                return res + "\n\n" + recordarMenu();
            } catch (Exception e) {
                return "Dato no valido.\n\nPor favor ingrese cuantas piezas se venden:";
            }
        }

        return recordarMenu();
    }

    public String menuInicial() {
        return "Nuestro menu es:\n\n"
             + "1. Agregar producto\n"
             + "2. Mostrar productos\n"
             + "3. Buscar producto\n"
             + "4. Vender\n"
             + "5. Reporte\n"
             + "6. Salir";
    }

    public String recordarMenu() {
        return "Recuerda que nuestro menu es:\n\n"
             + "1. Agregar producto\n"
             + "2. Mostrar productos\n"
             + "3. Buscar producto\n"
             + "4. Vender\n"
             + "5. Reporte\n"
             + "6. Salir";
    }

    public void agregar(String nomb, double prec, int exi) {
        nombres[contador] = nomb;
        precios[contador] = prec;
        existencias[contador] = exi;
        contador++;
    }

    public String mostrar() {
        if (contador == 0) {
            return "No hay productos registrados.";
        }
        String lista = "Productos registrados:\n\n";
        for (int i = 0; i < contador; i++) {
            lista = lista + (i + 1) + ". Producto: " + nombres[i] + " | Precio: $" + precios[i] + " | Existencia: " + existencias[i] + "\n";
        }
        return lista.trim();
    }

    public String buscar(String nomb) {
        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nomb)) {
                return "Producto encontrado:\nPrecio: $" + precios[i] + "\nExistencia: " + existencias[i];
            }
        }
        return "Ese producto no esta registrado.";
    }

    public String vender(int pos, int cant) {
        if (cant > existencias[pos]) {
            return "No alcanza la cantidaad. Solo quedan " + existencias[pos] + " piezas.";
        }
        existencias[pos] = existencias[pos] - cant;
        return "Venta realizada con exito. productos restante: " + existencias[pos] + " piezas.";
    }

 public String reporte() {
        if (contador == 0) {
            return "No hay productos registrados.";
        }

        double total = 0;
        int DespuesMayor = 0;
        int i = 0;

        while (i < contador) {
            total += precios[i] * existencias[i];

            if (precios[i] > precios[DespuesMayor]) {
                DespuesMayor = i;
            }
            i++;
        }

        return "Valor total del inventario: $" + total + 
               "\nProducto mas caro: " + nombres[DespuesMayor] + " ($" + precios[DespuesMayor] + ")";
    }
}