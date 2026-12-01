package exercicio03;

public class TestAcademy {

    public static void main(String[] args) {

        System.out.println("===== TESTANDO STUDENT =====");

        Student student = new Student(
                "Lucas",
                "Rua A, Cubatao",
                "Analise e Desenvolvimento de Sistemas",
                2026,
                500.00
        );

        // Testando getters herdados de Person
        System.out.println("Nome: " + student.getName());
        System.out.println("Endereço: " + student.getAddress());

        // Testando setter herdado de Person
        student.setAddress("Rua B, Sao Vicente");
        System.out.println("Novo endereço: " + student.getAddress());

        // Testando métodos específicos de Student
        System.out.println("Programa: " + student.getProgram());
        System.out.println("Ano: " + student.getYear());
        System.out.println("Mensalidade: " + student.getFee());

        student.setProgram("Sistemas para Internet");
        student.setYear(2027);
        student.setFee(600.00);

        System.out.println("\nApos alteraaoes:");
        System.out.println("Programa: " + student.getProgram());
        System.out.println("Ano: " + student.getYear());
        System.out.println("Mensalidade: " + student.getFee());

        // Testando toString()
        System.out.println("\ntoString:");
        System.out.println(student);


        System.out.println("\n===== TESTANDO STAFF =====");

        Staff staff = new Staff(
                "Wellington",
                "Rua C, Cubatao",
                "IFSP Campus Cubatao",
                5000.00
        );

        // Testando getters herdados de Person
        System.out.println("Nome: " + staff.getName());
        System.out.println("Endereço: " + staff.getAddress());

        // Testando setter herdado de Person
        staff.setAddress("Rua D, Santos");
        System.out.println("Novo endereço: " + staff.getAddress());

        // Testando métodos específicos de Staff
        System.out.println("Escola: " + staff.getSchool());
        System.out.println("Salário: " + staff.getPay());

        staff.setSchool("IFSP Campus Sao Paulo");
        staff.setPay(6000.00);

        System.out.println("\nApos alteraçoes:");
        System.out.println("Escola: " + staff.getSchool());
        System.out.println("Salário: " + staff.getPay());

        // Testando toString()
        System.out.println("\ntoString:");
        System.out.println(staff);

        System.out.println("S\u00E3o Vicente");
    }

    
}