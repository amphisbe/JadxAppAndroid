package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Character, Character> f25909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<Character, Character> f25910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte[] f25911c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static char[] f25912d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    static {
        HashMap map = new HashMap();
        f25909a = map;
        map.put('v', 'A');
        f25909a.put('S', 'B');
        f25909a.put('o', 'C');
        f25909a.put('a', 'D');
        f25909a.put('j', 'E');
        f25909a.put('c', 'F');
        f25909a.put('7', 'G');
        f25909a.put('d', 'H');
        f25909a.put('R', 'I');
        f25909a.put('z', 'J');
        f25909a.put('p', 'K');
        f25909a.put('W', 'L');
        f25909a.put('i', 'M');
        f25909a.put('f', 'N');
        f25909a.put('G', 'O');
        f25909a.put('y', 'P');
        f25909a.put('N', 'Q');
        f25909a.put('x', 'R');
        f25909a.put('Z', 'S');
        f25909a.put('n', 'T');
        f25909a.put('V', 'U');
        f25909a.put('5', 'V');
        f25909a.put('k', 'W');
        f25909a.put('+', 'X');
        f25909a.put('D', 'Y');
        f25909a.put('H', 'Z');
        f25909a.put('L', 'a');
        f25909a.put('Y', 'b');
        f25909a.put('h', 'c');
        f25909a.put('J', 'd');
        f25909a.put('4', 'e');
        f25909a.put('6', 'f');
        f25909a.put('l', 'g');
        f25909a.put('t', 'h');
        f25909a.put('0', 'i');
        f25909a.put('U', 'j');
        f25909a.put('3', 'k');
        f25909a.put('Q', 'l');
        f25909a.put('r', 'm');
        f25909a.put('g', 'n');
        f25909a.put('E', 'o');
        f25909a.put('u', 'p');
        f25909a.put('q', 'q');
        f25909a.put('8', 'r');
        f25909a.put('s', 's');
        f25909a.put('w', 't');
        f25909a.put('/', 'u');
        f25909a.put('X', 'v');
        f25909a.put('M', 'w');
        f25909a.put('e', 'x');
        f25909a.put('B', 'y');
        f25909a.put('A', 'z');
        f25909a.put('T', '0');
        f25909a.put('2', '1');
        f25909a.put('F', '2');
        f25909a.put('b', '3');
        f25909a.put('9', '4');
        f25909a.put('P', '5');
        f25909a.put('1', '6');
        f25909a.put('O', '7');
        f25909a.put('I', '8');
        f25909a.put('K', '9');
        f25909a.put('m', '+');
        f25909a.put('C', '/');
        HashMap map2 = new HashMap();
        f25910b = map2;
        map2.put('A', 'v');
        f25910b.put('B', 'S');
        f25910b.put('C', 'o');
        f25910b.put('D', 'a');
        f25910b.put('E', 'j');
        f25910b.put('F', 'c');
        f25910b.put('G', '7');
        f25910b.put('H', 'd');
        f25910b.put('I', 'R');
        f25910b.put('J', 'z');
        f25910b.put('K', 'p');
        f25910b.put('L', 'W');
        f25910b.put('M', 'i');
        f25910b.put('N', 'f');
        f25910b.put('O', 'G');
        f25910b.put('P', 'y');
        f25910b.put('Q', 'N');
        f25910b.put('R', 'x');
        f25910b.put('S', 'Z');
        f25910b.put('T', 'n');
        f25910b.put('U', 'V');
        f25910b.put('V', '5');
        f25910b.put('W', 'k');
        f25910b.put('X', '+');
        f25910b.put('Y', 'D');
        f25910b.put('Z', 'H');
        f25910b.put('a', 'L');
        f25910b.put('b', 'Y');
        f25910b.put('c', 'h');
        f25910b.put('d', 'J');
        f25910b.put('e', '4');
        f25910b.put('f', '6');
        f25910b.put('g', 'l');
        f25910b.put('h', 't');
        f25910b.put('i', '0');
        f25910b.put('j', 'U');
        f25910b.put('k', '3');
        f25910b.put('l', 'Q');
        f25910b.put('m', 'r');
        f25910b.put('n', 'g');
        f25910b.put('o', 'E');
        f25910b.put('p', 'u');
        f25910b.put('q', 'q');
        f25910b.put('r', '8');
        f25910b.put('s', 's');
        f25910b.put('t', 'w');
        f25910b.put('u', '/');
        f25910b.put('v', 'X');
        f25910b.put('w', 'M');
        f25910b.put('x', 'e');
        f25910b.put('y', 'B');
        f25910b.put('z', 'A');
        f25910b.put('0', 'T');
        f25910b.put('1', '2');
        f25910b.put('2', 'F');
        f25910b.put('3', 'b');
        f25910b.put('4', '9');
        f25910b.put('5', 'P');
        f25910b.put('6', '1');
        f25910b.put('7', 'O');
        f25910b.put('8', 'I');
        f25910b.put('9', 'K');
        f25910b.put('+', 'm');
        f25910b.put('/', 'C');
    }

    public static String a(String str) {
        return q0.b(str);
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : q0.c(str);
    }
}
