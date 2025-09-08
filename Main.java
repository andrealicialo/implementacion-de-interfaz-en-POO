public class Main { 
    public static void main(String[] args) { 
        Figura cuadrado = new Cuadrado(5); 
        Figura circulo = new Circulo(3); 
 
        System.out.println("Área del Cuadrado: " + cuadrado.calcularArea()); 
        System.out.println("Perímetro del Cuadrado: " + cuadrado.calcularPerimetro()); 
 
        System.out.println("Área del Círculo: " + circulo.calcularArea()); 
        System.out.println("Perímetro del Círculo: " + circulo.calcularPerimetro()); 
    } 
}