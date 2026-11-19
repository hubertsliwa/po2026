package agh.po.lab3;

import java.util.HashMap;
import java.util.Map;

public class CodingBat {
    public static boolean hasTeen(int a, int b, int c) {
        if (a >= 13 && a <= 19) {
            return true;
        } else if (b >= 13 && b <= 19) {
            return true;
        } else if (c >= 13 && c <= 19) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean loneTeen(int a, int b) {
        if (a >= 13 && a <= 19) {
            if (b >= 13 && b <= 19) {
                return false;
            } else {
                return true;
            }
        } else if (b >= 13 && b <= 19) {
            return true;
        } else {
            return false;
        }
    }

    public static int countEvens(int[] nums) {
        int count = 0;
        for (int i : nums) {
            if (i % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static String makeAbba(String a, String b) {
        return a + b + b + a;
    }

    public static Map<String, String> mapAB(Map<String, String> map) {
        if (map.containsKey("a") && map.containsKey("b")) {
            String aValue = map.get("a");
            String bValue = map.get("b");
            map.put("ab", aValue + bValue);
        }
        return map;
    }

    public static Map<String, Integer> wordLen(String[] strings) {
        Map<String, Integer> result = new HashMap<>();
        for (String str : strings) {
            result.put(str, str.length());
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("hasTeen(13, 20, 10): " + hasTeen(13, 20, 10));
        System.out.println("loneTeen(13, 99): " + loneTeen(13, 99));
        System.out.println("countEvens([2, 1, 2, 3, 4]): " + countEvens(new int[]{2, 1, 2, 3, 4}));
        System.out.println("makeAbba(\"Hi\", \"Bye\"): " + makeAbba("Hi", "Bye"));

        Map<String, String> sampleMap = new HashMap<>();
        sampleMap.put("a", "Hi");
        sampleMap.put("b", "There");
        System.out.println("mapAB({a=Hi, b=There}): " + mapAB(sampleMap));

        System.out.println("wordLen([\"a\", \"bb\", \"a\", \"bb\"]): " + wordLen(new String[]{"a", "bb", "a", "bb"}));
    }
}