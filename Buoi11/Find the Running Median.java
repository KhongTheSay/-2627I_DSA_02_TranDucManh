import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    static class Element implements Comparable<Element> {
        int val;
        int index;

        public Element(int val, int index) {
            this.val = val;
            this.index = index;
        }

        @Override
        public int compareTo(Element other) {
            if (this.val != other.val) {
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.index, other.index);
        }
    }

    /*
     * Complete the 'runningMedian' function below.
     *
     * The function is expected to return a DOUBLE_ARRAY.
     * The function accepts INTEGER_ARRAY a as parameter.
     */

    public static List<Double> runningMedian(List<Integer> a) {
        TreeSet<Element> treeSet = new TreeSet<>();
        List<Double> result = new ArrayList<>();
        Element medianElement = null;

        for (int i = 0; i < a.size(); i++) {
            Element current = new Element(a.get(i), i);
            treeSet.add(current);
            int size = treeSet.size();

            if (size == 1) {
                medianElement = current;
            } else {
                if (size % 2 == 1) {
                    if (current.compareTo(medianElement) < 0) {
                        medianElement = treeSet.lower(medianElement);
                    } else if (current.compareTo(medianElement) > 0) {
                        medianElement = treeSet.higher(medianElement);
                    }
                } else {
                    if (current.compareTo(medianElement) >= 0) {
                        medianElement = treeSet.higher(medianElement);
                    }
                }
            }

            if (size % 2 == 1) {
                result.add((double) medianElement.val);
            } else {
                Element nextElement = treeSet.higher(medianElement);
                double median = (double) (medianElement.val + nextElement.val) / 2.0;
                result.add(median);
            }
        }

        return result;
    }

}

 class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int aCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = new ArrayList<>();

        for (int i = 0; i < aCount; i++) {
            int aItem = Integer.parseInt(bufferedReader.readLine().trim());
            a.add(aItem);
        }

        List<Double> result = Result.runningMedian(a);

        for (int i = 0; i < result.size(); i++) {
            bufferedWriter.write(String.valueOf(result.get(i)));

            if (i != result.size() - 1) {
                bufferedWriter.write("\n");
            }
        }

        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
