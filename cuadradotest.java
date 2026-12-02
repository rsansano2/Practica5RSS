package es.gva.edu.sanchezgarcia.jg.mavenproject54;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
* Clase que implementa las pruebas para la clase Cuadrado.java
* @author José Gaspar Sánchez García.
*/
public class CuadradoTest {
 private static Cuadrado c0;
 private static Cuadrado c1;
 private static Cuadrado c8;
 private static Cuadrado cn5;
 private static String s="";

 public CuadradoTest() {
 }

 @BeforeAll
 public static void setUpClass() {
 c0=new Cuadrado(0);
 c1=new Cuadrado(1);
 c8=new Cuadrado(8);
 cn5=new Cuadrado(-5);
 s=c8.toString();
 }

 @AfterAll
 public static void tearDownClass() {
 }
