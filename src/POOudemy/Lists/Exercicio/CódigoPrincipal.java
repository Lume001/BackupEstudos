package POOudemy.Lists.Exercicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CódigoPrincipal {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employeers> list = new ArrayList<>();

        System.out.println("How many employees will be registered? ");
        int n = sc.nextInt();

        for(int i =0; i<n; i++){
            System.out.println("Employee #"+i+": ");

            System.out.println("Id: ");
            Integer id = sc.nextInt();
            sc.nextLine();
            System.out.println("Name: ");
            String name = sc.nextLine();
            System.out.println("Salary");
            Double salary = sc.nextDouble();

            list.add(new Employeers(id, name, salary));
        }

        System.out.println("Enter the employee id that will have salary increase :");
        int id = sc.nextInt();

        Employeers emp = list.stream().filter(x -> x.getId()==id).findFirst().orElse(null);

        if(emp == null){
            System.out.println("This id does not exist!");
        }
        else{
            System.out.println("Enter the percentage: ");
            double percentage = sc.nextDouble();
            emp.increaseSalary(percentage);
        }

        System.out.println("List of employees: ");
        for(Employeers obj : list){
            System.out.println(obj);
        }


        sc.close();
    }
}
