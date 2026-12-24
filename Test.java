
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class Test {
    public static void main(String[] args) {
        String s = "Shashi";
        String b = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            b += s.charAt(i);
        }
        System.out.print(b);
        System.out.println();
        String a = "Shashi";
        String c = "Hi";
        String temp = "";
        temp = a;
        a = c;
        c = temp;
        System.out.println(a + " " + c);
        System.out.println();
        String a1 = "Shashi";
        String c1 = "Hi";
        System.out.println();
        a1 = a1 + c1;// ShashiHi
        c1 = a1.substring(0, a1.length() - c1.length());// Shashi
        a1 = a1.substring(c1.length());//
        System.out.println(a1 + " " + c1);// Hi Shashi
        System.out.println();
        int first = 0;
        int second = 1;
        int next = 0;
        for (int i = 0; i <= 10; i++) {
            System.out.print(first);
            next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
        int digit = 1234534;
        int sum = 0;
        while (digit > 0) {
            sum += digit % 10;
            digit = digit / 10;
        }
        System.out.println(sum);
        System.out.println();
        int q = 22;
        int y = 33;
        int z = q;
        q = y;
        y = z;
        System.out.println(q + " " + y);
        System.out.println();
        int[] arr = { 11, 22, 33, 44, 55 };
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        int[] ah = { 2, 3, 4, 6, 7 };
        System.out.println();
        int half = ah.length / 2;
        int front = 0;
        int back = 0;
        for (int i = 0; i <= half; i++) {
            front = ah[i];
            back = ah[ah.length - 1 - i];
            ah[i] = back;
            ah[ah.length - 1 - i] = front;
        }
        for (int i = 0; i < ah.length; i++) {
            System.out.print(ah[i] + " ");
        }
        int[] hehe = { 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4 };
        System.out.println();
        int ans = 0;
        int maxx = 0;
        for (int i = 0; i < hehe.length - 1; i++) {
            if (hehe[i] == hehe[i + 1]) {
                ans++;
                maxx = Math.max(ans, maxx);
            } else {
                ans = 0;
            }
        }
        System.out.print(maxx);

        HashMap<String, Integer> dekho = new HashMap<>();
        dekho.put("Shashi", 1);
        ArrayList<Map.Entry<String, Integer>> heehe = new ArrayList<>(dekho.entrySet());
        System.out.print(heehe);

        int[] given = { 4, 5 };
        int till = 10;
        for (int i = 1; i <= till; i++) {
            boolean found = false;
            for (int j = 0; j <= given.length - 1; j++) {
                if (given[j] == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.print(i);
            }
        }
        HashMap<String, Integer> can = new HashMap<>();
        can.put("shashi", 12);
        can.put("fe", 13);
        can.put("sd", 14);
        can.put("dg", 15);

        ArrayList<Map.Entry<String, Integer>> names = new ArrayList<>(can.entrySet());
        // System.out.print(names);
        for (int i = 0; i < names.size(); i++) {
            System.out.println("Key :" + names.get(i).getKey() + " Values " + names.get(i).getValue());
        }
        HashMap<String, Integer> seen = new HashMap<>();
        seen.put("shashi", 23);
        seen.put("asll", 121);
        for (Map.Entry<String, Integer> entry : seen.entrySet()) {
            System.out.print("keys: " + entry.getKey() + " value: " + entry.getValue());
        }

        // print first and last occurrence
        int[] find = { 2, 445, 34, 13, 2, 22, 43, 5, 2, 4, 5, 6 };
        int target = 2;
        int firstt = -1;
        int last = -1;
        for (int i = 0; i < find.length; i++) {
            if (find[i] == target) {
                if (firstt == -1) {
                    firstt = i;
                }
                last = i;
            }
        }
        System.out.println("First: " + firstt + " Last: " + last);
        int[] findmax = { 0, 1, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1 };
        int currc = 0;
        int maxxc = 0;
        for (int i = 0; i < findmax.length; i++) {
            if (findmax[i] == 1) {
                currc++;
                maxxc = Math.max(maxxc, currc);
            } else {
                currc = 0;
            }
        }
        System.out.println("Max consecutive 1's: " + maxxc);
        // print first non repeating character
        String str = "swiss";
        HashMap<Character, Integer> charCount = new HashMap<>();
        for (char ch : str.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }
        for (char ch : str.toCharArray()) {
            if (charCount.get(ch) == 1) {
                System.out.println("First non-repeating character: " + ch);
                break;
            }
        }
        
    }
}