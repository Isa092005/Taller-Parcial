package com.example.taller.util;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.taller.model.Comentario;
import com.example.taller.model.Producto;
import com.example.taller.model.Usuario;
import com.example.taller.repository.ComentarioRepository;
import com.example.taller.repository.ProductoRepository;
import com.example.taller.repository.UsuarioRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UsuarioRepository userRepo;
    @Autowired private ProductoRepository prodRepo;
    @Autowired private ComentarioRepository comRepo;
    @Autowired private BCryptPasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        if(userRepo.count() == 0) {
            Usuario u1 = new Usuario(); u1.setNombre("Juan Pérez"); u1.setCorreoElectronico("juan.perez@email.com"); u1.setContraseña(encoder.encode("Qwerty123")); u1.setDireccion("Carrera 45 #10-20"); u1.setMetodoDePago("Tarjeta de crédito"); userRepo.save(u1);
            Usuario u2 = new Usuario(); u2.setNombre("Ana Gómez"); u2.setCorreoElectronico("ana.gomez@email.com"); u2.setContraseña(encoder.encode("Pass456")); u2.setDireccion("Calle 21 #35-50"); u2.setMetodoDePago("PayPal"); userRepo.save(u2);
            Usuario u3 = new Usuario(); u3.setNombre("Carlos Ruiz"); u3.setCorreoElectronico("carlos.ruiz@email.com"); u3.setContraseña(encoder.encode("Segura789")); u3.setDireccion("Avenida Principal #100"); u3.setMetodoDePago("Transferencia bancaria"); userRepo.save(u3);
            Usuario u4 = new Usuario(); u4.setNombre("Sofía Martínez"); u4.setCorreoElectronico("sofia.martinez@email.com"); u4.setContraseña(encoder.encode("Clave987")); u4.setDireccion("Calle 8 #20-30"); u4.setMetodoDePago("Efectivo"); userRepo.save(u4);
            Usuario u5 = new Usuario(); u5.setNombre("Diego Fernández"); u5.setCorreoElectronico("diego.fernandez@email.com"); u5.setContraseña(encoder.encode("Contra654")); u5.setDireccion("Carrera 77 #40-60"); u5.setMetodoDePago("Tarjeta débito"); userRepo.save(u5);
        }

        Map<String, Usuario> commenters = new HashMap<>();
        for(Usuario u : userRepo.findAll()) commenters.put(u.getNombre(), u);

        if(prodRepo.count() == 0) {
            Object[][] products = new Object[][]{
                {1,"Laptop","Portátil con pantalla Full HD y SSD de 512GB",89999,10},
                {2,"Smartphone","Teléfono con cámara de 108MP y carga rápida",49950,20},
                {3,"Tablet","Dispositivo con pantalla táctil de 10 pulgadas",29999,15},
                {4,"Auriculares","Audífonos inalámbricos con cancelación de ruido",12999,25},
                {5,"Teclado","Teclado mecánico con iluminación RGB",8999,30},
                {6,"Mouse","Ratón inalámbrico con sensor óptico de alta precisión",5999,50},
                {7,"Monitor","Pantalla LED 4K de 27 pulgadas",49900,12},
                {8,"Impresora","Láser multifuncional con Wi-Fi",17999,18},
                {9,"Cámara","Cámara digital con lente profesional",79999,8},
                {10,"Smartwatch","Reloj inteligente con GPS y monitoreo cardíaco",19999,22},
                {11,"Silla Gamer","Silla ergonómica ajustable con soporte lumbar",29999,14},
                {12,"Microondas","Horno microondas con múltiples funciones",12999,40},
                {13,"Refrigerador","Frigorífico doble puerta con sistema No Frost",119999,5},
                {14,"Lavadora","Lavadora automática con capacidad de 10kg",59999,7},
                {15,"Cafetera","Cafetera express con vaporizador de leche",14999,35},
                {16,"Drone","Drone con cámara 4K y estabilizador",69999,9},
                {17,"Bocina Bluetooth","Altavoz portátil con sonido envolvente",8999,33},
                {18,"Videocámara","Videocámara profesional con grabación en 4K",99999,6},
                {19,"TV LED","Televisor inteligente de 55 pulgadas con HDR",74999,11},
                {20,"Batería Externa","Batería de 20000mAh con carga rápida",3999,45},
                {21,"Disco Duro","Disco duro externo de 2TB",12999,28},
                {22,"Memoria USB","Pendrive de 128GB",2999,60},
                {23,"Router","Router Wi-Fi 6 de alta velocidad",19999,16},
                {24,"Joystick","Control inalámbrico para videojuegos",7999,20},
                {25,"Fuente de Poder","Fuente de alimentación para PC de 750W",8999,17},
                {26,"SSD","Unidad de almacenamiento SSD de 1TB",14999,32},
                {27,"Altavoces","Par de bocinas estéreo con subwoofer",13999,23},
                {28,"Webcam","Cámara web Full HD con micrófono integrado",6999,37},
                {29,"Procesador","CPU Intel i7 de última generación",34999,9},
                {30,"Motherboard","Placa base compatible con procesadores modernos",19999,13},
                {31,"Memoria RAM","Módulo de RAM DDR4 de 16GB",7999,41},
                {32,"Fuente Solar","Panel solar portátil con batería integrada",24999,4},
                {33,"Control Remoto","Mando universal para TV y dispositivos",2499,50},
                {34,"Termostato","Termostato digital programable",9999,22},
                {35,"Smart Lock","Cerradura electrónica con huella digital",19999,6},
                {36,"Proyector","Proyector LED con resolución Full HD",29999,12},
                {37,"Switch Ethernet","Switch de red de 8 puertos",5999,38},
                {38,"Reloj Digital","Reloj inteligente con pantalla AMOLED",8999,26},
                {39,"Luces LED","Tiras LED RGB con control remoto",3999,55},
                {40,"Estabilizador","Estabilizador de voltaje para dispositivos electrónicos",15999,10},
                {41,"Cargador Inalámbrico","Base de carga inalámbrica rápida",4999,30},
                {42,"HDD Externo","Disco duro portátil de 4TB",17999,15},
                {43,"Micrófono","Micrófono profesional para grabación",14999,7},
                {44,"Altavoz Inteligente","Asistente de voz con altavoz integrado",12999,20},
                {45,"Antena Wi-Fi","Amplificador de señal inalámbrico",7999,33},
                {46,"Climatizador","Aire acondicionado portátil con control remoto",29999,5},
                {47,"Raspberry Pi","Kit de desarrollo con Raspberry Pi 4",12999,19},
                {48,"Capturadora","Placa de captura de video en alta resolución",19999,8},
                {49,"Smart Plug","Enchufe inteligente compatible con asistentes virtuales",3999,42},
                {50,"Timbre Inteligente","Timbre con cámara y conexión a Wi-Fi",14999,10}
            };

            for(Object[] p : products) {
                Producto prod = new Producto();
                prod.setNombre((String)p[1]);
                prod.setDescripcion((String)p[2]);
                prod.setPrecio(((Number)p[3]).doubleValue());
                prod.setStock(((Number)p[4]).intValue());
                prodRepo.save(prod);
            }
        }

        String[] commenterNames = new String[]{
            "Lucía Rodríguez","Andrés Ramírez","María García","Javier Martínez","Carolina López","Daniel Castro",
            "Paola Herrera","Esteban Rojas","Fernanda Sánchez","Camilo Torres","Gabriela Suárez","Raúl Espinosa",
            "Verónica Mendoza","Fabio Jiménez","Ricardo Vargas","Silvia Gómez","Martín Aguilar","Valentina Pérez",
            "José Ramírez","Natalia Correa","Julio Fernández","Amanda Castro","Pedro Duarte","Isabela Medina",
            "Oscar Rodríguez","Cristina Vargas","Mario Hernández","Sofía Ramírez","Andrea Gutiérrez","Pablo Medina",
            "Patricia López","Gonzalo Espinoza","Elena Herrera","Diego Soto","Miguel Rojas","Estefanía Carrillo",
            "Manuel Vargas","Luisa Mejía","Victoria Torres","Federico Montoya"
        };
        for(String nm : commenterNames) {
            if(!commenters.containsKey(nm)) {
                Usuario u = new Usuario();
                u.setNombre(nm);
                String email = nm.toLowerCase().replace('ñ','n').replace('á','a').replace('é','e').replace('í','i').replace('ó','o').replace('ú','u').replace(' ','.') + "@example.com";
                u.setCorreoElectronico(email);
                u.setContraseña(encoder.encode("changeme"));
                u.setDireccion("Ciudad");
                u.setMetodoDePago("Efectivo");
                userRepo.save(u);
                commenters.put(nm, u);
            }
        }

        if(comRepo.count() == 0) {
            Object[][] comments = new Object[][]{
                {1,1,"Juan Pérez","Excelente rendimiento; muy rápida. ¡Me encanta!", "2020-05-01"},
                {2,2,"Ana Gómez","Buena cámara pero la batería dura poco.", "2020-05-03"},
                {3,3,"Carlos Ruiz","No me gustó; pantalla de baja calidad.", "2020-05-05"},
                {4,4,"Sofía Martínez","Sonido aceptable pero el material parece frágil.", "2020-05-06"},
                {5,5,"Diego Fernández","Muy buen teclado mecánico; excelente respuesta.", "2020-05-08"},
                {6,6,"Ana Gómez","El sensor no es tan preciso como esperaba.", "2020-05-10"},
                {7,7,"Carlos Ruiz","Colores vibrantes y buena resolución. Muy satisfecho.", "2020-05-12"},
                {8,8,"Juan Pérez","Tarda mucho en imprimir; no me convence.", "2020-05-13"},
                {9,9,"Sofía Martínez","Increíble calidad de imagen; fotos súper nítidas.", "2020-05-15"},
                {10,10,"Diego Fernández","Buena batería; pero la pantalla no es muy brillante.", "2020-05-18"},
                {11,11,"Lucía Rodríguez","Comodidad espectacular; perfecto para largas sesiones de juego.", "2020-05-20"},
                {12,12,"Andrés Ramírez","Calienta bien pero hace mucho ruido.", "2020-05-22"},
                {13,13,"María García","Espacioso y enfría rápido; muy recomendado.", "2020-05-24"},
                {14,14,"Javier Martínez","Lava bien pero el ciclo es muy largo.", "2020-05-26"},
                {15,15,"Carolina López","Hace café delicioso; fácil de usar.", "2020-05-28"},
                {16,16,"Daniel Castro","Muy divertido pero la batería dura poco.", "2020-05-30"},
                {17,17,"Paola Herrera","Sonido potente y buena conexión Bluetooth.", "2020-06-01"},
                {18,18,"Esteban Rojas","Perfecta para grabaciones profesionales.", "2020-06-03"},
                {19,19,"Fernanda Sánchez","Imagen excelente pero el sonido podría mejorar.", "2020-06-05"},
                {20,20,"Camilo Torres","Carga bien pero es un poco pesada.", "2020-06-07"},
                {21,21,"Gabriela Suárez","Gran capacidad de almacenamiento; funciona rápido.", "2020-06-09"},
                {22,22,"Raúl Espinosa","Buen tamaño pero la velocidad de transferencia es baja.", "2020-06-11"},
                {23,23,"Verónica Mendoza","Señal potente; cubre toda la casa.", "2020-06-13"},
                {24,24,"Fabio Jiménez","Comodo y resistente; ideal para gaming.", "2020-06-15"},
                {25,25,"Ricardo Vargas","Funciona bien pero los cables son muy cortos.", "2020-06-17"},
                {26,26,"Silvia Gómez","Velocidad increíble; mi PC va mucho más rápido ahora.", "2020-06-19"},
                {27,27,"Martín Aguilar","Sonido envolvente; muy buena compra.", "2020-06-21"},
                {28,28,"Valentina Pérez","Imagen clara pero el micrófono es deficiente.", "2020-06-23"},
                {29,29,"José Ramírez","Rendimiento impecable; ideal para gaming y diseño.", "2020-06-25"},
                {30,30,"Natalia Correa","Buenas prestaciones pero la instalación fue complicada.", "2020-06-27"},
                {31,31,"Julio Fernández","Expande muy bien el rendimiento del sistema.", "2020-06-29"},
                {32,32,"Amanda Castro","Energía confiable pero la batería es pequeña.", "2020-07-01"},
                {33,33,"Pedro Duarte","Fácil de usar; reconoce muchos dispositivos.", "2020-07-03"},
                {34,34,"Isabela Medina","Regula bien la temperatura; intuitivo de usar.", "2020-07-05"},
                {35,35,"Oscar Rodríguez","Seguridad y tecnología en un solo dispositivo.", "2020-07-07"},
                {36,36,"Cristina Vargas","Imagen nítida pero requiere una sala oscura.", "2020-07-09"},
                {37,37,"Mario Hernández","Buena velocidad de conexión; estable.", "2020-07-11"},
                {38,38,"Sofía Ramírez","Pantalla atractiva pero la batería dura poco.", "2020-07-13"},
                {39,39,"Andrea Gutiérrez","Buenas opciones de colores; buen diseño.", "2020-07-15"},
                {40,40,"Pablo Medina","Protege bien contra variaciones de voltaje.", "2020-07-17"},
                {41,41,"Patricia López","Carga rápido pero requiere posicionamiento preciso.", "2020-07-19"},
                {42,42,"Gonzalo Espinoza","Mucho espacio; resistente y confiable.", "2020-07-21"},
                {43,43,"Elena Herrera","Calidad de sonido profesional; ideal para podcast.", "2020-07-23"},
                {44,44,"Diego Soto","Responde bien a comandos de voz; útil en casa.", "2020-07-25"},
                {45,45,"Miguel Rojas","Amplifica bien la señal pero el rango es limitado.", "2020-07-27"},
                {46,46,"Estefanía Carrillo","Enfría rápido pero es algo ruidoso.", "2020-07-29"},
                {47,47,"Manuel Vargas","Perfecto para proyectos electrónicos y programación.", "2020-07-31"},
                {48,48,"Luisa Mejía","Ideal para streaming y grabaciones en alta calidad.", "2020-08-02"},
                {49,49,"Victoria Torres","Muy práctico; fácil de conectar y configurar.", "2020-08-04"},
                {50,50,"Federico Montoya","Buena cámara; útil para seguridad.", "2020-08-06"}
            };

            for(Object[] c : comments) {
                int prodId = (int)c[1];
                String commenterName = (String)c[2];
                String text = (String)c[3];
                String date = (String)c[4];
                Producto prod = prodRepo.findAll().get(prodId-1);
                Usuario commenter = commenters.get(commenterName);
                if(commenter == null) {
                    commenter = userRepo.findAll().get(0); // fallback
                }
                Comentario com = new Comentario();
                com.setProducto(prod);
                com.setUsuario(commenter);
                com.setComentario(text);
                com.setFecha(LocalDate.parse(date));
                comRepo.save(com);
            }
        }

    }
}
