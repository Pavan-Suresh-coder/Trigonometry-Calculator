package FinalTask;

import java.util.Scanner; //Importing the scanner module to use for the whole code//
import java.lang.Math; //Importing the Math Module in order to do the Trigonometry claucltions.//

public class TrigonometryCalculator
{//-------Pythagorean Theorem Methods------//
    public static void PTbasecalculation (double hypotenuse, double height)
    {
        Scanner keyboard = new Scanner(System.in); //Importing the Scanner class so that the RerRun string variable value//

        //Here I will use a2 = c2 - b2
        double baseanswer = Math.sqrt(Math.pow(hypotenuse,2) - Math.pow(height,2)); //The hypotenuse variable gets squared and subtracted by the height variable square. Then at the end it is square rooted to give the base side length//
        System.out.printf("\nThe hypotenuse from the values entered is %.2f.", baseanswer);//I have used System.out.printf to round teh value to 2 decimal spaces since the baseanswer variable calculation will give many values.//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");//Asking the user if they want to use the code again//
        String ReRun = keyboard.nextLine().toLowerCase(); //The value entered from the System.out.print is set to the ReRun  variable and is automatically set to lowercase//

        ReRun(ReRun); //Calling the ReRun method and assigned the ReRun String Variable to it/ THIS IS KNOWN AS A METHOD CALL//

    }
    public static void PTheightcalculation (double hypotenuse, double base)
    {
        Scanner keyboard = new Scanner(System.in); //Importing the Scanner class so that the RerRun string variable value//

        //Here I am using b2 = c2 - a2//
        double heightanswer = Math.sqrt(Math.pow(hypotenuse,2) - Math.pow(base,2));  //The hypotenuse variable gets squared and subtracted by the base variable squared. Then at the end it is square rooted to give the height length//
        System.out.printf("\nThe height side length from the values entered is %.2f.", heightanswer);//I have used System.out.printf to round teh value to 2 decimal spaces since the heightanswer variable calculation will give many values.//

        System.out.print("\nWould you like to Re-Run the code (y/n): "); //Asking the user if they want to use the code again//
        String ReRun = keyboard.nextLine().toLowerCase(); //The value entered from the System.out.print is set to the ReRun  variable and is automatically set to lowercase//

        ReRun(ReRun); //Calling the ReRun method and assigned the ReRun String Variable to it/ THIS IS KNOWN AS A METHOD CALL//
    }
    public static void PThypotenusecalculation (double base, double height)
    {
        Scanner keyboard = new Scanner(System.in);//Importing the Scanner class so that the RerRun string variable value//
        //Here I will use a2 + b2 = c2
        double hypotenuseanswer = Math.sqrt(Math.pow(base,2) + Math.pow(height,2)); //The base variable gets squared and added by the height variable squared. Then at the end it is square rooted to give the hypotenuse length//
        System.out.printf("\nThe hypotenuse side length from the values you entered is %.2f.", hypotenuseanswer); //I have used System.out.printf to round teh value to 2 decimal spaces since the hypotenuseanswer variable calculation will give many values.//

        System.out.print("\nWould you like to Re-Run the code (y/n): "); //Asking the user if they want to use the code again//
        String ReRun = keyboard.nextLine().toLowerCase(); //The value entered from the System.out.print is set to the ReRun  variable and is automatically set to lowercase//

        ReRun(ReRun);//Calling the ReRun method and assigned the ReRun String Variable to it/ THIS IS KNOWN AS A METHOD CALL//
    }
    //------------Primary Trigonometric Ratio Methods------//
    public static void SineHypotenuseBase1 (double height, double hypotenuse)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner class to use in method//

        double ratio = height / hypotenuse; //Makes from height and hypotenuse values to make ratio for the inverse of the ratio//
        double finalanswer = Math.toDegrees(Math.asin(ratio)); //Converts the values to degrees and does the sine inverse to find the angle. For this it is easier to degrees because it makes the angle more accurate.//

        System.out.printf("\nThe angle from the values entered is %.2f°", finalanswer); //using printf to round the value to 2 decimal places.//

        System.out.print("\nWould you like the values of all angles (y/n)?: "); //Asking if they would like the values of all angles//
        String yesorno1 = keyboard.nextLine().toLowerCase(); //Assigns the value from the above prompt and sets it to lowercase value//

        while(!yesorno1.equals("y") && !yesorno1.equals("n"))//If the value is not y or n it runs the following while loop//
        {
            System.out.print("Please enter y or n: "); //Asks the person to enter y or n since they did not enter the proper letter.//
            yesorno1 = keyboard.nextLine().toLowerCase(); //Assigns the value from the above prompt, and sets it to lowercase. When the value becomes y or n it goes directly to the if statements.//
        }

