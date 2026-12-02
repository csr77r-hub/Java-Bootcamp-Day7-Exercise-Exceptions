//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
    input.useLocale(Locale.US);
    try {
        System.out.println("1-..............................................");
        System.out.print("Enter first number:");
        int num1 = input.nextInt();
        System.out.print("Enter second number:");
        int num2 = input.nextInt();
        int sum = num1 + num2,
                mult = num1 * num2,
                sub = num1 - num2,
                div = num1 / num2,
                mod = num1 % num2;
        System.out.println(num1 + " + " + num2 + " = " + sum
                + "\n" + num1 + " - " + num2 + " = " + sub
                + "\n" + num1 + " * " + num2 + " = " + mult
                + "\n" + num1 + " / " + num2 + " = " + div
                + "\n" + num1 + " mod " + num2 + " = " + mod);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (ArithmeticException e) {
        System.out.println("Cannot divide by zero.");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q1.");
    }

    try {
        System.out.println("2-..............................................");
        System.out.print("Enter number of mult= ");
        int num = input.nextInt();
        int count1 = 1;
        while (count1 <= 10) {
            int mult1 = count1 * num;
            System.out.println(count1 + " * " + num + " = " + mult1);
            count1++;
        }
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q2.");
    }

    try {
        System.out.println("3-..............................................");
        System.out.print("Enter number of radius:");
        double radius = input.nextDouble();
        checkRadius(radius);
        double pi = 3.142;
        double perimeter = 2 * pi * radius;
        double area = pi * radius * radius;
        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q3.");
    }

    try {
        System.out.println("4-..............................................");
        System.out.println("Enter the count of numbers: = ");
        int count2 = input.nextInt();
        checkCount2(count2);
        double avg = 1, sum1 = 0;

        for (int num16 = 0; num16 < count2; num16++) {
            System.out.println("Enter an integer: ");
            int integerNum = input.nextInt();
            sum1 += integerNum;
        }
        System.out.println("The average is: " + sum1 / count2);

    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q4.");
    }


    try {
        System.out.println("5-..............................................");
        for (int conunt3 = 1; conunt3 <= 3; conunt3++) {
            System.out.print("Input the first number: ");
            int num1 = input.nextInt();
            System.out.print("Input the second number: ");
            int num2 = input.nextInt();
            System.out.print("Input the third number: ");
            int num3 = input.nextInt();

            boolean result = (num1 + num2 == num3);
            System.out.println("The result is: " + result);
        }
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q5.");
    }

    try {
        System.out.println("6-..............................................");
        System.out.print("Input a word (dsaf):");
        String word1 = input.nextLine();
        String word = input.nextLine();
        String reverseWord = "";
        int count3 = word.length() - 1;
        while (count3 >= 0) {
            reverseWord += word.charAt(count3);
            count3--;
        }
        System.out.println("Reverse word: " + reverseWord);
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q6.");
    }

    try {
        System.out.println("7-..............................................");
        int count5 = 0;
        while (count5 <= 5) {
            System.out.print("Enter a number:");
            int num6 = input.nextInt();
            if (num6 % 2 == 0) {
                System.out.println("The number is Even");
            } else {
                System.out.println("The number is Odd");
            }
            count5++;
        }
    } catch (InputMismatchException e) {
        System.out.println("Is wrong enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q7.");
    }

    try {
        System.out.println("8-..............................................");
        System.out.print(" Enter temperature in Centigrade: ");
        double num7 = input.nextDouble();
        double fahrenheit = (num7 * 1.8) + 32.0;
        System.out.println(" Temperature in Fahrenheit is: " + fahrenheit);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q8.");
    }

    try {
        System.out.println("9-..............................................");
        System.out.print("Input a string: Java Bootcamp : ");
        String word3 = input.nextLine();
        String word2 = input.nextLine();
        System.out.println("Input a number: ");
        int num18 = input.nextInt();
        System.out.println("Char is: " + word2.charAt(num18));
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (StringIndexOutOfBoundsException e) {
        System.out.println("Index out of bound.");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q9.");
    }

    try {
        System.out.println("10-..............................................");
        System.out.print("Enter Width: ");
        double width = input.nextDouble();
        System.out.print("Enter Height :");
        double height = input.nextDouble();
        checkWidthHeight(width, height);
        double areas = width * height;
        double perimeters = 2 * (width + height);
        System.out.println("Perimeter is = " + "2*(" + width + "+" + height + ") = " + perimeters);
        System.out.println("Area is = " + width + "*" + height + "= " + areas);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q10.");
    }

    try {
        System.out.println("11-..............................................");
        System.out.print("Input the first number :");
        int number1 = input.nextInt();
        System.out.print("Input the second number:");
        int number2 = input.nextInt();
        if (number1 == number2) {
            System.out.print(number1 + " == " + number2);
        }
        if (number1 != number2) {
            System.out.println(number1 + " != " + number2);
        }
        if (number1 > number2) {
            System.out.println(number1 + " > " + number2);
        }
        if (number1 < number2) {
            System.out.println(number1 + " < " + number2);
        }
        if (number1 >= number2) {
            System.out.println(number1 + " >= " + number2);
        }
        if (number1 <= number2) {
            System.out.println(number1 + " <= " + number2);
        }
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q11.");
    }

    try {
        System.out.println("12-..............................................");
        System.out.print("Input seconds:");
        int seconds = input.nextInt();
        checkSeconds(seconds);
        int hour, min, second;
        hour = seconds / 3600;
        min = (seconds % 3600) / 60;
        second = seconds % 60;
        System.out.println(hour + ":" + min + ":" + second);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q12.");
    }

    try {
        System.out.println("13-..............................................");
        System.out.print("Enter first number: ");
        int fristNumber = input.nextInt();
        System.out.print("Enter second number: ");
        int secondNumber = input.nextInt();
        System.out.print("Enter third number: ");
        int thirdNumber = input.nextInt();
        System.out.print("Enter fourth number: ");
        int fourthNumber = input.nextInt();
        if (fristNumber == secondNumber && fristNumber == thirdNumber && fristNumber == fourthNumber) {
            System.out.println("Numbers are equal");
        } else {
            System.out.println("Numbers are not equal!");
        }
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q13.");
    }

    try {
        System.out.println("14-..............................................");
        System.out.print("Enter number: ");
        int num8 = input.nextInt();
        if (num8 < 0) {
            System.out.println("Number is negative");

        } else if (num8 > 0) {
            System.out.println("Number is positive");
        } else {
            System.out.println("Number is zero");
        }
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q14.");
    }

    try {
        System.out.println("15-..............................................");
        int pos = 0, neg = 0, zero = 0;
        System.out.println("Enter number -1 is exit:");
        int num13 = input.nextInt();
        while (num13 != -1) {
            if (num13 > 0) {
                pos++;
            } else if (num13 < 0) {
                neg++;
            } else {
                zero++;
            }
            num13 = input.nextInt();
        }
        System.out.println("positives= " + pos);
        System.out.println("zero= " + zero);
        System.out.println("negatives= " + neg);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q15.");
    }

    try {
        System.out.println("16-..............................................");
        System.out.print("Enter number: ");
        int num10 = input.nextInt();
        int reverNumber = 0;
        while (num10 != 0) {
            int integerNum = num10 % 10;
            reverNumber = reverNumber * 10 + integerNum;
            num10 = num10 / 10;
        }
        System.out.println("The output is= " + reverNumber);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q16.");
    }

    try {
        System.out.println("17-..............................................");
        int large = Integer.MIN_VALUE, small = Integer.MAX_VALUE;
        int count15 = 0;
        while (count15 <= 5) {
            System.out.print("Enter the number: ");
            int num20 = input.nextInt();
            if (num20 > large) {
                large = num20;
            }
            if (num20 < small) {
                small = num20;
            }
            count15++;
        }
        System.out.println("large number: " + large);
        System.out.println("small number: " + small);
    } catch (InputMismatchException e) {
        System.out.println("Enter number.");
        input.nextLine();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q17.");
    }

    try {
        System.out.println("18-..............................................");
        System.out.println("Enter String:(Java bootcamp)");
        String wordString1 = input.nextLine();
        String wordString = input.nextLine();
        int countnumber = 0;
        for (int num11 = 0; num11 < wordString.length(); num11++) {
            if (wordString.charAt(num11) == 'a') {
                countnumber++;
            }
        }
        System.out.println("Number of a's: " + countnumber);
    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Done Q18.");
    }
}


//method throw-q3..........................................................
static void checkRadius(double radius) {
    if (radius < 0) {
        throw new IllegalArgumentException("Radius cannot be negative. ");
    }
}
//........................................................................

//method throw-q4..........................................................
static void checkCount2(int count2) throws Exception {
    if (count2 <= 0) {
        throw new Exception("Count must be greater than zero. ");
    }
}
//........................................................................

//method throw-q10..........................................................
static void checkWidthHeight(double width, double height) {
    if (width <= 0 || height <= 0) {
        throw new IllegalArgumentException("Width and height must be greater than zero. ");
    }
}
//........................................................................

//method throw-q12..........................................................
static void checkSeconds(int seconds) {
    if (seconds < 0) {
        throw new IllegalArgumentException("Seconds cannot be negative. ");
    }
}
//........................................................................