public class PenDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int students = 3;

        // Division gives the quotient (whole number of pens)
        int pensPerStudent = totalPens / students;
        
        // Modulus gives the remainder (leftover pens)
        int remainingPens = totalPens % students;

        System.out.println("The Pen Per Student is " + pensPerStudent + 
                           " and the remaining pen not distributed is " + remainingPens);
    }
}