        if (yesorno1.equals("y")) //When the user enters "y" the following prints//
        {
            double anglesubtraction = 180 - (90 + finalanswer); //Subtracts the value of angle 2 to give the angle 3//

            System.out.printf("\nThe values of all the angles are 90°, %.2f°, %.2f°.",finalanswer, anglesubtraction); //rounds all the angle values to 2 decimal places//

            System.out.print("\nWould you like to Re-Run the code (y/n): "); //Askign if the user woudl liek to reRun the code//
            String ReRun = keyboard.nextLine().toLowerCase(); //Assigns the above value to the ReRun variable//

            ReRun(ReRun); //Calls the ReRun method and sends it ReRun variable//
        }
        else if (yesorno1.equals("n")) //When the user enters "n" the following prints//
        {
            System.out.println("\nThank you for using the program, please re-run if you have any more problems to solve!");

            System.out.print("\nWould you like to Re-Run the code (y/n): "); //Asks to ReRun//
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void CosineHypotenuseBase2 (double base, double hypotenuse)
    {
        Scanner keyboard = new Scanner(System.in); //Importing the Scanner Class to the method.//

        double ratio = base / hypotenuse; //Ratio to use for inverse of primary trig ratio//
        double finalanswer2 = Math.toDegrees(Math.acos(ratio)); //Sets the value to degrees and does the inverse of cos to give the value of the angle//

        System.out.printf("\nThe angle from the values entered is %.2f°", finalanswer2); //Rounds teh answer to 2 decimal places using printf//

        System.out.print("\nWould you like all the angles (y/n)?: "); //Asking the user if they would like all the angles//
        String yesorno2 = keyboard.nextLine().toLowerCase(); //Sets the value entered the prompt above to lowercase and assigns it to yesorno local string variable//

        while(!yesorno2.equals("y") && !yesorno2.equals("n"))//If not equal to y or n it runs the following loop//
        {
            System.out.print("Please enter y or n: ");
            yesorno2 = keyboard.nextLine().toLowerCase();
        }

        if (yesorno2.equals("y")) //When the user enters "y" the following prints//
        {
            double anglesubtraction2 = 180 - (90 + finalanswer2);

            System.out.printf("\nAll the angles are 90°, %.2f°, %.2f°", finalanswer2, anglesubtraction2); //Rounds all the values to 2 decimal places//

            System.out.print("\nWould you like to Re-Run the code (y/n): "); //Asks if they would like to rerun the code//
            String ReRun = keyboard.nextLine().toLowerCase(); //Asigns the value enetred to the prompt above to the ReRun Variable//

            ReRun(ReRun); //calls the method and assigns it that value//
        }
        else if (yesorno2.equals("n")) //When the user enters "n" the following prints//
        {
            System.out.println("\nThank you for using the program, please re-run if you have any more problems to solve!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }

    }
    public static void TangentHypotenuseBase3(double height, double base)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner Class into method//
        //tan. = opp. / adj.//
        double tangentratio = height / base; //Ratio built from height and base to use for inverse of trig ratio//
        double tangentprimarytriganswer = Math.toDegrees(Math.atan(tangentratio)); //Sets the value of inverse of tangent to degrees//

        System.out.printf("\nThe angle from the values entered is %.2f", tangentprimarytriganswer); //Rounds the answer to 2 decimal places//

        System.out.print("\nWould you like the values of all angles (y/n)?: "); //Asking if they would like all angles//
        String yesorno3 = keyboard.nextLine().toLowerCase(); //Sets the input from prompt above to lowercase and assigns it to the local yesorno3 variable//

        while(!yesorno3.equals("y") && !yesorno3.equals("n"))//If the input is not equal to y or n, it runs the following code//
        {
            System.out.print("Please enter y or n: ");
            yesorno3 = keyboard.nextLine().toLowerCase();
        }

        if (yesorno3.equals("y")) //If input is equal to "y" runs the follwoing//
        {
            double angleSubtraction = 180 - (90 + tangentprimarytriganswer);

            System.out.printf("\nThe values of all the angles are 90°, %.2f°, %.2f°.", tangentprimarytriganswer, angleSubtraction);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (yesorno3.equals("n"))//If input is equal to "n" runs the following//
        {
            System.out.println("\nThank you for using the code! Please re-run the code if you have any more doubts!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void SineHypotenuseHeight1 (double base1, double hypotenuse1)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner class to use in method. Similar ideology to the others above except the focus angle is now HYPOTENUSE/HEIGHT//

        //sin = opp. / hyp.//
        double ratio = base1 / hypotenuse1;
        double answer = Math.toDegrees(Math.asin(ratio));

        System.out.printf("\nThe angle from the values entered is %.2f°", answer);

        System.out.print("\nWould you like the value of all angles (y/n)?: ");
        String yesorno7 = keyboard.nextLine().toLowerCase();

        while (!yesorno7.equals("y") && !yesorno7.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            yesorno7 = keyboard.nextLine().toLowerCase();
        }

        if (yesorno7.equals("y"))
        {
            double subtraction = 180 - (90 + answer);
            System.out.printf("\nThe angles are 90°, %.2f°, %.2f°", answer, subtraction);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (yesorno7.equals("n"))
        {
            System.out.println("\nThank you for using the code! Please re-run if you have any doubts.");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void CosineHypotenuseHeight1 (double height, double hypotenuse)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner class to use in method. Similar ideology to the others above except the focus angle is now HYPOTENUSE/HEIGHT//


        //cos = adj. / opp.
        double ratio = height / hypotenuse;
        double answer = Math.toDegrees(Math.acos(ratio));

        System.out.printf("\nThe angle from the values entered is %.2f°", answer);

        System.out.print("\nWould you like the value of all angles (y/n)?: ");
        String yesorno7 = keyboard.nextLine().toLowerCase();

        while (!yesorno7.equals("y") && !yesorno7.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            yesorno7 = keyboard.nextLine().toLowerCase();
        }

        if (yesorno7.equals("y"))
        {
            double subtraction = 180 - (90 + answer);
            System.out.printf("\nThe angles are 90°, %.2f°, %.2f°", answer, subtraction);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (yesorno7.equals("n"))
        {
            System.out.println("\nThank you for using the code! Please re-run if you have any doubts.");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void TangentHypotenuseHeight (double base, double height)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner class to use in method. Similar ideology to the others above except the focus angle is now HYPOTENUSE/HEIGHT//


        double ratio = base / height;
        double answer = Math.toDegrees(Math.atan(ratio));

        System.out.printf("\nThe value of the angle is %.2f°", answer);

        System.out.print("\nWould you like the value of all angles (y/n)?: ");
        String yesorno7 = keyboard.nextLine().toLowerCase();

        while (!yesorno7.equals("y") && !yesorno7.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            yesorno7 = keyboard.nextLine().toLowerCase();
        }

        if (yesorno7.equals("y"))
        {
            double subtraction = 180 - (90 + answer);
            System.out.printf("\nThe angles are 90°, %.2f°, %.2f°", answer, subtraction);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (yesorno7.equals("n"))
        {
            System.out.println("Thank you for using the code! Please re-run if you have any doubts.");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }

    }
    //---------------Sinusoidal Methods---------------///
    public static void AmplitudeCalculations (double max, double min)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner Class to ask  user questions in method//
        //Amplitude = (max + min) / 2//
        double amplitude = (max - min) / 2; //Equation to find amplitude//
        System.out.printf("\nThe amplitude is %.2f", amplitude); //rounds the value to 2 decimal places//

        System.out.print("\nWould you like the value of the Equation of Axis as well (y / n)?: "); //Asking if user would liek the value for EOA.//
        String yesorno6 = keyboard.nextLine().toLowerCase(); //Sets the input from propmpt above automatically to lowercase.//

        while (!yesorno6.equals("y") && !yesorno6.equals("n")) //If the variable string value is not equal to y ot n it runs the following//
        {
            System.out.print("Please enter y or n: ");
            yesorno6 = keyboard.nextLine().toLowerCase();
        }

        if (yesorno6.equals("y")) //If teh variable string value is equal to "y" the following runs//
        {
            double EOA = (max + min) / 2; //Equation to fidn EOA is (max+min) / 2 //
            System.out.printf("The Equation of axis is %.2f", EOA);//Rounds the value to 2 decimal places//

            System.out.print("\nWould you like to Re-Run the code (y/n): "); //Askign user if tehy would lie kto rerun code//
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun); //Send the ReRun string value to to the ReRun method//
        }
        else if (yesorno6.equals("n")) //if the variable string value is equal to "n" the following runs//
        {
            System.out.println("Thank you for using the code! Please re-run to use again!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void PeriodCalculations (double max, double min, double kvalue)
    {
        Scanner keyboard = new Scanner(System.in); //importign Scanner Class to use in method.//

        double EOA = (max + min) / 2; //EOA calculation//
        double Avalue = (max-min) / 2; //Amplitude Calculation//
        double Period = 360 / kvalue; //Period Calculation//

        System.out.printf("\nThe period is %.2f", Period);

        System.out.print("\nWould you like an equation (y / n)?: ");
        String EquationAsk = keyboard.nextLine().toLowerCase();

        while (!EquationAsk.equals("y") && !EquationAsk.equals("n")) //If the string value enetred is not equal to y or n the follwoign runs//
        {
            System.out.print("Please enter y or n: ");
            EquationAsk = keyboard.nextLine().toLowerCase();
        }

        if (EquationAsk.equals("y")) // If yes teh following runs//
        {
            EquationStatement1(kvalue, EOA, Avalue); //Send the 3 double type variables to the method and performs teh calculation//
        }
        else if (EquationAsk.equals("n")) //If the string value entered is "n' following runs//
        {
            System.out.println("Thank you for using the program! Please re-run if you have any doubts!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void EquationStatement1 (double AVALUE, double KVALUE, double EOA)
    {
        Scanner keyboard = new Scanner(System.in); //Importing Scanner in Method//

        System.out.print("Is there a vertical shift up/down (y / n)?: "); //Askign if tehre is a vertical shift//
        String VerticalShift = keyboard.nextLine().toLowerCase(); //Sets the string value from the point above and puts it to lowercase along with assignoing it to the local vertical shift variable//

        while(!VerticalShift.equals("y") && !VerticalShift.equals("n")) //If the input is not equal to y or n the following code runs//
        {
            System.out.print("Please enter y or n: ");
            VerticalShift = keyboard.nextLine().toLowerCase();
        }

        if (VerticalShift.equals("y")) //If the strign alue is equal to "y" the following code runs//
        {
            System.out.println("The equation is: " + AVALUE + " sin" + "(" + KVALUE +"x)" + "+ " +"(" + EOA + ")");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun); //Callign ReRun method//
        }
        else if (VerticalShift.equals("n")) //If the string value "n" is entered following code runs//
        {
            System.out.println("The equation is: " + AVALUE + " sin" + "(" + KVALUE +"x)");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void FullEquation1 (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "sin [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")"); //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void FullEquation2 (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "sin [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void FullEquation3 (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "sin [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void FullEquation4 (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "sin [" + horizontal + "(x - " + leftright + ") + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void PeriodCalculationsCosine(double max, double min, double kvalue)
    {
        Scanner keyboard = new Scanner(System.in); //Similar to the Sine calculation except now I am using Cosine only difference//

        double period = 360 / kvalue;
        System.out.printf("\nThe period is %.2f ", period);

        System.out.print("\nWould you like an equation (y/n)?: ");
        String EquationAsk = keyboard.nextLine().toLowerCase();

        while(!EquationAsk.equals("y") && !EquationAsk.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            EquationAsk = keyboard.nextLine().toLowerCase();
        }

        if (EquationAsk.equals("y"))
        {
            System.out.print("\nIs there a vertical shift (y/n)?: ");
            String VerticalShift = keyboard.nextLine().toLowerCase();

            while(!VerticalShift.equals("y") && !VerticalShift.equals("n"))
            {
                System.out.print("Please enter y or n: ");
                VerticalShift = keyboard.nextLine().toLowerCase();
            }

            if (VerticalShift.equals("y"))
            {
                double EOA = (max + min) / 2;
                double avalue = (max-min) / 2;
                System.out.println("\nThe equation is " + avalue + "cos" + "(" + kvalue +"x) + " + "(" + EOA +")");

                System.out.print("\nWould you like to Re-Run the code (y/n): ");
                String ReRun = keyboard.nextLine().toLowerCase();

                ReRun(ReRun);
            }
            else if (VerticalShift.equals("n"))
            {
                double avalue = (max-min) / 2;
                System.out.println("\nThe equation is " + avalue + "cos" + "(" + kvalue +"x)");

                System.out.print("\nWould you like to Re-Run the code (y/n): ");
                String ReRun = keyboard.nextLine().toLowerCase();

                ReRun(ReRun);
            }
        }

        else if (EquationAsk.equals("n"))
        {
            System.out.println("\nThank you for using the code!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void FullEquation1Cosine(double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "cos [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void FullEquation2Cosine (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "cos [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void FullEquation3Cosine (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "cos [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }
    public static void FullEquation4Cosine (double amplitude, double horizontal, double leftright, double updown)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("\nThe Equation is: " + amplitude + "cos [" + horizontal + "(x - " + leftright + ")] + (" + updown + ")");  //Equation printing from values given by method call in main method//

        System.out.print("\nWould you like to Re-Run the code (y/n): ");
        String ReRun = keyboard.nextLine().toLowerCase();

        ReRun(ReRun);
    }

    //----------------------Sine and cosine Law Method----------------------------//
    public static void SineAngleCalculation(double side1, double angle1, double side2)
    {
        Scanner keyboard = new Scanner(System.in); //Imports teh Scanner Class//

        double angle1Radians = Math.toRadians(angle1); //Converting to radians since it is more accurate to calculate for Sine Law when calculating sides. Starts at points from unit circle therefore more accurate//

        double sinOfAngle2 = (side2 * Math.sin(angle1Radians)) / side1;

        // Check if the value is valid (must be between -1 and 1)
        if (sinOfAngle2 > 1 || sinOfAngle2 < -1)
        {
            System.out.println("\nError: These values don't form a valid triangle.");
            System.out.println("Please Re-Run the code again if you have any more doubts!");
            return; //Prints the statement that it does not create a valid triangle//
        }

        double angle2 = Math.toDegrees(Math.asin(sinOfAngle2));

        System.out.printf("\nThe angle from values entered is %.2f°", angle2);

        System.out.print("\nWould you like the value of all angles (y / n)?: ");
        String ALlAnglesYorN = keyboard.nextLine().toLowerCase();

        while (!ALlAnglesYorN.equals("y") && !ALlAnglesYorN.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            ALlAnglesYorN = keyboard.nextLine();
        }
        if (ALlAnglesYorN.equals("y"))
        {
            double angle3 = 180 - (angle2 + angle1);

            System.out.printf("\nThe angles are %.2f°, %.2f°, %.2f°", angle1, angle2, angle3);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (ALlAnglesYorN.equals("n"))
        {
            System.out.println("\nThank you for using the program!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void SineSideCalculation(double sideA, double angleA, double angleB)
    {
        Scanner keyboard = new Scanner(System.in);

        double angle1Radians = Math.toRadians(angleA);
        double angle2Radians = Math.toRadians(angleB);

        // Sine law: sideB = sideA * sin(angle2) / sin(angle1)
        double sideB = sideA * Math.sin(angle2Radians) / Math.sin(angle1Radians);

        System.out.printf("\nThe side length from values entered is %.2f", sideB);

        System.out.print("\nWould you like the value of all side lengths (y / n)?: ");
        String allSidesYorN = keyboard.nextLine().toLowerCase();

        while (!allSidesYorN.equals("y") && !allSidesYorN.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            allSidesYorN = keyboard.nextLine();
        }

        if (allSidesYorN.equals("y"))
        {
            // Calculate the third angle
            double angle3 = 180 - (angleA + angleB);
            double angle3Radians = Math.toRadians(angle3); //Sets the angle to radians from degrees//

            // Calculate the third side
            double sideC = sideA * Math.sin(angle3Radians) / Math.sin(angle1Radians);

            System.out.printf("\nThe side lengths are %.2f, %.2f, %.2f", sideA, sideB, sideC);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (allSidesYorN.equals("n"))
        {
            System.out.println("\nThank you for using the program! Please Re-run if you have any more questions!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }


    }
    public static void CosAngleCalculation (double side1, double side2, double side3)
    {
        Scanner keyboard = new Scanner(System.in);

        // Cosine law: cos(C) = (a² + b² - c²) / (2ab)
        // side3 is opposite to the angle we're finding//
        double numerator = (side1 * side1) + (side2 * side2) - (side3 * side3);
        double denominator = 2 * side1 * side2;
        double cosValue = numerator / denominator;

        // Check if the value is valid (must be between -1 and 1)
        if (cosValue > 1 || cosValue < -1)
        {
            System.out.println("\nError: These values don't form a valid triangle.");
            return;
        }

        // Math.acos returns radians, so convert to degrees
        double angle = Math.toDegrees(Math.acos(cosValue));

        System.out.printf("\nThe angle opposite to side %.2f is %.2f°", side3, angle);

        System.out.print("\nWould you like the value of all angles (y / n)?: ");
        String allAnglesYorN = keyboard.nextLine().toLowerCase();

        while(!allAnglesYorN.equals("y") && !allAnglesYorN.equals("n"))
        {
            System.out.print("Please enter y or n: ");
            allAnglesYorN = keyboard.nextLine();
        }
        if (allAnglesYorN.equals("y"))
        {
            // Calculate second angle (opposite to side2)
            double numerator2 = (side1 * side1) + (side3 * side3) - (side2 * side2);
            double cosValue2 = numerator2 / (2 * side1 * side3);
            double angle2 = Math.toDegrees(Math.acos(cosValue2));

            // Calculate third angle
            double angle3 = 180 - (angle + angle2);

            System.out.printf("\nThe angles are %.2f°, %.2f°, %.2f°", angle, angle2, angle3);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (allAnglesYorN.equals("n"))
        {
            System.out.println("\nThank you for using the code! Please re-run if you require any more advice!");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }
    public static void CosineSideLengthCalculation(double side1, double side2, double angle)
    {
        Scanner keyboard = new Scanner(System.in); //imports the scanner class into this method to use for the yes or no for ReRun Method//

        // Convert angle from degrees to radians
        double angleRadians = Math.toRadians(angle);

        // Cosine law: c² = a² + b² - 2ab·cos(C)
        double cSquared = (side1 * side1) + (side2 * side2) - (2 * side1 * side2 * Math.cos(angleRadians));

        // Check if the value is valid (must be positive)
        if (cSquared < 0)
        {
            System.out.println("\nError: These values don't form a valid triangle.");
            return; //Returns the string above to teh user//
        }

        //M UST FIND ANGLE TO FINS SIDE LENGTH//
        double side3 = Math.sqrt(cSquared); //The side3 variable is teh square root of the csquared variablE value//

        System.out.printf("\nThe side length opposite to the %.2f° angle is %.2f", angle, side3); //Rounds the answer off all angles//

        System.out.print("\nWould you like the value of all side lengths (y / n)?: "); //Asks teh user if they want all the angles//
        String allSidesYorN = keyboard.nextLine().toLowerCase(); //Assigns the value automatically to a lowercase value to the allSidesYorN variable//

        while(!allSidesYorN.equals("y") && !allSidesYorN.equals("n")) //If the input is not equal to y or n the following prints//
        {
            System.out.print("Please enter y or n: "); //Akss teh user to enetr y or n//
            allSidesYorN = keyboard.nextLine(); //assigns the value inputted to that variable//
        }

        if (allSidesYorN.equals("y"))
        {
            // Calculate the other two angles using cosine law
            // Finding angle opposite to side1
            double cosAngle1 = ((side2 * side2) + (side3 * side3) - (side1 * side1)) / (2 * side2 * side3);
            double angle1 = Math.toDegrees(Math.acos(cosAngle1));

            // Finding angle opposite to side2
            double angle2 = 180 - (angle + angle1);

            System.out.printf("\nAll sides: %.2f, %.2f, %.2f", side1, side2, side3);
            System.out.printf("\nAll angles: %.2f°, %.2f°, %.2f°", angle1, angle2, angle);

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
        else if (allSidesYorN.equals("n"))
        {
            System.out.println("\nThank you for using the code! Please Re-Run if you have any other questions.");

            System.out.print("\nWould you like to Re-Run the code (y/n): ");
            String ReRun = keyboard.nextLine().toLowerCase();

            ReRun(ReRun);
        }
    }

    public static void ReRun(String YorN)
    {
        while (!YorN.equals("y") && !YorN.equals("n")) //If the ReRun value inputted is nto equal to y or n it runs the following//
        {
            Scanner keyboard = new Scanner(System.in);

            System.out.print("Please enter y or n: ");
            YorN = keyboard.nextLine().toLowerCase();
        }
        while (YorN.equals("y"))
        {
            {
                Scanner keyboard = new Scanner(System.in);
                double choice1;

                System.out.println("\nWelcome to the Trigonometry Calculator! You have 4 option to choose what to calculate below:");
                System.out.println("1. Pythagorean Theorem\n2. Primary Trigonometric Ratios\n3. Calculations for graphing sine/cosine\n4. Sine and Cosine Law");

                System.out.print("Please enter the number of which option you choosing: ");
                while (!keyboard.hasNextDouble())
                {
                    System.out.print("Invalid input. Please enter a number (1-4): ");
                    keyboard.next();
                }
                choice1 = keyboard.nextDouble();

                while (choice1 != 1 && choice1 != 2 && choice1 != 3 && choice1 != 4)
                {
                    System.out.print("Invalid Input. Please enter (1-4): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number (1-4): ");
                        keyboard.next();
                    }
                    choice1 = keyboard.nextDouble();
                }

                keyboard.nextLine();

                if (choice1 == 1)
                {
                    String WhichSideToFind;
                    System.out.println("\nWelcome to the Pythagorean Theorem interface! Please see the options for which you want to solve below: ");
                    System.out.println("a. base\nb. height\nc. hypotenuse");

                    System.out.print("Please enter the letter option for which you want to solve for: ");
                    WhichSideToFind = keyboard.nextLine().toLowerCase();

                    while (!WhichSideToFind.equals("a") && !WhichSideToFind.equals("b") && !WhichSideToFind.equals("c"))
                    {
                        System.out.print("Invalid value Entered! Please enter the correct option!: ");
                        WhichSideToFind = keyboard.nextLine().toLowerCase();
                    }

                    if (WhichSideToFind.equals("a"))
                    {
                        double PTheight;
                        double PThypotenuse;

                        System.out.print("\nEnter the height side length (without unit of measurement): ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        PTheight = keyboard.nextDouble();
                        while(PTheight <= 0)
                        {
                            System.out.print("Please enter a number greater than 0 for the HEIGHT: ");
                            PTheight = keyboard.nextDouble();
                        }

                        System.out.print("Enter the hypotenuse side length (without unit of measurement): ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter a valid number for the HYPOTENUSE: ");
                            keyboard.next();
                        }
                        PThypotenuse = keyboard.nextDouble();
                        while(PThypotenuse <= 0)
                        {
                            System.out.print("Please enter a number greater than 0 for the HYPOTENUSE: ");
                            PThypotenuse = keyboard.nextDouble();
                        }

                        if (PThypotenuse > PTheight)
                        {
                            PTbasecalculation(PThypotenuse, PTheight);
                        }
                        while (PThypotenuse <= PTheight)
                        {
                            System.out.println("Please Enter a valid value! The hypotenuse is the longest side!");
                            System.out.print("\nEnter the height side length (without unit of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            PTheight = keyboard.nextDouble();
                            System.out.print("Enter the hypotenuse side length (without unit of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            PThypotenuse = keyboard.nextDouble();

                            if (PThypotenuse > PTheight)
                            {
                                PTbasecalculation(PThypotenuse, PTheight);
                            }
                        }
                    }

                    else if (WhichSideToFind.equals("b"))
                    {
                        double PTBase;
                        double PTHypotenuse2;

                        System.out.print("\nEnter the base side length (without the unit of measurement): ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        PTBase = keyboard.nextDouble();
                        while(PTBase <= 0)
                        {
                            System.out.print("Please enter a number greater than 0 for the BASE: ");
                            PTBase = keyboard.nextDouble();
                        }

                        System.out.print("Enter the hypotenuse side length (without the unit of measurement): ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        PTHypotenuse2 = keyboard.nextDouble();
                        while (PTHypotenuse2 <= 0)
                        {
                            System.out.print("Please enter a number greater than 0 for the HYPOTENUSE: ");
                            PTHypotenuse2 = keyboard.nextDouble();
                        }

                        if (PTHypotenuse2 > PTBase)
                        {
                            PTheightcalculation(PTHypotenuse2,PTBase);
                        }
                        while (PTHypotenuse2 <= PTBase)
                        {
                            System.out.println("\nPlease enter a valid value! The hypotenuse is the longest side!");
                            System.out.print("\nEnter the base side length (without the unit of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            PTBase = keyboard.nextDouble();
                            System.out.print("Enter the hypotenuse side length (without the unit of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            PTHypotenuse2 = keyboard.nextDouble();

                            if (PTHypotenuse2 > PTBase)
                            {
                                PTheightcalculation(PTHypotenuse2,PTBase);
                            }

                        }

                    }

                    else if (WhichSideToFind.equals("c"))
                    {
                        double PTBase2;
                        double PtHeight2;

                        System.out.print("\nEnter the base side length (without unit of measurement): ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        PTBase2 = keyboard.nextDouble();
                        while (PTBase2 <= 0)
                        {
                            System.out.print("Please enter a value greater than 0 for BASE: ");
                            PTBase2 = keyboard.nextDouble();
                        }

                        System.out.print("Enter the height side length (without unit of measurement): ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        PtHeight2 = keyboard.nextDouble();
                        while (PtHeight2 <= 0)
                        {
                            System.out.print("Please enter a value greater than 0 for Height: ");
                            PtHeight2 = keyboard.nextDouble();
                        }

                        PThypotenusecalculation(PTBase2, PtHeight2);
                    }

                }
                else if (choice1 == 2)
                {
                    String WhichSideToFind2;
                    System.out.println("\nWelcome to the Primary Trigonometric Interface! Please see the options for which you want to solve below");
                    System.out.println("a. hypotenuse/base\nb. hypotenuse/height");

                    System.out.print("Please enter the letter option for which you want to solve for: ");
                    WhichSideToFind2 = keyboard.nextLine().toLowerCase();


                    while (!WhichSideToFind2.equals("a") && !WhichSideToFind2.equals("b"))
                    {
                        System.out.print("Please enter the correct letter!: ");
                        WhichSideToFind2 = keyboard.nextLine().toLowerCase();
                    }

                    if (WhichSideToFind2.equals("a"))
                    {
                        String PrimaryTrigRatio1;

                        System.out.println("\nHere are the options for primary trigonometric ratio:\naa. sine\nab. cosine\nac. tangent");

                        System.out.print("Please enter the letter option for the ratio you want to calculate with: ");
                        PrimaryTrigRatio1 = keyboard.nextLine().toLowerCase();

                        while (!PrimaryTrigRatio1.equals("aa") && !PrimaryTrigRatio1.equals("ab") && !PrimaryTrigRatio1.equals("ac"))
                        {
                            System.out.println("\nThe letters valid for entry are aa, ab, or ac");
                            System.out.print("Enter the letter/letters of which option you would like to enter: ");
                            PrimaryTrigRatio1 = keyboard.nextLine().toLowerCase();
                        }

                        if (PrimaryTrigRatio1.equals("aa"))
                        {
                            System.out.println("\nThe focus angle has been set to HYPOTENUSE/BASE and don't forget...sine = opp./hyp.");
                            double sineheightlength;
                            double sinehypotenuselength;

                            System.out.print("Enter the height side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            sineheightlength = keyboard.nextDouble();
                            while(sineheightlength <= 0)
                            {
                                System.out.print("Enter a value greater than 0 for the height: ");
                                sineheightlength = keyboard.nextDouble();
                            }

                            System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            sinehypotenuselength = keyboard.nextDouble();

                            if (sinehypotenuselength > sineheightlength)
                            {
                                SineHypotenuseBase1(sineheightlength,sinehypotenuselength);
                            }
                            while (sinehypotenuselength <= sineheightlength)
                            {
                                System.out.println("\nPlease enter a valid value! Hypotenuse is the longest side!");
                                System.out.print("Enter the height side length (without units of measurement): ");
                                sineheightlength = keyboard.nextDouble();
                                System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                                sinehypotenuselength = keyboard.nextDouble();

                                if (sinehypotenuselength > sineheightlength)
                                {
                                    SineHypotenuseBase1(sineheightlength,sinehypotenuselength);
                                }
                            }

                        }
                        else if (PrimaryTrigRatio1.equals("ab"))
                        {
                            System.out.println("\nThe focus angle has been set to HYPOTENUSE/BASE and don't forget...cos = adj./hyp.");
                            double sinebaselength;
                            double sinehypotneuselength2;

                            System.out.print("Enter the base side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            sinebaselength = keyboard.nextDouble();
                            while (sinebaselength <= 0)
                            {
                                System.out.print("Enter a value greater than 0 for the BASE: ");
                                sinebaselength = keyboard.nextDouble();
                            }

                            System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            sinehypotneuselength2 = keyboard.nextDouble();

                            if (sinehypotneuselength2 > sinebaselength)
                            {
                                CosineHypotenuseBase2(sinebaselength, sinehypotneuselength2);
                            }
                            while (sinehypotneuselength2 <= sinebaselength)
                            {
                                System.out.println("\nPlease enter a valid value! The hypotenuse is the longest side!");

                                System.out.print("Enter the base side length (without units of measurement): ");
                                sinebaselength = keyboard.nextDouble();
                                System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                                sinehypotneuselength2 = keyboard.nextDouble();

                                if (sinehypotneuselength2 > sinebaselength)
                                {
                                    CosineHypotenuseBase2(sinebaselength, sinehypotneuselength2);
                                }
                            }


                        }
                        else if (PrimaryTrigRatio1.equals("ac"))
                        {
                            System.out.println("\nThe focus angle has been set to HYPOTENUSE/BASE and don't forget... tan = opp./adj.");
                            double tangentadjacent;
                            double tangentopposite;

                            System.out.print("Enter the height side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            tangentopposite = keyboard.nextDouble();
                            while (tangentopposite <= 0)
                            {
                                System.out.print("Enter a number greater than 0 for the HEIGHT: ");
                                tangentopposite = keyboard.nextDouble();
                            }

                            System.out.print("Enter the base side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            tangentadjacent = keyboard.nextDouble();
                            while (tangentadjacent <= 0)
                            {
                                System.out.print("Enter a number greater than 0 for BASE: ");
                                tangentadjacent = keyboard.nextDouble();
                            }

                            TangentHypotenuseBase3(tangentopposite, tangentadjacent);
                        }
                    }
                    else if (WhichSideToFind2.equals("b"))
                    {
                        System.out.println("\nHere are the options for primary trigonometric ratio:\naa. sine\nab. cosine\nac. tangent");
                        System.out.print("Enter the letter/letters of which option you would like to enter: ");
                        String PrimaryTrigRatio2 = keyboard.nextLine().toLowerCase();

                        while (!PrimaryTrigRatio2.equals("aa") && !PrimaryTrigRatio2.equals("ab") && !PrimaryTrigRatio2.equals("ac"))
                        {
                            System.out.println("\nNot a valid value!");
                            System.out.print("Enter the letter/letters of which option you would like to enter: ");
                            PrimaryTrigRatio2 = keyboard.nextLine().toLowerCase();
                        }


                        if (PrimaryTrigRatio2.equals("aa"))
                        {
                            System.out.println("\nThe focus angle has been set to HYPOTENUSE/HEIGHT and don't forget...sin = opp. / hyp.");

                            System.out.print("Enter the base side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double SineHypotenuseHeightBase = keyboard.nextDouble();
                            while(SineHypotenuseHeightBase <= 0)
                            {
                                System.out.print("Enter a number greater than 0 for the BASE: ");
                                SineHypotenuseHeightBase = keyboard.nextDouble();
                            }

                            System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                            double SineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                            if (SineHypotenuseHeightHypotenuse > SineHypotenuseHeightBase)
                            {
                                SineHypotenuseHeight1(SineHypotenuseHeightBase, SineHypotenuseHeightHypotenuse);
                            }
                            while (SineHypotenuseHeightHypotenuse <= SineHypotenuseHeightBase)
                            {
                                System.out.println("\nPlease enter a valid value! Hypotenuse is the longest side on the triangle!");
                                System.out.print("Enter the base side length (without units of measurement): ");
                                SineHypotenuseHeightBase = keyboard.nextDouble();
                                System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                                SineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                                if (SineHypotenuseHeightHypotenuse > SineHypotenuseHeightBase)
                                {
                                    SineHypotenuseHeight1(SineHypotenuseHeightBase, SineHypotenuseHeightHypotenuse);
                                }
                            }
                        }
                        else if (PrimaryTrigRatio2.equals("ab"))
                        {
                            System.out.println("\nThe focus angle has been set to HYPOTENUSE/HEIGHT..don't forget cos = adj. / hyp.");
                            System.out.print("Enter the base side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double CosineHypotenuseHeightHeight = keyboard.nextDouble();
                            while (CosineHypotenuseHeightHeight <= 0)
                            {
                                System.out.print("Please enter a number greater than 0 for HEIGHT: ");
                                CosineHypotenuseHeightHeight = keyboard.nextDouble();
                            }

                            System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double CosineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                            //--------------------Method Calls---------------------------//
                            if (CosineHypotenuseHeightHypotenuse > CosineHypotenuseHeightHeight)
                            {
                                CosineHypotenuseHeight1(CosineHypotenuseHeightHeight, CosineHypotenuseHeightHypotenuse);
                            }

                            while (CosineHypotenuseHeightHypotenuse <= CosineHypotenuseHeightHeight)
                            {
                                System.out.println("\nPlease enter valid values! Hypotenuse is the longest side on the triangle!");
                                System.out.print("Enter the base side length (without units of measurement): ");
                                CosineHypotenuseHeightHeight = keyboard.nextDouble();
                                System.out.print("Enter the base side length (without units of measurement): ");
                                CosineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                                if (CosineHypotenuseHeightHypotenuse > CosineHypotenuseHeightHeight)
                                {
                                    CosineHypotenuseHeight1(CosineHypotenuseHeightHeight, CosineHypotenuseHeightHypotenuse);
                                }
                            }

                        }
                        else if (PrimaryTrigRatio2.equals("ac"))
                        {
                            System.out.println("\nThe focus angle has been set to HYPOTENUSE/HEIGHT..don't forget tan. = opp. / adj.");
                            System.out.print("Enter the base side length (without units of measure): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double TangentBaseSideLengthHypBase = keyboard.nextDouble();
                            while (TangentBaseSideLengthHypBase <= 0)
                            {
                                System.out.print("Enter a value greater than 0 for BASE: ");
                                TangentBaseSideLengthHypBase = keyboard.nextDouble();
                            }


                            System.out.print("Enter the height side length (without units of measure): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double TangentBaseHeightLengthHypHeight = keyboard.nextDouble();
                            while (TangentBaseHeightLengthHypHeight <= 0)
                            {
                                System.out.print("Enter a value greater than 0 for HEIGHT: ");
                                TangentBaseHeightLengthHypHeight = keyboard.nextDouble();
                            }

                            TangentHypotenuseHeight(TangentBaseSideLengthHypBase, TangentBaseHeightLengthHypHeight);
                        }

                    }

                }
                else if (choice1 == 3)
                {
                    System.out.println("\nThis interface is used for the graphing calculation values of sine and cosine!");
                    System.out.print("Please choose which trig ratio you will use (a. sine or b. cosine): ");
                    String TrigChoice = keyboard.nextLine().toLowerCase();

                    while(!TrigChoice.equals("a") && !TrigChoice.equals("b"))
                    {
                        System.out.print("Please enter a valid letter!: ");
                        TrigChoice = keyboard.nextLine().toLowerCase();
                    }

                    if (TrigChoice.equals("a"))
                    {
                        System.out.println("\nBelow are the values for which you can solve for: ");
                        System.out.println("aa. amplitude\nab. period\nac. Making an equation");
                        System.out.print("Please Choose which option to solve: ");
                        String SinusoidalChoice = keyboard.nextLine().toLowerCase();

                        while (!SinusoidalChoice.equals( "aa" ) && !SinusoidalChoice.equals( "ab" ) && !SinusoidalChoice.equals( "ac" ))
                        {
                            System.out.print("Invalid value Entered! Please enter the correct option!: ");
                            SinusoidalChoice = keyboard.nextLine().toLowerCase();
                        }

                        if (SinusoidalChoice.equals( "aa" ))
                        {
                            System.out.print("\nEnter the maximum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double maximum = keyboard.nextDouble();
                            System.out.print("Enter the minimum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double minimum = keyboard.nextDouble();

                            if (maximum > minimum)
                            {
                                AmplitudeCalculations(maximum, minimum);
                            }
                            while (minimum >= maximum)
                            {
                                System.out.println("\nPlease Enter Valid Values!");
                                System.out.print("\nEnter the maximum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                maximum = keyboard.nextDouble();

                                System.out.print("Enter the minimum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                minimum = keyboard.nextDouble();

                                if (maximum > minimum)
                                {
                                    AmplitudeCalculations(maximum, minimum);
                                }
                            }
                        }
                        else if (SinusoidalChoice.equals( "ab" ))
                        {
                            System.out.print("\nSince you are using sine, the graph start at the EOA. In order to find the period, it must start at the EOA and one cycle is when it return to the value the same direction it goes.");

                            System.out.print("\nEnter the maximum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double maximum2 = keyboard.nextDouble();

                            System.out.print("Enter the minimum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double minimum2 = keyboard.nextDouble();

                            System.out.print("Enter the k-value (responsible for horizontal compression and stretch): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double Kvalue = keyboard.nextDouble();
                            while (Kvalue <= 0)
                            {
                                System.out.print("Please enter a value greater than 0 for k-value: ");
                                Kvalue = keyboard.nextDouble();
                            }

                            while (minimum2 >= maximum2)
                            {
                                System.out.println("\nPlease enter proper values! The minimum CANNOT be greater than maximum!");
                                System.out.println("However the k-value entered stays as is.");

                                System.out.print("Enter the maximum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                maximum2 = keyboard.nextDouble();

                                System.out.print("Enter the minimum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                minimum2 = keyboard.nextDouble();
                            }
                            if (maximum2 > minimum2)
                            {
                                PeriodCalculations(maximum2, minimum2, Kvalue);
                            }
                        }

                        else if (SinusoidalChoice.equals( "ac" ))
                        {
                            System.out.println("NOTE THIS WILL MAKE YOU A FULL FLEDGED EQUATION. MUST ENTER ALL VALUES!");

                            System.out.print("\nEnter a-value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double avalue = keyboard.nextDouble();
                            while (avalue <= 0)
                            {
                                System.out.print("Enter a number greater than 0 for AMPLITUDE: ");
                                avalue = keyboard.nextDouble();
                            }

                            System.out.print("Enter k-value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double kvalue = keyboard.nextDouble();
                            while (kvalue <= 0)
                            {
                                System.out.print("Please enter a value greater than 0 for the K-VALUE: ");
                                kvalue = keyboard.nextDouble();
                            }

                            System.out.print("Enter phase shift (horizontal translation left/right): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double dvalue = keyboard.nextDouble();

                            System.out.print("Enter the vertical shift (up/down): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double cvalue = keyboard.nextDouble();

                            keyboard.nextLine();

                            System.out.print("\nHas the graph been vertically reflected, A-value becomes negative, (y/n)?: ");
                            String Reflection1 = keyboard.nextLine().toLowerCase();
                            System.out.print("Has the graph been horizontally reflected, K-value becomes negative, (y/n)?:");
                            String Reflection2 = keyboard.nextLine().toLowerCase();

                            while (!Reflection1.equals("y") && !Reflection1.equals("n"))
                            {
                                System.out.print("Please enter y or n for A-VALUE: ");
                                Reflection1 = keyboard.nextLine();
                            }
                            while (!Reflection2.equals("y") && !Reflection2.equals("n"))
                            {
                                System.out.print("Please enter y or n for K-VALUE: ");
                                Reflection2 = keyboard.nextLine();
                            }
                            if (Reflection1.equals("y") && Reflection2.equals("y"))
                            {
                                double negativeAvalue = -avalue;
                                double negativeKvalue = -kvalue;

                                FullEquation1(negativeAvalue, negativeKvalue, dvalue, cvalue);
                            }
                            else if (Reflection1.equals("n") && Reflection2.equals("y"))
                            {
                                double negativeKvalue2 = -kvalue;
                                FullEquation2(avalue, negativeKvalue2, dvalue, cvalue);
                            }
                            else if (Reflection1.equals("y") && Reflection2.equals("n"))
                            {
                                double negativeAvalue2 = -avalue;
                                FullEquation3(negativeAvalue2, kvalue, dvalue, cvalue);

                            }
                            else if (Reflection1.equals("n") && Reflection2.equals("n"))
                            {
                                FullEquation4(avalue, kvalue, dvalue, cvalue);
                            }

                        }
                    }
                    else if (TrigChoice.equals("b"))
                    {
                        System.out.println("\nBelow are the values for which you can solve for: ");
                        System.out.println("aa. amplitude\nab. period\nac. Making An Equation");
                        System.out.print("Please Choose which option to solve: ");
                        String SinusoidalChoice2 = keyboard.nextLine().toLowerCase();

                        while (!SinusoidalChoice2.equals( "aa" ) && !SinusoidalChoice2.equals( "ab" ) && !SinusoidalChoice2.equals( "ac" ))
                        {
                            System.out.print("Invalid value Entered! Please enter the correct option!: ");
                            SinusoidalChoice2 = keyboard.nextLine().toLowerCase();
                        }

                        if (SinusoidalChoice2.equals("aa"))
                        {
                            System.out.print("\nEnter the maximum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double maximum3 = keyboard.nextDouble();

                            System.out.print("Enter the minimum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double minimum3 = keyboard.nextDouble();

                            if (maximum3 > minimum3)
                            {
                                AmplitudeCalculations(maximum3, minimum3);
                            }
                            while (minimum3 >= maximum3)
                            {
                                System.out.println("\nPlease Enter Valid Values!");
                                System.out.print("\nEnter the maximum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                maximum3 = keyboard.nextDouble();

                                System.out.print("Enter the minimum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                minimum3 = keyboard.nextDouble();

                                if (maximum3 > minimum3)
                                {
                                    AmplitudeCalculations(maximum3, minimum3);
                                }
                            }
                        }
                        else if (SinusoidalChoice2.equals("ab"))
                        {
                            System.out.print("\nSince you are using cosine, the graph start at the max/min. In order to find the period, the value must return back to max/min value.");

                            System.out.print("\nEnter the maximum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double maximum4 = keyboard.nextDouble();


                            System.out.print("Enter the minimum value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double minimum4 = keyboard.nextDouble();


                            System.out.print("Enter the k-value (responsible for horizontal compression and stretch): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double Kvalue2 = keyboard.nextDouble();
                            while (Kvalue2 <= 0)
                            {
                                System.out.print("Enter a value greater than 0 for K-value: ");
                                Kvalue2 = keyboard.nextDouble();
                            }

                            while (minimum4 >= maximum4)
                            {
                                System.out.println("\nPlease enter proper values! The minimum CANNOT be greater than maximum!");
                                System.out.println("However the k-value entered stays as is.");

                                System.out.print("\nEnter the maximum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                maximum4 = keyboard.nextDouble();

                                System.out.print("Enter the minimum value: ");
                                while (!keyboard.hasNextDouble())
                                {
                                    System.out.print("Enter the number without any units of measure or string value: ");
                                    keyboard.next();
                                }
                                minimum4 = keyboard.nextDouble();
                            }
                            if (maximum4 > minimum4)
                            {
                                PeriodCalculationsCosine(maximum4, minimum4, Kvalue2);
                            }
                        }
                        else if (SinusoidalChoice2.equals("ac"))
                        {
                            System.out.print("\nEnter a-value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double avalue2 = keyboard.nextDouble();
                            while (avalue2 <= 0)
                            {
                                System.out.print("Enter a number greater than 0 for AMPLITUDE: ");
                                avalue2 = keyboard.nextDouble();
                            }

                            System.out.print("Enter k-value: ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double kvalue2 = keyboard.nextDouble();
                            while (kvalue2 <= 0)
                            {
                                System.out.print("Please enter a value greater than 0 for the K-VALUE: ");
                                kvalue2 = keyboard.nextDouble();
                            }

                            System.out.print("Enter phase shift (horizontal translation left/right): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double dvalue = keyboard.nextDouble();

                            System.out.print("Enter the vertical shift (up/down): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Enter the number without any units of measure or string value: ");
                                keyboard.next();
                            }
                            double cvalue = keyboard.nextDouble();

                            keyboard.nextLine();

                            System.out.print("\nHas the graph been vertically reflected, A-value becomes negative, (y/n)?: ");
                            String Reflection1 = keyboard.nextLine().toLowerCase();
                            System.out.print("Has the graph been horizontally reflected, K-value becomes negative, (y/n)?:");
                            String Reflection2 = keyboard.nextLine().toLowerCase();

                            while (!Reflection1.equals("y") && !Reflection1.equals("n"))
                            {
                                System.out.print("Please enter y or n for A-VALUE: ");
                                Reflection1 = keyboard.nextLine();
                            }
                            while (!Reflection2.equals("y") && !Reflection2.equals("n"))
                            {
                                System.out.print("Please enter y or n for K-VALUE: ");
                                Reflection2 = keyboard.nextLine();
                            }
                            if (Reflection1.equals("y") && Reflection2.equals("y"))
                            {
                                double negativeAvalue = --avalue2;
                                double negativeKvalue = -kvalue2;

                                FullEquation1Cosine(negativeAvalue, negativeKvalue, dvalue, cvalue);
                            }
                            else if (Reflection1.equals("n") && Reflection2.equals("y"))
                            {
                                double negativeKvalue2 = -kvalue2;
                                FullEquation2Cosine(avalue2, negativeKvalue2, dvalue, cvalue);
                            }
                            else if (Reflection1.equals("y") && Reflection2.equals("n"))
                            {
                                double negativeAvalue2 = -avalue2;
                                FullEquation3Cosine(negativeAvalue2, kvalue2, dvalue, cvalue);

                            }
                            else if (Reflection1.equals("n") && Reflection2.equals("n"))
                            {
                                FullEquation4Cosine(avalue2, kvalue2, dvalue, cvalue);
                            }

                        }

                    }
                }
                else if (choice1 == 4)
                {
                    System.out.println("\nThis interface is used for calculating a non right angle triangles length/angle use sine law and cosine law.");
                    System.out.print("Please choose either of the two options (aa.sine law or ab. cosine law): ");
                    String SineCosineLawOptions = keyboard.nextLine().toLowerCase();

                    while (!SineCosineLawOptions.equals("aa") && !SineCosineLawOptions.equals("ab"))
                    {
                        System.out.print("Please enter aa or ab: ");
                        SineCosineLawOptions = keyboard.nextLine().toLowerCase();
                    }
                    if (SineCosineLawOptions.equals("aa"))
                    {
                        System.out.print("\nWhat are you trying to solve (x. angle or y. side): ");
                        String WhichtoSolve = keyboard.nextLine().toLowerCase();

                        while(!WhichtoSolve.equals("x") && !WhichtoSolve.equals("y"))
                        {
                            System.out.print("enter x or y: ");
                            WhichtoSolve = keyboard.nextLine().toLowerCase();
                        }

                        if (WhichtoSolve.equals("x"))
                        {
                            System.out.print("\n");
                            System.out.print("Enter value for an angle A (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid input. Please enter a number: ");
                                keyboard.next(); // consume the invalid input
                            }
                            double angle1 = keyboard.nextDouble();

                            System.out.print("Enter side A (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid input. Please enter a number: ");
                                keyboard.next();
                            }
                            double side1 = keyboard.nextDouble();

                            System.out.print("Enter side B (without units of measurement): ");
                            while (!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid input. Please enter a number: ");
                                keyboard.next();
                            }
                            double side2 = keyboard.nextDouble();

                            SineAngleCalculation(side1, angle1, side2);
                        }
                        else if (WhichtoSolve.equals("y"))
                        {
                            System.out.print("\n");
                            System.out.print("Enter side a: ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid input. Please enter a number: ");
                                keyboard.next();
                            }
                            double SideATwo = keyboard.nextDouble();

                            System.out.print("Enter angle A: ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid input. Please enter a number: ");
                                keyboard.next();
                            }
                            double AngleATwo = keyboard.nextDouble();

                            System.out.print("Enter angle B: ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid input. Please enter a number: ");
                                keyboard.next();
                            }
                            double AngleB = keyboard.nextDouble();

                            SineSideCalculation(SideATwo, AngleATwo, AngleB);

                        }
                    }
                    else if (SineCosineLawOptions.equals("ab"))
                    {
                        System.out.print("\nWhat are you trying to solve (x. angle or y. side): ");
                        String WhichtoSolve2 = keyboard.nextLine().toLowerCase();

                        while (!WhichtoSolve2.equals("x") && !WhichtoSolve2.equals("y"))
                        {
                            System.out.print("Please enter x or y: ");
                            WhichtoSolve2 = keyboard.nextLine();
                        }
                        if (WhichtoSolve2.equals("x"))
                        {
                            System.out.print("\n");
                            System.out.print("Enter side a (without units of measurement): ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                                keyboard.next();
                            }
                            double side1 = keyboard.nextDouble();

                            System.out.print("Enter side b (without units of measurement): ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                                keyboard.next();
                            }
                            double side2 = keyboard.nextDouble();

                            System.out.print("Enter side c (without units of measurement): ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                                keyboard.next();
                            }
                            double side3 = keyboard.nextDouble();

                            CosAngleCalculation(side1, side2, side3);
                        }
                        else if (WhichtoSolve2.equals("y"))
                        {
                            System.out.print("\n");
                            System.out.print("Enter side a (without units of measurement): ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                                keyboard.next();
                            }
                            double side1 = keyboard.nextDouble();

                            System.out.print("Enter side b (without units of measurement): ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                                keyboard.next();
                            }
                            double side2 = keyboard.nextDouble();

                            System.out.print("Enter an angle (without units of measurement): ");
                            while(!keyboard.hasNextDouble())
                            {
                                System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                                keyboard.next();
                            }
                            double angle = keyboard.nextDouble();

                            CosineSideLengthCalculation(side1,side2,angle);
                        }
                    }
                }
            }
        }
        if (YorN.equals("n"))
        {
            System.out.println("Thank you for using the code!");
        }
    }

    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in); //Importing teh Scanner class into main method so that I can use it to ask the user what values they would liek to enter//
        double choice1;

        System.out.println("Welcome to the Trigonometry Calculator! You have 4 option to choose what to calculate below:");
        System.out.println("1. Pythagorean Theorem\n2. Primary Trigonometric Ratios\n3. Calculations for graphing sine/cosine\n4. Sine and Cosine Law");

        System.out.print("Please enter the number of which option you choosing: "); //Asking a user to choose one of the options//
        while (!keyboard.hasNextDouble()) //When the above statement DOES NOT have only a double value it runs the following loop//
        {
            System.out.print("Invalid input. Please enter a number (1-4): "); //Asks the user to input a correct value//
            keyboard.next(); //consumes the following data inputted by the user//
        }
        choice1 = keyboard.nextDouble(); //the value inputted when it only has a double value is assigned to the choice1 local variable//

        while (choice1 != 1 && choice1 != 2 && choice1 != 3 && choice1 != 4) //When the number is not equal to 1, 2, 3, or 4. It runs the following while loop//
        {
            System.out.print("Invalid Input. Please enter (1-4): "); //Asks the user to enter a number between 1-4//
            while (!keyboard.hasNextDouble()) //When the above statement DOES NOT have only a double value it runs the following loop//
            {
                System.out.print("Invalid input. Please enter a number (1-4): "); //Asks the user to input a correct value//
                keyboard.next(); //consumes the following data inputted by the user//
            }
            choice1 = keyboard.nextDouble(); //the value inputted when it only has a double value is assigned to the choice1 local variable//
        }

        keyboard.nextLine(); //adding a keyboard.nextLine() because I am switching from a double to a string and if not added it will cause a logical error and the statments will print weirdly.//

        if (choice1 == 1)
        {
            String WhichSideToFind; //creates a String variable named "WhichSideToFind"//
            System.out.println("\nWelcome to the Pythagorean Theorem interface! Please see the options for which you want to solve below: ");//Welcomes the User to the Pythagorean Theorem interface and gives them teh options for which they can solve for//
            System.out.println("a. base\nb. height\nc. hypotenuse");//List of options printed in the terminal//

            System.out.print("Please enter the letter option for which you want to solve for: "); //Asks the user to enter which letter/option they would like to solve for//
            WhichSideToFind = keyboard.nextLine().toLowerCase(); //Assigns the input above to the WhichSidetoFind variable and automatically makes it lower case to ensure that uppercase values of y or n can be accepted as well//

            while (!WhichSideToFind.equals("a") && !WhichSideToFind.equals("b") && !WhichSideToFind.equals("c")) //If the input is not a, b, or c it runs the while loop//
            {
                System.out.print("Invalid value Entered! Please enter the correct option!: "); //Says that they have entered an invalid option and asks the user to enter it again.//
                WhichSideToFind = keyboard.nextLine().toLowerCase(); //Makes the WhichSidetoFind a local variable (meaning it can only be accessed inside if,while, and other loop statements). Automatically sets the input to lowercase as well//
            }

            if (WhichSideToFind.equals("a")) //If teh input is equal to "a" the following code will print//
            {
                double PTheight;
                double PThypotenuse;

                System.out.print("\nEnter the height side length (without unit of measurement): "); //Asks the user to enter the height side length without units of measurement//
                while (!keyboard.hasNextDouble())//When the above statement DOES NOT have only a double value it runs the following loop//
                {
                    System.out.print("Enter the number without any units of measure or string value: ");//Asks the user to input a correct value//
                    keyboard.next(); //consumes the following data inputted by the user//
                }
                PTheight = keyboard.nextDouble(); //the value inputted when it only has a double value is assigned to the PTheight local variable//
                while(PTheight <= 0) //While th height is less than 0 it prints the following//
                {
                    System.out.print("Please enter a number greater than 0 for the HEIGHT: "); //Asks the user to enter a number greater than 0
                    PTheight = keyboard.nextDouble(); //Any value inputted will be assigned to the PTHeight variable//
                }

                System.out.print("Enter the hypotenuse side length (without unit of measurement): "); //Asks to enter the side ;ength of teh hypotenuse without units of measurement//
                while (!keyboard.hasNextDouble())
                {
                    System.out.print("Enter a valid number for the HYPOTENUSE: ");
                    keyboard.next();
                }
                PThypotenuse = keyboard.nextDouble(); //Assigns any value entered to teh prompt above to the PThypotenuse variable//
                while(PThypotenuse <= 0)
                {
                    System.out.print("Please enter a number greater than 0 for the HYPOTENUSE: ");
                    PThypotenuse = keyboard.nextDouble();
                }

                if (PThypotenuse > PTheight)
                {
                    PTbasecalculation(PThypotenuse, PTheight);
                }
                while (PThypotenuse <= PTheight)
                {
                    System.out.println("Please Enter a valid value! The hypotenuse is the longest side!");
                    System.out.print("\nEnter the height side length (without unit of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    PTheight = keyboard.nextDouble();
                    System.out.print("Enter the hypotenuse side length (without unit of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    PThypotenuse = keyboard.nextDouble();

                    if (PThypotenuse > PTheight) //If the hypotenuse length is greater than the height length ti prints the following//
                    {
                        PTbasecalculation(PThypotenuse, PTheight); //Calls the PTbasecalculation method and send the values inputted by the user assigned to variables PThypotenuse and PTheight//
                    }
                }
            }

            else if (WhichSideToFind.equals("b"))
            {
                double PTBase;
                double PTHypotenuse2;

                System.out.print("\nEnter the base side length (without the unit of measurement): ");
                while (!keyboard.hasNextDouble())
                {
                    System.out.print("Enter the number without any units of measure or string value: ");
                    keyboard.next();
                }
                PTBase = keyboard.nextDouble();
                while(PTBase <= 0)
                {
                    System.out.print("Please enter a number greater than 0 for the BASE: ");
                    PTBase = keyboard.nextDouble();
                }

                System.out.print("Enter the hypotenuse side length (without the unit of measurement): ");
                while (!keyboard.hasNextDouble())
                {
                    System.out.print("Enter the number without any units of measure or string value: ");
                    keyboard.next();
                }
                PTHypotenuse2 = keyboard.nextDouble();
                while (PTHypotenuse2 <= 0)
                {
                    System.out.print("Please enter a number greater than 0 for the HYPOTENUSE: ");
                    PTHypotenuse2 = keyboard.nextDouble();
                }

                if (PTHypotenuse2 > PTBase)
                {
                    PTheightcalculation(PTHypotenuse2,PTBase);
                }
                while (PTHypotenuse2 <= PTBase)
                {
                    System.out.println("\nPlease enter a valid value! The hypotenuse is the longest side!");
                    System.out.print("\nEnter the base side length (without the unit of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    PTBase = keyboard.nextDouble();
                    System.out.print("Enter the hypotenuse side length (without the unit of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    PTHypotenuse2 = keyboard.nextDouble();

                    if (PTHypotenuse2 > PTBase)
                    {
                        PTheightcalculation(PTHypotenuse2,PTBase);
                    }

                }

            }

            else if (WhichSideToFind.equals("c"))
            {
                double PTBase2;
                double PtHeight2;

                System.out.print("\nEnter the base side length (without unit of measurement): ");
                while (!keyboard.hasNextDouble())
                {
                    System.out.print("Enter the number without any units of measure or string value: ");
                    keyboard.next();
                }
                PTBase2 = keyboard.nextDouble();
                while (PTBase2 <= 0)
                {
                    System.out.print("Please enter a value greater than 0 for BASE: ");
                    PTBase2 = keyboard.nextDouble();
                }

                System.out.print("Enter the height side length (without unit of measurement): ");
                while (!keyboard.hasNextDouble())
                {
                    System.out.print("Enter the number without any units of measure or string value: ");
                    keyboard.next();
                }
                PtHeight2 = keyboard.nextDouble();
                while (PtHeight2 <= 0)
                {
                    System.out.print("Please enter a value greater than 0 for Height: ");
                    PtHeight2 = keyboard.nextDouble();
                }

                PThypotenusecalculation(PTBase2, PtHeight2);
            }

        }
        else if (choice1 == 2)
        {
            String WhichSideToFind2;
            System.out.println("\nWelcome to the Primary Trigonometric Interface! Please see the options for which you want to solve below");
            System.out.println("a. hypotenuse/base\nb. hypotenuse/height");

            System.out.print("Please enter the letter option for which you want to solve for: ");
            WhichSideToFind2 = keyboard.nextLine().toLowerCase();


            while (!WhichSideToFind2.equals("a") && !WhichSideToFind2.equals("b"))
            {
                System.out.print("Please enter the correct letter!: ");
                WhichSideToFind2 = keyboard.nextLine().toLowerCase();
            }

            if (WhichSideToFind2.equals("a"))
            {
                String PrimaryTrigRatio1;

                System.out.println("\nHere are the options for primary trigonometric ratio:\naa. sine\nab. cosine\nac. tangent");

                System.out.print("Please enter the letter option for the ratio you want to calculate with: ");
                PrimaryTrigRatio1 = keyboard.nextLine().toLowerCase();

                while (!PrimaryTrigRatio1.equals("aa") && !PrimaryTrigRatio1.equals("ab") && !PrimaryTrigRatio1.equals("ac"))
                {
                    System.out.println("\nThe letters valid for entry are aa, ab, or ac");
                    System.out.print("Enter the letter/letters of which option you would like to enter: ");
                    PrimaryTrigRatio1 = keyboard.nextLine().toLowerCase();
                }

                if (PrimaryTrigRatio1.equals("aa"))
                {
                    System.out.println("\nThe focus angle has been set to HYPOTENUSE/BASE and don't forget...sine = opp./hyp.");
                    double sineheightlength;
                    double sinehypotenuselength;

                    System.out.print("Enter the height side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    sineheightlength = keyboard.nextDouble();
                    while(sineheightlength <= 0)
                    {
                        System.out.print("Enter a value greater than 0 for the height: ");
                        sineheightlength = keyboard.nextDouble();
                    }

                    System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    sinehypotenuselength = keyboard.nextDouble();

                    if (sinehypotenuselength > sineheightlength)
                    {
                        SineHypotenuseBase1(sineheightlength,sinehypotenuselength);
                    }
                    while (sinehypotenuselength <= sineheightlength)
                    {
                        System.out.println("\nPlease enter a valid value! Hypotenuse is the longest side!");
                        System.out.print("Enter the height side length (without units of measurement): ");
                        sineheightlength = keyboard.nextDouble();
                        System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                        sinehypotenuselength = keyboard.nextDouble();

                        if (sinehypotenuselength > sineheightlength)
                        {
                            SineHypotenuseBase1(sineheightlength,sinehypotenuselength);
                        }
                    }

                }
                else if (PrimaryTrigRatio1.equals("ab"))
                {
                    System.out.println("\nThe focus angle has been set to HYPOTENUSE/BASE and don't forget...cos = adj./hyp.");
                    double sinebaselength;
                    double sinehypotneuselength2;

                    System.out.print("Enter the base side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    sinebaselength = keyboard.nextDouble();
                    while (sinebaselength <= 0)
                    {
                        System.out.print("Enter a value greater than 0 for the BASE: ");
                        sinebaselength = keyboard.nextDouble();
                    }

                    System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    sinehypotneuselength2 = keyboard.nextDouble();

                    if (sinehypotneuselength2 > sinebaselength)
                    {
                        CosineHypotenuseBase2(sinebaselength, sinehypotneuselength2);
                    }
                    while (sinehypotneuselength2 <= sinebaselength)
                    {
                        System.out.println("\nPlease enter a valid value! The hypotenuse is the longest side!");

                        System.out.print("Enter the base side length (without units of measurement): ");
                        sinebaselength = keyboard.nextDouble();
                        System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                        sinehypotneuselength2 = keyboard.nextDouble();

                        if (sinehypotneuselength2 > sinebaselength)
                        {
                            CosineHypotenuseBase2(sinebaselength, sinehypotneuselength2);
                        }
                    }


                }
                else if (PrimaryTrigRatio1.equals("ac"))
                {
                    System.out.println("\nThe focus angle has been set to HYPOTENUSE/BASE and don't forget... tan = opp./adj.");
                    double tangentadjacent;
                    double tangentopposite;

                    System.out.print("Enter the height side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    tangentopposite = keyboard.nextDouble();
                    while (tangentopposite <= 0)
                    {
                        System.out.print("Enter a number greater than 0 for the HEIGHT: ");
                        tangentopposite = keyboard.nextDouble();
                    }

                    System.out.print("Enter the base side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    tangentadjacent = keyboard.nextDouble();
                    while (tangentadjacent <= 0)
                    {
                        System.out.print("Enter a number greater than 0 for BASE: ");
                        tangentadjacent = keyboard.nextDouble();
                    }

                    TangentHypotenuseBase3(tangentopposite, tangentadjacent);
                }
            }
            else if (WhichSideToFind2.equals("b"))
            {
                System.out.println("\nHere are the options for primary trigonometric ratio:\naa. sine\nab. cosine\nac. tangent");
                System.out.print("Enter the letter/letters of which option you would like to enter: ");
                String PrimaryTrigRatio2 = keyboard.nextLine().toLowerCase();

                while (!PrimaryTrigRatio2.equals("aa") && !PrimaryTrigRatio2.equals("ab") && !PrimaryTrigRatio2.equals("ac"))
                {
                    System.out.println("\nNot a valid value!");
                    System.out.print("Enter the letter/letters of which option you would like to enter: ");
                    PrimaryTrigRatio2 = keyboard.nextLine().toLowerCase();
                }


                if (PrimaryTrigRatio2.equals("aa"))
                {
                    System.out.println("\nThe focus angle has been set to HYPOTENUSE/HEIGHT and don't forget...sin = opp. / hyp.");

                    System.out.print("Enter the base side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double SineHypotenuseHeightBase = keyboard.nextDouble();
                    while(SineHypotenuseHeightBase <= 0)
                    {
                        System.out.print("Enter a number greater than 0 for the BASE: ");
                        SineHypotenuseHeightBase = keyboard.nextDouble();
                    }

                    System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                    double SineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                    if (SineHypotenuseHeightHypotenuse > SineHypotenuseHeightBase)
                    {
                        SineHypotenuseHeight1(SineHypotenuseHeightBase, SineHypotenuseHeightHypotenuse);
                    }
                    while (SineHypotenuseHeightHypotenuse <= SineHypotenuseHeightBase)
                    {
                        System.out.println("\nPlease enter a valid value! Hypotenuse is the longest side on the triangle!");
                        System.out.print("Enter the base side length (without units of measurement): ");
                        SineHypotenuseHeightBase = keyboard.nextDouble();
                        System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                        SineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                        if (SineHypotenuseHeightHypotenuse > SineHypotenuseHeightBase)
                        {
                            SineHypotenuseHeight1(SineHypotenuseHeightBase, SineHypotenuseHeightHypotenuse);
                        }
                    }
                }
                else if (PrimaryTrigRatio2.equals("ab"))
                {
                    System.out.println("\nThe focus angle has been set to HYPOTENUSE/HEIGHT..don't forget cos = adj. / hyp.");
                    System.out.print("Enter the base side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double CosineHypotenuseHeightHeight = keyboard.nextDouble();
                    while (CosineHypotenuseHeightHeight <= 0)
                    {
                        System.out.print("Please enter a number greater than 0 for HEIGHT: ");
                        CosineHypotenuseHeightHeight = keyboard.nextDouble();
                    }

                    System.out.print("Enter the hypotenuse side length (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double CosineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                    //--------------------Method Calls---------------------------//
                    if (CosineHypotenuseHeightHypotenuse > CosineHypotenuseHeightHeight)
                    {
                        CosineHypotenuseHeight1(CosineHypotenuseHeightHeight, CosineHypotenuseHeightHypotenuse);
                    }

                    while (CosineHypotenuseHeightHypotenuse <= CosineHypotenuseHeightHeight)
                    {
                        System.out.println("\nPlease enter valid values! Hypotenuse is the longest side on the triangle!");
                        System.out.print("Enter the base side length (without units of measurement): ");
                        CosineHypotenuseHeightHeight = keyboard.nextDouble();
                        System.out.print("Enter the base side length (without units of measurement): ");
                        CosineHypotenuseHeightHypotenuse = keyboard.nextDouble();

                        if (CosineHypotenuseHeightHypotenuse > CosineHypotenuseHeightHeight)
                        {
                            CosineHypotenuseHeight1(CosineHypotenuseHeightHeight, CosineHypotenuseHeightHypotenuse);
                        }
                    }

                }
                else if (PrimaryTrigRatio2.equals("ac"))
                {
                    System.out.println("\nThe focus angle has been set to HYPOTENUSE/HEIGHT..don't forget tan. = opp. / adj.");
                    System.out.print("Enter the base side length (without units of measure): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double TangentBaseSideLengthHypBase = keyboard.nextDouble();
                    while (TangentBaseSideLengthHypBase <= 0)
                    {
                        System.out.print("Enter a value greater than 0 for BASE: ");
                        TangentBaseSideLengthHypBase = keyboard.nextDouble();
                    }


                    System.out.print("Enter the height side length (without units of measure): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double TangentBaseHeightLengthHypHeight = keyboard.nextDouble();
                    while (TangentBaseHeightLengthHypHeight <= 0)
                    {
                        System.out.print("Enter a value greater than 0 for HEIGHT: ");
                        TangentBaseHeightLengthHypHeight = keyboard.nextDouble();
                    }

                    TangentHypotenuseHeight(TangentBaseSideLengthHypBase, TangentBaseHeightLengthHypHeight);
                }

            }

        }
        else if (choice1 == 3)
        {
            System.out.println("\nThis interface is used for the graphing calculation values of sine and cosine!");
            System.out.print("Please choose which trig ratio you will use (a. sine or b. cosine): ");
            String TrigChoice = keyboard.nextLine().toLowerCase();

            while(!TrigChoice.equals("a") && !TrigChoice.equals("b"))
            {
                System.out.print("Please enter a valid letter!: ");
                TrigChoice = keyboard.nextLine().toLowerCase();
            }

            if (TrigChoice.equals("a"))
            {
                System.out.println("\nBelow are the values for which you can solve for: ");
                System.out.println("aa. amplitude\nab. period\nac. Making an equation");
                System.out.print("Please Choose which option to solve: ");
                String SinusoidalChoice = keyboard.nextLine().toLowerCase();

                while (!SinusoidalChoice.equals( "aa" ) && !SinusoidalChoice.equals( "ab" ) && !SinusoidalChoice.equals( "ac" ))
                {
                    System.out.print("Invalid value Entered! Please enter the correct option!: ");
                    SinusoidalChoice = keyboard.nextLine().toLowerCase();
                }

                if (SinusoidalChoice.equals( "aa" ))
                {
                    System.out.print("\nEnter the maximum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double maximum = keyboard.nextDouble();
                    System.out.print("Enter the minimum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double minimum = keyboard.nextDouble();

                    if (maximum > minimum)
                    {
                        AmplitudeCalculations(maximum, minimum);
                    }
                    while (minimum >= maximum)
                    {
                        System.out.println("\nPlease Enter Valid Values!");
                        System.out.print("\nEnter the maximum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        maximum = keyboard.nextDouble();

                        System.out.print("Enter the minimum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        minimum = keyboard.nextDouble();

                        if (maximum > minimum)
                        {
                            AmplitudeCalculations(maximum, minimum);
                        }
                    }
                }
                else if (SinusoidalChoice.equals( "ab" ))
                {
                    System.out.print("\nSince you are using sine, the graph start at the EOA. In order to find the period, it must start at the EOA and one cycle is when it return to the value the same direction it goes.");

                    System.out.print("\nEnter the maximum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double maximum2 = keyboard.nextDouble();

                    System.out.print("Enter the minimum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double minimum2 = keyboard.nextDouble();

                    System.out.print("Enter the k-value (responsible for horizontal compression and stretch): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double Kvalue = keyboard.nextDouble();
                    while (Kvalue <= 0)
                    {
                        System.out.print("Please enter a value greater than 0 for k-value: ");
                        Kvalue = keyboard.nextDouble();
                    }

                    while (minimum2 >= maximum2)
                    {
                        System.out.println("\nPlease enter proper values! The minimum CANNOT be greater than maximum!");
                        System.out.println("However the k-value entered stays as is.");

                        System.out.print("Enter the maximum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        maximum2 = keyboard.nextDouble();

                        System.out.print("Enter the minimum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        minimum2 = keyboard.nextDouble();
                    }
                    if (maximum2 > minimum2)
                    {
                        PeriodCalculations(maximum2, minimum2, Kvalue);
                    }
                }

                else if (SinusoidalChoice.equals( "ac" ))
                {
                    System.out.println("NOTE THIS WILL MAKE YOU A FULL FLEDGED EQUATION. MUST ENTER ALL VALUES!");

                    System.out.print("\nEnter a-value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double avalue = keyboard.nextDouble();
                    while (avalue <= 0)
                    {
                        System.out.print("Enter a number greater than 0 for AMPLITUDE: ");
                        avalue = keyboard.nextDouble();
                    }

                    System.out.print("Enter k-value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double kvalue = keyboard.nextDouble();
                    while (kvalue <= 0)
                    {
                        System.out.print("Please enter a value greater than 0 for the K-VALUE: ");
                        kvalue = keyboard.nextDouble();
                    }

                    System.out.print("Enter phase shift (horizontal translation left/right): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double dvalue = keyboard.nextDouble();

                    System.out.print("Enter the vertical shift (up/down): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double cvalue = keyboard.nextDouble();

                    keyboard.nextLine();

                    System.out.print("\nHas the graph been vertically reflected, A-value becomes negative, (y/n)?: ");
                    String Reflection1 = keyboard.nextLine().toLowerCase();
                    System.out.print("Has the graph been horizontally reflected, K-value becomes negative, (y/n)?:");
                    String Reflection2 = keyboard.nextLine().toLowerCase();

                    while (!Reflection1.equals("y") && !Reflection1.equals("n"))
                    {
                        System.out.print("Please enter y or n for A-VALUE: ");
                        Reflection1 = keyboard.nextLine().toLowerCase();
                    }
                    while (!Reflection2.equals("y") && !Reflection2.equals("n"))
                    {
                        System.out.print("Please enter y or n for K-VALUE: ");
                        Reflection2 = keyboard.nextLine().toLowerCase();
                    }
                    if (Reflection1.equals("y") && Reflection2.equals("y"))
                    {
                        double negativeAvalue = -avalue;
                        double negativeKvalue = -kvalue;

                        FullEquation1(negativeAvalue, negativeKvalue, dvalue, cvalue);
                    }
                    else if (Reflection1.equals("n") && Reflection2.equals("y"))
                    {
                        double negativeKvalue2 = -kvalue;
                        FullEquation2(avalue, negativeKvalue2, dvalue, cvalue);
                    }
                    else if (Reflection1.equals("y") && Reflection2.equals("n"))
                    {
                        double negativeAvalue2 = -avalue;
                        FullEquation3(negativeAvalue2, kvalue, dvalue, cvalue);

                    }
                    else if (Reflection1.equals("n") && Reflection2.equals("n"))
                    {
                        FullEquation4(avalue, kvalue, dvalue, cvalue);
                    }

                }
            }
            else if (TrigChoice.equals("b"))
            {
                System.out.println("\nBelow are the values for which you can solve for: ");
                System.out.println("aa. amplitude\nab. period\nac. Making An Equation");
                System.out.print("Please Choose which option to solve: ");
                String SinusoidalChoice2 = keyboard.nextLine().toLowerCase();

                while (!SinusoidalChoice2.equals( "aa" ) && !SinusoidalChoice2.equals( "ab" ) && !SinusoidalChoice2.equals( "ac" ))
                {
                    System.out.print("Invalid value Entered! Please enter the correct option!: ");
                    SinusoidalChoice2 = keyboard.nextLine().toLowerCase();
                }

                if (SinusoidalChoice2.equals("aa"))
                {
                    System.out.print("\nEnter the maximum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double maximum3 = keyboard.nextDouble();

                    System.out.print("Enter the minimum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double minimum3 = keyboard.nextDouble();

                    if (maximum3 > minimum3)
                    {
                        AmplitudeCalculations(maximum3, minimum3);
                    }
                    while (minimum3 >= maximum3)
                    {
                        System.out.println("\nPlease Enter Valid Values!");
                        System.out.print("\nEnter the maximum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        maximum3 = keyboard.nextDouble();

                        System.out.print("Enter the minimum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        minimum3 = keyboard.nextDouble();

                        if (maximum3 > minimum3)
                        {
                            AmplitudeCalculations(maximum3, minimum3);
                        }
                    }
                }
                else if (SinusoidalChoice2.equals("ab"))
                {
                    System.out.print("\nSince you are using cosine, the graph start at the max/min. In order to find the period, the value must return back to max/min value.");

                    System.out.print("\nEnter the maximum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double maximum4 = keyboard.nextDouble();


                    System.out.print("Enter the minimum value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double minimum4 = keyboard.nextDouble();


                    System.out.print("Enter the k-value (responsible for horizontal compression and stretch): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double Kvalue2 = keyboard.nextDouble();
                    while (Kvalue2 <= 0)
                    {
                        System.out.print("Enter a value greater than 0 for K-value: ");
                        Kvalue2 = keyboard.nextDouble();
                    }

                    while (minimum4 >= maximum4)
                    {
                        System.out.println("\nPlease enter proper values! The minimum CANNOT be greater than maximum!");
                        System.out.println("However the k-value entered stays as is.");

                        System.out.print("\nEnter the maximum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        maximum4 = keyboard.nextDouble();

                        System.out.print("Enter the minimum value: ");
                        while (!keyboard.hasNextDouble())
                        {
                            System.out.print("Enter the number without any units of measure or string value: ");
                            keyboard.next();
                        }
                        minimum4 = keyboard.nextDouble();
                    }
                    if (maximum4 > minimum4)
                    {
                        PeriodCalculationsCosine(maximum4, minimum4, Kvalue2);
                    }
                }
                else if (SinusoidalChoice2.equals("ac"))
                {
                    System.out.print("\nEnter a-value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double avalue2 = keyboard.nextDouble();
                    while (avalue2 <= 0)
                    {
                        System.out.print("Enter a number greater than 0 for AMPLITUDE: ");
                        avalue2 = keyboard.nextDouble();
                    }

                    System.out.print("Enter k-value: ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double kvalue2 = keyboard.nextDouble();
                    while (kvalue2 <= 0)
                    {
                        System.out.print("Please enter a value greater than 0 for the K-VALUE: ");
                        kvalue2 = keyboard.nextDouble();
                    }

                    System.out.print("Enter phase shift (horizontal translation left/right): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double dvalue = keyboard.nextDouble();

                    System.out.print("Enter the vertical shift (up/down): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Enter the number without any units of measure or string value: ");
                        keyboard.next();
                    }
                    double cvalue = keyboard.nextDouble();

                    keyboard.nextLine();

                    System.out.print("\nHas the graph been vertically reflected, A-value becomes negative, (y/n)?: ");
                    String Reflection1 = keyboard.nextLine().toLowerCase();
                    System.out.print("Has the graph been horizontally reflected, K-value becomes negative, (y/n)?:");
                    String Reflection2 = keyboard.nextLine().toLowerCase();

                    while (!Reflection1.equals("y") && !Reflection1.equals("n"))
                    {
                        System.out.print("Please enter y or n for A-VALUE: ");
                        Reflection1 = keyboard.nextLine().toLowerCase();
                    }
                    while (!Reflection2.equals("y") && !Reflection2.equals("n"))
                    {
                        System.out.print("Please enter y or n for K-VALUE: ");
                        Reflection2 = keyboard.nextLine().toLowerCase();
                    }
                    if (Reflection1.equals("y") && Reflection2.equals("y"))
                    {
                        double negativeAvalue = --avalue2;
                        double negativeKvalue = -kvalue2;

                        FullEquation1Cosine(negativeAvalue, negativeKvalue, dvalue, cvalue);
                    }
                    else if (Reflection1.equals("n") && Reflection2.equals("y"))
                    {
                        double negativeKvalue2 = -kvalue2;
                        FullEquation2Cosine(avalue2, negativeKvalue2, dvalue, cvalue);
                    }
                    else if (Reflection1.equals("y") && Reflection2.equals("n"))
                    {
                        double negativeAvalue2 = -avalue2;
                        FullEquation3Cosine(negativeAvalue2, kvalue2, dvalue, cvalue);

                    }
                    else if (Reflection1.equals("n") && Reflection2.equals("n"))
                    {
                        FullEquation4Cosine(avalue2, kvalue2, dvalue, cvalue);
                    }

                }

            }
        }
        else if (choice1 == 4)
        {
            System.out.println("\nThis interface is used for calculating a non right angle triangles length/angle use sine law and cosine law.");
            System.out.print("Please choose either of the two options (aa.sine law or ab. cosine law): ");
            String SineCosineLawOptions = keyboard.nextLine().toLowerCase();

            while (!SineCosineLawOptions.equals("aa") && !SineCosineLawOptions.equals("ab"))
            {
                System.out.print("Please enter aa or ab: ");
                SineCosineLawOptions = keyboard.nextLine().toLowerCase();
            }
            if (SineCosineLawOptions.equals("aa"))
            {
                System.out.print("\nWhat are you trying to solve (x. angle or y. side): ");
                String WhichtoSolve = keyboard.nextLine().toLowerCase();

                while(!WhichtoSolve.equals("x") && !WhichtoSolve.equals("y"))
                {
                    System.out.print("enter x or y: ");
                    WhichtoSolve = keyboard.nextLine().toLowerCase();
                }

                if (WhichtoSolve.equals("x"))
                {
                    System.out.print("\n");
                    System.out.print("Enter value for an angle A (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number: ");
                        keyboard.next(); // consume the invalid input
                    }
                    double angle1 = keyboard.nextDouble();

                    System.out.print("Enter side A (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number: ");
                        keyboard.next();
                    }
                    double side1 = keyboard.nextDouble();

                    System.out.print("Enter side B (without units of measurement): ");
                    while (!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number: ");
                        keyboard.next();
                    }
                    double side2 = keyboard.nextDouble();

                    SineAngleCalculation(side1, angle1, side2);
                }
                else if (WhichtoSolve.equals("y"))
                {
                    System.out.print("\n");
                    System.out.print("Enter side a: ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number: ");
                        keyboard.next();
                    }
                    double SideATwo = keyboard.nextDouble();

                    System.out.print("Enter angle A: ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number: ");
                        keyboard.next();
                    }
                    double AngleATwo = keyboard.nextDouble();

                    System.out.print("Enter angle B: ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid input. Please enter a number: ");
                        keyboard.next();
                    }
                    double AngleB = keyboard.nextDouble();

                    SineSideCalculation(SideATwo, AngleATwo, AngleB);

                }
            }
            else if (SineCosineLawOptions.equals("ab"))
            {
                System.out.print("\nWhat are you trying to solve (x. angle or y. side): ");
                String WhichtoSolve2 = keyboard.nextLine().toLowerCase();

                while (!WhichtoSolve2.equals("x") && !WhichtoSolve2.equals("y"))
                {
                    System.out.print("Please enter x or y: ");
                    WhichtoSolve2 = keyboard.nextLine().toLowerCase();
                }
                if (WhichtoSolve2.equals("x"))
                {
                    System.out.print("\n");
                    System.out.print("Enter side a (without units of measurement): ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                        keyboard.next();
                    }
                    double side1 = keyboard.nextDouble();

                    System.out.print("Enter side b (without units of measurement): ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                        keyboard.next();
                    }
                    double side2 = keyboard.nextDouble();

                    System.out.print("Enter side c (without units of measurement): ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                        keyboard.next();
                    }
                    double side3 = keyboard.nextDouble();

                    CosAngleCalculation(side1, side2, side3);
                }
                else if (WhichtoSolve2.equals("y"))
                {
                    System.out.print("\n");
                    System.out.print("Enter side a (without units of measurement): ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                        keyboard.next();
                    }
                    double side1 = keyboard.nextDouble();

                    System.out.print("Enter side b (without units of measurement): ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                        keyboard.next();
                    }
                    double side2 = keyboard.nextDouble();

                    System.out.print("Enter an angle (without units of measurement): ");
                    while(!keyboard.hasNextDouble())
                    {
                        System.out.print("Invalid value. Enter without units of measurement / any letters: ");
                        keyboard.next();
                    }
                    double angle = keyboard.nextDouble();

                    CosineSideLengthCalculation(side1,side2,angle);
                }
            }
        }
    }
}
