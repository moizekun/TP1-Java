public class TypeClient {
    public static void main(String[] args) {
        String type = args[0];
        int remise = 0;

        switch (type) {
            case "Standard":
                remise = 0;
                break;

            case "Fidele":
                remise = 5;
                break;

            case "Premium":
                remise = 10;
                break;
        }

        System.out.println("Type de client : " + type);
        System.out.println("Taux de remise : " + remise + " %");
    }
    
}
