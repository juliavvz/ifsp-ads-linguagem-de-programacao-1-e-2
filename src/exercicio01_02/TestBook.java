package exercicio01_02;

public class TestBook {
    public static void main(String[] args) {

        System.out.println("=== TESTANDO CLASSE AUTHOR ===");
        Author author1 = new Author("Jeon Jungkook", "jungkookgamer@gmail.com", 'm');
        System.out.println("ToString: " + author1);
        author1.setEmail("jungkook.novo@ifsp.edu.br");
        System.out.println("Getter Name: " + author1.getName());
        System.out.println("Getter Email modificado: " + author1.getEmail());
        System.out.println("Getter Gender: " + author1.getGender());
        System.out.println();


        System.out.println("=== TESTANDO CLASSE BOOK ===");
        Author[] authors = new Author[2];
        authors[0] = new Author("Autor 01", "autor01@somewhere.com.br", 'm');
        authors[1] = new Author("Autor 02", "autor02@nowhere.com.br", 'f');

        Book testBook = new Book("Java for Dummy", authors, 19.99, 99);
        System.out.println("ToString do Livro:\n" + testBook);
        
        System.out.println("\nNomes dos autores combinados: " + testBook.getAuthorNames());
        
        testBook.setPrice(29.99);
        testBook.setQty(50);
        System.out.println("Preço atualizado: " + testBook.getPrice());
        System.out.println("Quantidade atualizada: " + testBook.getQty());
    }
}
