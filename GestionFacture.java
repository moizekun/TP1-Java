public class GestionFacture {
    public static void main(String[] args) {

        boolean valide = true;

        if (args.length != 4) {
            System.out.println("Erreur : il faut exactement 4 arguments.");
            System.out.println("Usage : java GestionFacture <produit> <prix> <quantite> <typeClient>");
            return;
        }

        String produit = args[0];
        double prix = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = args[3];

        // Mission 5.1 : validation
        if (prix <= 0) {
            System.out.println("Erreur : le prix unitaire doit être strictement positif.");
            valide = false;
        }
        if (quantite <= 0) {
            System.out.println("Erreur : la quantité doit être strictement positive.");
            valide = false;
        }
        if (!typeClient.equals("Standard")
                && !typeClient.equals("Fidele")
                && !typeClient.equals("Premium")) {
            System.out.println("Erreur : type de client inconnu (Standard, Fidele ou Premium).");
            valide = false;
        }

        if (valide) {
            double montantInitial = prix * quantite;

            // Mission 5.2 : remise commerciale
            int tauxCommercial;
            if (montantInitial < 25000) {
                tauxCommercial = 0;
            } else if (montantInitial < 50000) {
                tauxCommercial = 5;
            } else if (montantInitial < 100000) {
                tauxCommercial = 10;
            } else {
                tauxCommercial = 15;
            }
            double remiseCommerciale = montantInitial * tauxCommercial / 100;

            // Mission 5.3 : remise client
            int tauxClient = 0;
            switch (typeClient) {
                case "Standard":
                    tauxClient = 0;
                    break;
                case "Fidele":
                    tauxClient = 5;
                    break;
                case "Premium":
                    tauxClient = 10;
                    break;
            }
            double remiseClient = montantInitial * tauxClient / 100;

            // Mission 5.4 : calculs finaux et affichage
            double totalRemises = remiseCommerciale + remiseClient;
            double montantFinal = montantInitial - totalRemises;

            System.out.println("===== FACTURE =====");
            System.out.println("Produit : " + produit);
            System.out.println("Prix unitaire : " + prix + " FCFA");
            System.out.println("Quantité : " + quantite);
            System.out.println("Type de client : " + typeClient);
            System.out.println("Montant initial : " + montantInitial + " FCFA");
            System.out.println("Remise commerciale : " + tauxCommercial + " % = " + remiseCommerciale + " FCFA");
            System.out.println("Remise client : " + tauxClient + " % = " + remiseClient + " FCFA");
            System.out.println("Total des remises : " + totalRemises + " FCFA");
            System.out.println("Montant final à payer : " + montantFinal + " FCFA");
        }
    }
}