public class ResultatEtudiant {
    
}public static void main(String[] args) {
        double moyenne = Double.parseDouble(args[0]);

        System.out.println("Moyenne : " + moyenne);

        if (moyenne >= 10) {
            System.out.println("Résultat : Admis");
        } else {
            System.out.println("Résultat : Ajourné");
        }
    }
