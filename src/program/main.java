package program;

import entity.Address;
import entity.Departament;
import entity.Employee;

import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        


        System.out.print("nome do departamento: ");
        String name = sc.nextLine();
        System.out.print("dia do pagamento ");
        int dayPay = sc.nextInt();
        sc.nextLine();
        System.out.print("email:  ");
        String email = sc.nextLine();
        System.out.print("telefone: ");
        String phone = sc.nextLine();
        Address address = new Address(email, phone);
        Departament departament = new Departament(name, dayPay, address);

        System.out.print("Quantos funcionários tem o departamento? ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 1; i <= n; i++){

            System.out.println("dados do funcionario "+ i+": ");
            System.out.print("nome: ");
            String nameFunc = sc.nextLine();
            System.out.print("salario: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            Employee employee = new Employee(nameFunc, salary);
            departament.addEmployee(employee);

        }
        System.out.println();
        System.out.println("folha pagamento");
        System.out.println("Departamento "+departament.getName()+ " = R$ "+ departament.payRoll());
        System.out.println("pagamento realizado no dia "+ departament.getPayDay());
        System.out.println("funcionarios");
        for(Employee employee: departament.getEmployees()){

            System.out.println(employee.getName());
        }
        System.out.println("Para dúvidas favor entrar em contato: "+ departament.getAddress().getEmail());

    }

}
