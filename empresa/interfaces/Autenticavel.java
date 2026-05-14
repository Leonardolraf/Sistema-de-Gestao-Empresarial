package empresa.interfaces;

// Define o contrato para classes que possuem autenticação por senha.
// O método login recebe a senha digitada e retorna se ela é válida.
public interface Autenticavel {
    boolean login(String senha);
}
