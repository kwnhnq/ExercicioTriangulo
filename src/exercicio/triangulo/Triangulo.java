package exercicio.triangulo;


public class Triangulo {

    float lado1, lado2, lado3;

    void criaTriangulo(float l1, float l2, float l3) {
        lado1 = l1; lado2 = l2; lado3 = l3;
    }

    boolean ehTriangulo() {
        boolean cond1 = (lado1 + lado2) > lado3;
        boolean cond2 = (lado1 + lado3) > lado2;
        boolean cond3 = (lado2 + lado3) > lado1;
        return cond1 && cond2 && cond3;
    }

    boolean ehEquilatero() {
        boolean igual12 = (lado1 == lado2);
        boolean igual23 = (lado2 == lado3);
        boolean resultado = igual12 && igual23;
        return resultado;
    }

    boolean ehIsosceles() {
        boolean doisIguais = (lado1 == lado2) || (lado1 == lado3) || (lado2 == lado3);
        return doisIguais && !ehEquilatero();
    }

    boolean ehEscaleno() {
        boolean todoDiferente = (lado1 != lado2) && (lado1 != lado3) && (lado2 != lado3);
        return todoDiferente;
    }

    String tipoTriangulo() {
        if (!ehTriangulo()) {
            return "Não é um triângulo válido";
        } else if (ehEquilatero()) {
            return "Equilátero";
        } else if (ehIsosceles()) {
            return "Isósceles";
        } else {
            return "Escaleno";
        }
    }

    float calculaPerimetro() {
        float resultado = lado1 + lado2 + lado3;
        return resultado;
    }
}
