import java.util.Scanner;

public class main {



    public static void main(String [] args){

        System.out.println(" Bank Program ");

        Scanner scanner= new Scanner(System.in);

        //Declaration varriables
        double solde=0;
        String choix ;
        boolean isRuning = true;
        double retir ;

        while (isRuning){
        System.out.println("1.Voir Solde ");
        System.out.println("2.Ajouter du solde ");
        System.out.println("3.retirer");
        System.out.println("4.Quitter ");

        System.out.println("----------------------------");

        System.out.print(" Entrer votre choix :");

        choix = scanner.next();

        switch(choix){
            case "1"->voirSolde(solde);
            case "2"->{

                System.out.print("Combien souhaiter vous deposer : ");
                double depo = scanner.nextDouble();
                if(depo>0){
                solde = ajouterSolde(solde,depo);
                System.out.println("votre depo de "+ depo +" est effectuer avec succes");
                }else{
                    System.out.println("Montant invalide!!!!");
                }

                }
                case "3"->{
                    System.out.print("Combien vous voulez retirer :");
                    retir = scanner.nextDouble();
                    if(retir>0 && retir<=solde){
                    solde=retirer(solde,retir);
                    System.out.println("Le montant de "+retir+" est retire avec succes ");
                    }else{
                        System.out.println("Montant invalide!!!!");
                    }

                }
                case "4" ->{

                isRuning=quitter(isRuning);

                System.out.println(" xxxxxxxxx Vous avez quitter votre espace xxxxxxxxx ");
            }
            default -> System.out.println("Vous devez choisir entre 1 <-> 4 !!!!!!!! ");

                }

    }


        scanner.close();
}


    static void voirSolde(double solde){System.out.printf("Votre solde est : %.2f \n",solde);}
    static double ajouterSolde(double solde,double depo){
        return solde+depo;
    }



    static double retirer(double solde,double retir){
        return solde - retir ;

    }
    static boolean quitter(boolean isRuning){ return isRuning=false;}


}

