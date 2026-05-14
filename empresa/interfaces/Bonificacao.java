package empresa.interfaces;

// Define o contrato para classes que possuem cálculo de bônus.
// Quem implementa esta interface é obrigado a fornecer o método calcularBonus().
public interface Bonificacao {
    double calcularBonus();
}
