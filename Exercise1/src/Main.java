void main() throws IOException {
    // rows range
    int rowsCountMin = 2;
    int rowsCountMax = 7;

    // cols range
    int colsCountMin = 2;
    int colsCountMax = 14;

    // generate a random number of rows
    int rowsCount = generateRandomNumber(rowsCountMin, rowsCountMax);
    // generate a random number of cols
    int colsCount = generateRandomNumber(colsCountMin, colsCountMax);

    // create the matrix with randomly generated rows & cols
    int[][] matrix = new int[rowsCount][colsCount];
    // for debugging print number of rows and cols
    System.out.printf("Генериран произволен брой редове %s. Генериран произволен брой колони %s. \n", rowsCount, colsCount);
    // populate matrix / array
    populateArray(matrix, rowsCount, colsCount);
    // print to see what we have at this point (debugging)
    printMatrix(matrix);
}

// helper to generate random number (subject to change)
int generateRandomNumber(int min, int max) {
    Random random = new Random();
    return random.nextInt(min, max);
}

// populate the matrix
void populateArray(int[][] arr, int rows, int cols) {
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr[i].length; j++) {

            // TODO: negativeIntervalMin/Max as well as positiveIntervalMin/Max should be removed from here; subject to refactoring
            int negativeIntervalMin = -100;
            int negativeIntervalMax = -10;

            int positiveIntervalMin = 15;
            int positiveIntervalMax = 50;

            int minValue = generateRandomNumber(negativeIntervalMin, negativeIntervalMax);
            int maxValue = generateRandomNumber(positiveIntervalMin, positiveIntervalMax);

            arr[i][j] = generateRandomNumber(minValue, maxValue);
        }
    }
}

// (debugging) print the matrix
void printMatrix(int[][] arr) throws IOException {
    for (int i = 0; i < arr.length; i++) {
        System.out.println(Arrays.toString(arr[i]));
    }
    writeTableOnAFile(arr);
}

void writeTableOnAFile(int[][] arr) throws IOException {
    FileWriter fileWriter = new FileWriter("C:\\Users\\user\\Desktop\\Data Structures and Algorithms\\Data Structures and algorithms\\Exercise1\\src\\output.txt");

    for (int i = 0; i < arr.length; i++) {
        int [] currentArr = arr[i];

        for (int num : currentArr) {
            fileWriter.write(String.valueOf(num) + " ");
        }
        fileWriter.append("\n");
    }


    fileWriter.close();
}




