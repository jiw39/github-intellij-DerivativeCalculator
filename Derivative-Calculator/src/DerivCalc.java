import java.util.Scanner;

public class DerivCalc
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Type the letter that corresponds to the operation necessary to evaluate the derivative of your expression.");
        System.out.println("(Please use expressions written in terms of x; if another variable is used in the original expression, please change all its instances to x).");
        System.out.println("a. Simple derivative (For simple terms with only a coefficient and an exponent)");
        System.out.println("b. Product rule");
        System.out.println("c. Quotient rule");
        System.out.println("d. ln(x)");
        System.out.println("e. e^x");
        System.out.println("f. Trigonometric (sin, cos, tan, csc, sec, cot)");
        System.out.println("**NOTE: This program does not support applications of the chain rule. All chain rule processes must be entered step by step.");
        String type = input.next();
        if(type.equals("a")){
            System.out.println("Enter a term in the form of Ax^n: ");
            String term = input.next();
            System.out.println("Enter an x-value to evaluate the derivative at: ");
            int x = input.nextInt();
            System.out.println("The derivative of " + term + " evaluated at x = " + x + " is: " + findDeriv(term, x));
        }
        else if (type.equals("b")){
            System.out.println("Enter a term in the form of Ax^n: ");
            String term = input.next();
            System.out.println("Enter the next term in the form of Ax^n: ");
            String nextTerm = input.next();
            System.out.println("Enter an x-value to evaluate the derivative at: ");
            int x = input.nextInt();
            System.out.println("The derivative of " + term + " * " + nextTerm + " evaluated at x = " + x + " is: " + productRule(term, nextTerm, x));
        }
        else if (type.equals("c")){
            System.out.println("Enter a term in the form of Ax^n: ");
            String term = input.next();
            System.out.println("Enter the next term in the form of Ax^n: ");
            String nextTerm = input.next();
            System.out.println("Enter an x-value to evaluate the derivative at: ");
            int x = input.nextInt();
            System.out.println("The derivative of " + term + " / " + nextTerm + " evaluated at x = " + x + " is: " + quotientRule(term, nextTerm, x));
        }
        else if (type.equals("d")){
            System.out.println("Enter a term in the form of ln(x): ");
            String term = input.next();
            System.out.println("Enter an x-value to evaluate the derivative at: ");
            int x = input.nextInt();
            System.out.println("The derivative of " + term  + " evaluated at x = " + x + " is: " + lnRule(term, (int)x));
        }
        else if (type.equals("e")){
            System.out.println("Enter a term in the form of Ae^x: ");
            String term = input.next();
            System.out.println("Enter an x-value to evaluate the derivative at: ");
            int x = input.nextInt();
            System.out.println("The derivative of " + term  + " evaluated at x = " + x + " is: " + eRule(term, x));
        }
        else if (type.equals("f")){
            System.out.println("Enter a trigonometric term: ");
            String term = input.next();
            System.out.println("Enter an x-value to evaluate the derivative at: ");
            int x = input.nextInt();
            System.out.println("The derivative of " + term  + " evaluated at x = " + x + " is: " + trigRule(term, (int)x));
        }

    }
    public static Double findDeriv(String userInput, int value)
    {
        if(userInput.indexOf('x') == -1){
            return 0.0;
        }
        if(userInput.length() == 1 && userInput.indexOf('x') != -1){
            return 1.0;
        }
        double newNum = 0;
        String numList = "";
        if(removeAfterChar(userInput, 'x').length() != 0 && userInput.indexOf('^') == -1){
            for (int i = 0; i < userInput.length(); i++)
            {
                if (Character.isDigit(userInput.charAt(i)))
                {
                    numList += userInput.charAt(i);
                }
                else
                {
                    newNum = Double.parseDouble(numList);
                    break;
                }
            }
            return newNum;
        }
        String exp = removeBeforeChar(userInput, '^');
        double expDouble = Double.parseDouble(exp);
        if(removeAfterChar(userInput, 'x').length() != 0 && userInput.indexOf('^') != -1){
            for (int i = 0; i < userInput.length(); i++)
            {
                if (Character.isDigit(userInput.charAt(i)))
                {
                    numList += userInput.charAt(i);
                }
                else
                {
                    newNum = Double.parseDouble(numList);
                    break;
                }
            }
            if(exp.indexOf('x') != -1){
                return Math.pow((value), expDouble-1) * (newNum * expDouble) * findDeriv(exp, value);
            }
            return Math.pow((value), expDouble-1) * (newNum * expDouble);
        }
        else if(removeAfterChar(userInput, 'x').length() == 0 && userInput.indexOf('^') != -1){
            return expDouble * Math.pow(value, expDouble-1);
        }
        return 0.0;
    }

    public static Double productRule(String term1, String term2, int value)
    {
        double base1 = 1;
        double base2 = 1;
        double exp1 = 1;
        double exp2 = 1;
        if(removeAfterChar(term1, 'x').length() != 0){
            base1 = Double.parseDouble(removeAfterChar(term1, 'x'));
        }
        if(removeAfterChar(term2, 'x').length() != 0){
            base2 = Double.parseDouble(removeAfterChar(term2, 'x'));
        }
        if(term1.indexOf('^') != -1 && term2.indexOf('^') != -1){
            exp1 = Double.parseDouble(removeBeforeChar(term1, '^'));
            exp2 = Double.parseDouble(removeBeforeChar(term2, '^'));
        }
        else if(term1.indexOf('^') != -1 && term2.indexOf('^') == -1){
            exp1 = Double.parseDouble(removeBeforeChar(term1, '^'));
        }
        else if(term1.indexOf('^') == -1 && term2.indexOf('^') != -1){
            exp2 = Double.parseDouble(removeBeforeChar(term1, '^'));
        }
        return findDeriv(term1, value) * (base2 * Math.pow(value, exp2)) + findDeriv(term2, value) * (base1 * Math.pow(value, exp1));
    }
    public static Double quotientRule(String term1, String term2, int value)
    {
        double base1 = 1;
        double base2 = 1;
        double exp1 = 1;
        double exp2 = 1;
        if(removeAfterChar(term1, 'x').length() != 0){
            base1 = Double.parseDouble(removeAfterChar(term1, 'x'));
        }
        if(removeAfterChar(term2, 'x').length() != 0){
            base2 = Double.parseDouble(removeAfterChar(term2, 'x'));
        }
        if(term1.indexOf('^') != -1 && term2.indexOf('^') != -1){
            exp1 = Double.parseDouble(removeBeforeChar(term1, '^'));
            exp2 = Double.parseDouble(removeBeforeChar(term2, '^'));
        }
        else if(term1.indexOf('^') != -1 && term2.indexOf('^') == -1){
            exp1 = Double.parseDouble(removeBeforeChar(term1, '^'));
        }
        else if(term1.indexOf('^') == -1 && term2.indexOf('^') != -1){
            exp2 = Double.parseDouble(removeBeforeChar(term1, '^'));
        }
        return ((findDeriv(term1, value) * (base2 * Math.pow(value, exp2)) - findDeriv(term2, value) * (base1 * Math.pow(value, exp1))) / ((Math.pow(base2, 2) * Math.pow(value, (exp2*2)))));
    }
    public static Double eRule(String term, int value){
        double base = 1.0;
        double e = 2.71828;
        if(!removeAfterChar(term, 'e').isEmpty()){
            base = Double.parseDouble(removeAfterChar(term, 'e'));
        }
        if(!removeBeforeChar(term, '^').isEmpty()){
            String exp = removeBeforeChar(term, '^');
            double val = findDeriv(exp, value);
            return base * val * (Math.pow(e, findDeriv(exp, value)));
        }
        return Math.pow(e, value);
    }
    public static Double lnRule(String term, int value){
        int start = term.indexOf('(') + 1;
        int end = term.indexOf(')');
        String parameter = term.substring(start, end);
        double doubleExp = 1;
        double base = 1;
        if(parameter.indexOf('^') != -1){
            doubleExp = Double.parseDouble(removeBeforeChar(parameter, '^'));
        }
        if(parameter.indexOf('x') != -1){
            if(removeAfterChar(parameter, 'x').length() > 0){
                base = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
        }
        return findDeriv(parameter, value) / (base * Math.pow(value, doubleExp));
    }
    public static Double trigRule(String term, int value){
        double base = 1;
        double base2 = 1;
        double exp = 1;
        int start = term.indexOf('(') + 1;
        int end = term.indexOf(')');
        String parameter = term.substring(start, end);
        if(term.indexOf("sin") != -1){
            if(removeAfterChar(term, 's').length() > 0){
                base = Double.parseDouble(removeAfterChar(term, 's'));
            }
            if(removeAfterChar(parameter, 'x').length() > 0){
                base2 = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
            if(parameter.indexOf('^') != -1){
                exp = Double.parseDouble(removeBeforeChar(parameter, '^'));
            }
            return base * Math.cos(base2 * (Math.pow(value, exp))) * findDeriv(parameter, value);
        }
        else if(term.indexOf("cos") != -1){
            if(removeAfterChar(term, 'c').length() > 0){
                base = Double.parseDouble(removeAfterChar(term, 'c'));
            }
            if(removeAfterChar(parameter, 'x').length() > 0){
                base2 = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
            if(parameter.indexOf('^') != -1){
                exp = Double.parseDouble(removeBeforeChar(parameter, '^'));
            }
            return -1 * base * Math.sin(base2 * (Math.pow(value, exp))) * findDeriv(parameter, value);
        }
        else if(term.indexOf("tan") != -1){
            if(removeAfterChar(term, 't').length() > 0){
                base = Double.parseDouble(removeAfterChar(term, 't'));
            }
            if(removeAfterChar(parameter, 'x').length() > 0){
                base2 = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
            if(parameter.indexOf('^') != -1){
                exp = Double.parseDouble(removeBeforeChar(parameter, '^'));
            }
            return base * (Math.pow((1/(Math.cos(base2 * (Math.pow(value, exp))))), 2)) * findDeriv(parameter, value);
        }
        else if (term.indexOf("csc") != -1){
            if(removeAfterChar(term, 'c').length() > 0){
                base = Double.parseDouble(removeAfterChar(term, 'c'));
            }
            if(removeAfterChar(parameter, 'x').length() > 0){
                base2 = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
            if(parameter.indexOf('^') != -1){
                exp = Double.parseDouble(removeBeforeChar(parameter, '^'));
            }
            return base * (1/(Math.tan(base2 * (Math.pow(value, exp)))) * -1 * 1/(Math.sin(base2 * (Math.pow(value, exp))))) * findDeriv(parameter, value);
        }
        else if (term.indexOf("sec") != -1){
            if(removeAfterChar(term, 's').length() > 0){
                base = Double.parseDouble(removeAfterChar(term, 's'));
            }
            if(removeAfterChar(parameter, 'x').length() > 0){
                base2 = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
            if(parameter.indexOf('^') != -1){
                exp = Double.parseDouble(removeBeforeChar(parameter, '^'));
            }
            return base * (1/(Math.cos(base2 * (Math.pow(value, exp)))) * Math.tan(base2 * (Math.pow(value, exp)))) * findDeriv(parameter, value);
        }
        else if (term.indexOf("cot") != -1){
            if(removeAfterChar(term, 'c').length() > 0){
                base = Double.parseDouble(removeAfterChar(term, 'c'));
            }
            if(removeAfterChar(parameter, 'x').length() > 0){
                base2 = Double.parseDouble(removeAfterChar(parameter, 'x'));
            }
            if(parameter.indexOf('^') != -1){
                exp = Double.parseDouble(removeBeforeChar(parameter, '^'));
            }
            return base * (-1 * Math.pow(1/(Math.sin(base2 * (Math.pow(value, exp)))), 2)) * findDeriv(parameter, value);
        }
        return 0.0;
    }
    public static String removeBeforeChar(String str, char targetChar) {
        int index = str.indexOf(targetChar);
        if(str.length() == 1){
            return "1";
        }
        if (index == -1) {
            return str;
        }
        return str.substring(index + 1);
    }
    public static String removeAfterChar(String str, char targetChar) {
        int index = str.indexOf(targetChar);
        if(str.length() == 1){
            return "1";
        }
        if (index == -1) {
            return str;
        }
        return str.substring(0, index);
    }
}