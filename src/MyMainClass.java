
public static void main(String[] args) {

    Operation operation = new Operation(5, 3);
    int arraySize = 5;
    
    //Multiplication
    int mult = operation.multiplication(operation.first, operation.second);
    System.out.println("Multiplication (" + operation.first + " * " + operation.second + "): " + mult);
    
    //Addition
    int add = operation.addition(operation.first, operation.second);
    System.out.println("Addition (" + operation.first + " + " + operation.second + "): " + add);
    
    //Soustraction
    int sous = operation.soustraction(operation.first, operation.second);
    System.out.println("Soustraction (" + operation.first + " - " + operation.second + "): " + sous);
    
    //Exposant
    int exp = operation.exposant(operation.first, operation.second);
    System.out.println("Exposant (" + operation.first + "^" + operation.second + "): " + exp);
    
    //isPremier
    boolean isPrem1 = operation.isPremier(operation.first);
    boolean isPrem2 = operation.isPremier(operation.second);
    System.out.println("Est-ce que " + operation.first + " est premier ? " + isPrem1);
    System.out.println("Est-ce que " + operation.second + " est premier ? " + isPrem2);
    
    //ArrayAddition
    int sumArray = operation.CalculateArrayAddition(arraySize);
    System.out.println("Somme du tableau aléatoire: " + sumArray);
    System.out.println("Tableau: " + operation.ArrayAddition);
}
