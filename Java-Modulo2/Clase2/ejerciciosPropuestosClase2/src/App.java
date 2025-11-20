public class App {
    public static void main(String[] args) throws Exception {

        /*
        Ejercicio práctico 1:
        Crea una clase PerfilInstagram que represente un perfil básico de red social.
        Debe contener atributos privados como username, seguidores y biografia, además de métodos getters y setters.
        En el main, crea dos perfiles, modifica sus datos y simula un “follow”. */
        PerfilInstagram perfil1 = new PerfilInstagram("Katipza.1", 300, "Hola, soy Katipza, tengo 25 años.");
        PerfilInstagram perfil2 = new PerfilInstagram("Eduar.do2", 750, "Mi nombre es Eduardo, me gustan los gatos");
        
        System.out.println("=======================================\nUsuarios de instagram:\n");
        perfil1.showDescripcion();
        perfil2.showDescripcion();

        perfil1.setNuevoSeguidor();
        System.out.println(perfil1.getUsername()+ " tiene un nuevo seguidor: "+perfil1.getSeguidores()+"\n");
        perfil2.setNuevoSeguidor();
        System.out.println(perfil2.getUsername()+ " tiene un nuevo seguidor: "+perfil2.getSeguidores()+"\n");

        /*
        Ejercicio práctico 2:
        Crea la clase Producto y la clase Carrito.
        Simula agregar productos y calcular el total.
        Debes aplicar abstracción: el usuario solo debe ver métodos simples como agregarProducto o mostrarTotal.
        */
        
        //Intanciamos el carrito de compras para poder acceder a sus métodos
        CarritoMercadoLibre carritoCompras = new CarritoMercadoLibre();

        //creamos productos
        Producto producto1 = new Producto("Cepillo eléctrico", 15000);
        Producto producto2 = new Producto("Llanta de motocicleta", 250000);
        Producto producto3 = new Producto("Tenis AF1", 750000);
        
        //agregamos los productos con el método hecho en CarritoMercadoLibre
        carritoCompras.agregarProducto(producto1);
        carritoCompras.agregarProducto(producto2);
        carritoCompras.agregarProducto(producto3);

        //Mostramos lo q' contiene el carrito junto a su total
        carritoCompras.mostrarProductos();


        /*
        Ejercicio práctico 3:
        Crea la clase Pedido con atributos privados como restaurante, plato, precio y estado.
        Implementa métodos para cambiar el estado del pedido simulando su progreso.
        */
       PedidoRappi pedido = new PedidoRappi("KFC", "Combo Familiar", 75000);

       System.out.println("\n\n ================== Estado del pedido ==================\n\n");
       pedido.mostrarPedido();
       pedido.cambiarEstadoPedido();
       pedido.cambiarEstadoPedido();
       pedido.cambiarEstadoPedido();
       pedido.cambiarEstadoPedido();


       /*
       Ejercicio práctico 4:
       Crea una clase Cancion con atributos como titulo, artista, duracion y reproducciones.
       Agrega un método reproducir() que aumente el contador.
       En el main, crea canciones y determina cuál fue más reproducida.
       */

       Spotify spotify = new Spotify();

       Cancion cancion1 = new Cancion("Feliz cumpleaños ferxxo", "Feid", 2.35, 100 );
       Cancion cancion2 = new Cancion("OHNANA", "Kapo", 2.37, 100 );
       Cancion cancion3 = new Cancion("Según quién", "Maluma, Carin León", 2.3, 100 );
       Cancion cancion4 = new Cancion("Normal", "Feid", 2.51, 100 );


       System.out.println("========================== Canciones ============================\n\n");

       spotify.addCancion(cancion1);
       spotify.addCancion(cancion2);
       spotify.addCancion(cancion3);
       spotify.addCancion(cancion4);

       cancion1.reproducir();
       cancion1.reproducir();
       cancion1.reproducir();

       cancion2.reproducir();

       cancion3.reproducir();
       cancion3.reproducir();
       cancion3.reproducir();
       cancion3.reproducir();
       cancion3.reproducir();
       cancion3.reproducir();

       cancion4.reproducir();

       //Como todas las canciones inician en 100 reproducciones, debería de mostrarse la canción 3 como más reproducida

       cancion1.mostrarCancion();
       cancion2.mostrarCancion();
       cancion3.mostrarCancion();
       cancion4.mostrarCancion();

       spotify.cancionMasReproducida();

       /*
       Ejercicio práctico 5:
       Crea una clase Noticia con atributos titulo, categoria, contenido y vistas.
       El setter de contenido debe impedir cambios cuando supere 100 vistas.
       incluye el método leer() que incremente vistas.
       */

       System.out.println("\n\n==================================== NOTICIAS =====================================");
       
       Noticia noticia1 = new Noticia("Noticia X", "Economía", "Bajó el precio del dolar");
       
       for(int i = 0; i < 6; i++){
            //Lee la noticia 6 veces, y en el constructor declaré que tengan
            // 95 vistas/lecturas, por ende al querer setear otro contenido, no deará
            noticia1.leer();
       }

       noticia1.setContenido("Subió el precio de la gasolina");

       Noticia noticia2 = new Noticia("Noticia W", "Popular", "Pepito se casó con Marulita");

       //esta la voy a dejar con 99 vistas, para poder cambiar su contenido
       for (int i = 0; i < 4; i++){
        noticia2.leer();
       }

       noticia2.setContenido("Marulita se divocia de Pepito");

       noticia1.getDescription();
       noticia2.getDescription();
       

       /*
       Ejercicio práctico 6:
       Crea una clase CuentaUsuario con email, password y intentosFallidos.
       No debe existir un getter de la contraseña.
       Simula intentos de inicio de sesión y bloquea la cuenta tras 3 fallos.
       */

       System.out.println("\n\n================================ LOGIN ================================\n");
       
       CuentaUsuario user1 = new CuentaUsuario("user@email.com", "1234");

       //Ingreso email o contraseña inválida
       user1.validarCredenciales("user@email.com", "1123");

       System.out.println("=====================\nEjemplo de ingreso válido: \n");
       //ingreso email y contraseña válidas
       user1.validarCredenciales("user@email.com", "1234");



       /*
       Ejercicio práctico 7:
       Una clase Item y una clase Personaje.
       Permite equipar un ítem y mostrar el estado del personaje.
       */

       System.out.println("\n\n=============================== Personaje e Item =====================================\n\n");

       Item item = new Item("Hacha de Leviatán");

       Personaje personaje = new Personaje("Kratos", item, 50);
       personaje.showPersonaje();

       //Validaciones del setter
       System.out.println("\n\n===================== Valida que su vida no sea menor a 1 ========================\n");
       personaje.setVida(0);
    

       //Actualizamos su item equipado
       System.out.println("\n=============Cambiamos el item del personaje====================\n\n"+personaje.getNombre()+" se equipó una nueva arma\n\n");
       Item item2 = new Item("Espadas del caos");
       personaje.setItemAsignado(item2);
       personaje.showPersonaje();



       /*
       Ejercicio práctico 8:
       Crea la clase Video con atributos titulo, creador, likes y vistas.
       Implementa darLike() y ver().
       Simula vistas y likes desde el main.
       */

       System.out.println("\n\n==================================== VIDEO =====================================\n\n");
       Video video = new Video("Top 10 Fantasmas captados en cámara", "DocTops");

       for(int i = 0; i < 100; i++){
        video.verVideo();
       }

       for(int j = 0; j < 20; j++){
        video.darLike();
       }

       video.getDescription();

    }
}