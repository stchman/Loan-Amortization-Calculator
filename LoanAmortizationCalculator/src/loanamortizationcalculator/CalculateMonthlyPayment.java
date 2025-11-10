package loanamortizationcalculator;

/**
 *
 * @author Bob Nelson
 */
public class CalculateMonthlyPayment {    
    public static double calculatePayment( double principle, double numPayments, double interestRatePercentage ) {
        // calculate the formula and return value
        return computeFormula( principle, numPayments, interestRatePercentage );
    }
    
    // method to compute the monthly payment using the loan amortization formula
    private static double computeFormula( double principle, double numPayments, double interestRatePercentage ) {
        // convert the interest rate to a decimal representation and then convert to monthly interest rate
        double monthlyInterestRate = ( interestRatePercentage / 100.0 ) / 12.0;
        
        // return the monthly payment
        return( principle * ( monthlyInterestRate + ( monthlyInterestRate / ( Math.pow( ( 1.0 + monthlyInterestRate ), numPayments ) - 1.0 ) ) ) ); 
    }
    
    // method to create and populate the string that will be the loan amortization table
    public static String amortizationTable( double principle, double numPayments, double interestRatePercentage ) {
        // create doubles needed
        double tempPrinciple = principle;
        double monthlyPrinciple = 0.0;
        double monthlyInterest = 0.0;

        // create a builder to create the Stirng
        StringBuilder sb = new StringBuilder();        
        
        // the monthly payment will be calculated once
        double payment = computeFormula( principle, numPayments, interestRatePercentage );
        
        // display total amount paid over the loan
        sb.append( "Total Amount Paid Over " ).append( Integer.toString( (int)numPayments ) ).append(" Payments = " ).append( String.format( "$%.2f\n", payment * numPayments ) );               
        
        // display the total interest paid
        sb.append( "Total Interest Paid = " ).append( String.format( "$%.2f\n\n", ( payment * numPayments ) - principle ) );
        
        // create a header row
        sb.append( "Payment #   Interest Paid    Principle Paid        Balance\n" );        
        sb.append( "-------------------------------------------------------------\n" );
        
        // loop through the payments constructing the loan amortization schedule
        for( int i = 0; i < numPayments; i++ ) {
            // extract the interest paid from the monthly payment
            monthlyInterest = ( tempPrinciple * ( interestRatePercentage / 100.0 ) ) / 12.0;
            
            // get the principle paid from the payment
            monthlyPrinciple = payment - monthlyInterest;
            
            // subtract the monthly principle paid from the overall principle
            tempPrinciple = tempPrinciple - monthlyPrinciple;
            
            // create list of values to be appended to the string
            sb.append( String.format( "%5d          $%-11.2f     $%-11.2f      $%-15.2f\n", i + 1, monthlyInterest, monthlyPrinciple, tempPrinciple ) );
        }
        
        // return back to the calling method
        return sb.toString();
    }
}
