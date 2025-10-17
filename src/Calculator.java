public class Calculator {
    public double somme(double ... a){
        double somme = 0;
        for(double x:a){
             somme += x;
        }
        return somme;
    }
    public double soustraction(double ... a){
        double soustraction = a[0];
        for(int i=1;i<a.length;i++){
            soustraction -= a[i];
        }
        return soustraction;
    }
    public double multiplication(double ... a){
        double multiplication=1;
        for(double x:a){
            multiplication *=x;
        }
        return multiplication;
    }
    public double division(double a, double b){
        if(b==0){
            throw new ArithmeticException("Division by zero");
        }
        return a/b;
    }
}
