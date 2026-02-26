class TypeConversionCastingDemo
 {
    public static void main(String[] args) 
{

        int theoryMarks = 85;          // int
        double practicalMarks = 78.5;  // double
        double totalMarks = theoryMarks + practicalMarks;
        System.out.println("Total Marks (double): " + totalMarks);
        int finalMarks = (int) totalMarks;
        System.out.println("Final Marks (int): " + finalMarks);
        float percentage = finalMarks;
        System.out.println("Percentage (float): " + percentage);
        char grade = 'A';
        int gradeValue = grade;
        System.out.println("Grade Value (int): " + gradeValue);
        char symbol = (char) 64;
        System.out.println("Symbol (char): " + symbol);
        boolean isPassed = percentage >= 40;
        System.out.println("Passed Status: " + isPassed);
    }
}
