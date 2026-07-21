package com.arrays;

import java.util.Scanner;

public class TwoArrayPractice {
    public static void main(String[] args) {
        TwoArrayPractice tap = new TwoArrayPractice();
        tap.inputFromUser();

    }

    public void inputFromUser() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows ");
        int row = sc.nextInt();
        System.out.println("enter colunms");
        int col = sc.nextInt();
        int size = 0;
        System.out.println("enter elements");
        int[][] arr = new int[row][col];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
                size++;

            }
        }
        System.out.println(size);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");

            }
            System.out.println();
        }
        sc.close();
    }

    public void sumOfElements() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows ");
        int row = sc.nextInt();
        System.out.println("enter colunms");
        int col = sc.nextInt();
        System.out.println("enter elements");
        int sum = 0;
        int[][] arr = new int[row][col];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum = sum + arr[i][j];
            }
        }
        System.out.println(sum);

        sc.close();

    }

    public void addElementsInArr() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows ");
        int row = sc.nextInt();
        System.out.println("enter colunms");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] arr2 = new int[row][col];
        int[][] arr3 = new int[row][col];

        System.out.println("enter arr elements ");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");

            }
            System.out.println();
        }

        System.out.println("enter arr2 elements ");
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                arr2[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");

            }
            System.out.println();
        }

        for (int i = 0; i < arr3.length; i++) {
            for (int j = 0; j < arr3[i].length; j++) {
                arr3[i][j] = arr[i][j] + arr2[i][j];

            }
        }
        for (int i = 0; i < arr3.length; i++) {
            for (int j = 0; j < arr3[i].length; j++) {
                System.out.print(arr3[i][j] + " ");

            }
            System.out.println();
        }

        sc.close();
    }

    public void sqArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows ");
        int row = sc.nextInt();
        System.out.println("enter colunms");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] arr2 = new int[row][col];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");

            }
            System.out.println();
        }

        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                arr2[i][j] = arr[i][j] * arr[i][j];

            }
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");

            }
            System.out.println();
        }
        sc.close();
    }

    public void commonElements() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows ");
        int row = sc.nextInt();
        System.out.println("enter colunms");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] arr2 = new int[row][col];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();

            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");

            }
            System.out.println();
        }

        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                arr2[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");

            }
            System.out.println();
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int x = 0; x < arr2.length; x++) {
                    for (int y = 0; y < arr2[x].length; y++) {
                        if (arr[i][j] == arr2[x][y]) {
                            System.out.print(arr[i][j] + " ");
                        }
                    }
                }

            }
        }

        sc.close();

    }

    public void commonEleMentPrint() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please entr rows");
        int row = sc.nextInt();
        System.out.println("please entr columns");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] arr2 = new int[row][col];
        int[][] arr3 = new int[row][col];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }
        for (int i = 0; i < arr3.length; i++) {
            for (int j = 0; j < arr3[i].length; j++) {
                if (arr[i][j] == arr2[i][j]) {
                    arr3[i][j] = 1;
                } else {
                    arr3[i][j] = 0;
                }

            }
        }
        for (int i = 0; i < arr3.length; i++) {
            for (int j = 0; j < arr3[i].length; j++) {
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();

    }

    public void transposing() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please entr rows");
        int row = sc.nextInt();
        System.out.println("please entr columns");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] arr2 = new int[row][col];
        System.out.println("enter arr matrix elements");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                arr2[i][j] = arr[j][i];
            }
        }
        System.out.println("Transposing matrices");
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();

    }

    public void findNumberInArray() {
        int[][] arr = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 5 } };
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter a number that number prst array or not");
        int number = sc.nextInt();
        int size = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                if (number == arr[i][j]) {
                    // System.out.println(number + " your number present in array");
                    size++;
                    count++;
                }

            }
        }
        if (size == 0) {
            System.out.println("your number not present in array");
        } else {
            System.out.println(number + " present in our array");
        }

        System.out.println(count + " times present in our array");
        sc.close();

    }

    public void largestElement() {
        int[][] arr = new int[][] { { 1, 2, 3 }, { 4, 34, 6 }, { 7, 8, 21 } };
        int max = 0;
        int secondLargest = 0;
        int[][] arr2 = new int[3][3];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (max < arr[i][j]) {
                    max = arr[i][j];

                }
            }
        }

        // System.out.println("maximum value is :"+max);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (max == arr[i][j]) {

                } else {
                    arr2[i][j] = arr[i][j];
                }

            }
        }
        // System.out.println("printed second array except max value");
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                // System.out.print(arr2[i][j]+" ");
            }
            // System.out.println();
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                if (secondLargest < arr2[i][j]) {
                    secondLargest = arr2[i][j];

                }
            }
        }
        System.out.println("second largest element is :" + secondLargest);

    }
}
