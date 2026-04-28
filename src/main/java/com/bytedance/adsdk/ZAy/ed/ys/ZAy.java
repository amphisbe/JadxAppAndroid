package com.bytedance.adsdk.ZAy.ed.ys;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static boolean JXf(char c5) {
        return c5 >= '0' && c5 <= '9';
    }

    public static boolean ZAy(char c5) {
        return c5 == ' ';
    }

    public static boolean ed(char c5) {
        if (c5 < 'A' || c5 > 'Z') {
            return c5 >= 'a' && c5 <= 'z';
        }
        return true;
    }

    public static boolean pc(char c5) {
        return '+' == c5 || '-' == c5 || '*' == c5 || '/' == c5 || '%' == c5 || '=' == c5 || '>' == c5 || '<' == c5 || '!' == c5 || '&' == c5 || '|' == c5 || '?' == c5 || ':' == c5;
    }
}
