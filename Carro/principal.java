package Carro;

public class principal {
    public static void main(String[] args) {
        carro coche = new carro("Nissan", 2025, "Altima");

        System.out.println("Marca: " + coche.getMarca());
         System.out.println("Año: " + coche.getAño());
        System.out.println("Modelo: " + coche.getModelo());
    }
}
