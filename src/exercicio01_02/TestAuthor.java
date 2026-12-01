package exercicio01_02;

public class TestAuthor {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO CONSTRUTOR E TOSTRING ===");
        
        Author author = new Author("Jeon Jungkook", "jungkookgamer@gmail.com", 'm');
        
        
        System.out.println("Resultado do toString(): " + author);
        System.out.println();

        System.out.println("=== TESTANDO SETTER ===");
        author.setEmail("jeon.jungkook@ifsp.edu.br");
        System.out.println("Email atualizado com sucesso!");
        System.out.println();

        System.out.println("=== TESTANDO GETTERS ===");
        System.out.println("Nome: " + author.getName());
        System.out.println("Email modificado: " + author.getEmail());
        System.out.println("Gênero: " + author.getGender());
        System.out.println();
        
        System.out.println("Status final do objeto: " + author);
    }
}
