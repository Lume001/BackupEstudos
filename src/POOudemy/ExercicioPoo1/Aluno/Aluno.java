package POOudemy.ExercicioPoo1.Aluno;

public class Aluno {
    String name;
    double n1;
    double n2;
    double n3;

    public double notaFinal(){

         double finalGrade = n1+n2+n3;

        if(finalGrade>60){
             System.out.println("Final grade: "+finalGrade+"\n" +
                     "PASS");
        }else{
            System.out.println("Final grade: "+finalGrade+"\n"+
            "FAILED\n" +
                    "MISSING: "+(60-finalGrade)+" Points");
        }
        return finalGrade;
    }



}
