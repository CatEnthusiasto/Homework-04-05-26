void main() {

    System.out.println("\n--Task 1--");

    int [] inputArray1 = {7339,2534,1512,4735,2753};
    int sum = 0;
    int maxElement = -1000000;
    int minElement = 10000000;

    for (int element: inputArray1) {
        sum += element;
        if (maxElement < element) {
            maxElement = element;
        }
        if (minElement > element) {
            minElement = element;
        }
    }

    float average = (sum / inputArray1.length);
    float [] outputArray1 = {sum, maxElement, minElement, average};
    System.out.println("Входной массив:" + Arrays.toString(inputArray1));
    System.out.println("Выходной массив:" + Arrays.toString(outputArray1));

    System.out.println("\n--Task 2--");

    int [] inputArray2 = {1000,2534,1512,4735,2000};
    float [] outputArray2 = new float[inputArray2.length];
    float nalog = 0.87f;
    int el = 0;
    for (float element: inputArray2) {
        element*=nalog;
        outputArray2[el] = element;
        el++;
    }
    System.out.println("Входной массив:" + Arrays.toString(inputArray2));
    System.out.println("Выходной массив:" + Arrays.toString(outputArray2));

    System.out.println("\n--Task 3--");

    int [] inputArray3 = {9123,7823,4432,3027,5430};
    boolean [] outputArray3 = new boolean[inputArray3.length];

    int elem = 0;
    for (int element: inputArray3) {
        outputArray3[elem] = element > 5000;
        elem++;
    }

    System.out.println("Входной массив:" + Arrays.toString(inputArray3));
    System.out.println("Выходной массив:" + Arrays.toString(outputArray3));

    System.out.println("\n--Task 4--");

    //Разве в этой задаче выходом будет массив?
    int [] inputArray4 = {1542,-7823,4432,-1023,23000};
    boolean outputArray4 = true;

    for (int element: inputArray4) {
        if (element < 0) {
            outputArray4 = false;
            break;
        }
    }
    System.out.println("Входной массив:" + Arrays.toString(inputArray4));
    if (outputArray4) {
        System.out.println( outputArray4 + " Просрочек по платежам нет");
    } else {
        System.out.println(outputArray4 + " Просрочка платежа!");
    }

    System.out.println("\n--Task 5--");

    //Здесь тоже outputArray не как массив, а как счетчик.
    int [] inputArray5 = {-763,21000,75623,-13043,105423};
    int outputArray5 = 0;
    for (int element: inputArray5) {
        if (element > 0) {
            outputArray5++;
        }
    }
    System.out.println("Входной массив:" + Arrays.toString(inputArray5));
    System.out.println(outputArray5 + " месяца были рентабельными.");
}
