package org.iesdm.project_spring_boot;

import org.iesdm.project_spring_boot.controller.HelloControler;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ProjectSpringBootApplicationTests {

    @Test
    void contextLoads() {
    }



    //Comprobamos que devuelve el texto esperado la clase controller:

    @Test
    void comprobacionHelloController(){

        //instancio el controlador:
        HelloControler controller = new HelloControler();

        //Llamo al endpoint:
        String respuesta = controller.hello();

        //Realizamos la comprobacion :
        assertEquals("Hola desde mi primer PipeLine con Spring Boot!!" , respuesta);

    }

}
