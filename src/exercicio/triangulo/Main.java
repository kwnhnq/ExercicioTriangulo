package exercicio.triangulo;


public class Main {
    public static void main(String[] args) {

        Triangulo t1 = new Triangulo();
        Triangulo t2 = new Triangulo();
        Triangulo t3 = new Triangulo();
        Triangulo t4 = new Triangulo();

        t1.criaTriangulo(5, 5, 5);
        System.out.println("=== Triângulo 1 (5, 5, 5) ===");
        System.out.println("É triângulo válido? " + t1.ehTriangulo());
        System.out.println("Tipo: " + t1.tipoTriangulo());
        System.out.println("Perímetro: " + t1.calculaPerimetro());

        System.out.println();

        t2.criaTriangulo(4, 4, 6);
        System.out.println("É triângulo válido? " + t2.ehTriangulo());
        System.out.println("Tipo: " + t2.tipoTriangulo());
        System.out.println("Perímetro: " + t2.calculaPerimetro());

        System.out.println();

        t3.criaTriangulo(3, 4, 5);
        System.out.println("É triângulo válido? " + t3.ehTriangulo());
        System.out.println("Tipo: " + t3.tipoTriangulo());
        System.out.println("Perímetro: " + t3.calculaPerimetro());

        System.out.println();

        t4.criaTriangulo(1, 2, 10);
        System.out.println("É triângulo válido? " + t4.ehTriangulo());
        System.out.println("Tipo: " + t4.tipoTriangulo());
    }
}
