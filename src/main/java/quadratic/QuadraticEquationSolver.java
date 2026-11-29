// AI Use: ChatGPT provided mathematical concept explanations and compilation error fixes.

package quadratic;

public class QuadraticEquationSolver{
    public static class Complex {
        private final double real;
        private final double imag;

        public Complex(double real, double imag) {
            this.real = real;
            this.imag = imag;
        }

        public double getReal() {
            return real;
        }

        public double getImaginary() {
            return imag;
        }
    
        @Override
        public String toString() {
            if(imag == 0) return String.valueOf(real);
            return real +(imag > 0 ? " + " : " - ") + Math.abs(imag) + "i";
        }
    }
    
           
    public Complex[] solve(double a, double b, double c) {
        if (a == 0) {
            if(b != 0) {
                return new Complex []{new Complex(-c / b, 0)};
            } else if(c != 0){
                return new Complex [0];
            } else{
                 throw new IllegalArgumentException("Infinite solutions ");
            }
           
        }
        double disc = b * b - 4 * a * c;
        
        if(disc < 0){
            double real = -b / (2 * a);
            double imag = Math.sqrt(-disc) / (2 * a);
            return new Complex[]{new Complex(real, imag), new Complex(real, -imag)};
            
        } else if(disc == 0){
            return new Complex[]{new Complex(-b / (2 * a), 0)};
        } else {
            double root1 = (-b + Math.sqrt(disc)) / (2 * a);
            double root2 = (-b - Math.sqrt(disc)) / (2 * a);
            return new Complex[]{new Complex(root1, 0), new Complex(root2, 0)};
        }
    }
}