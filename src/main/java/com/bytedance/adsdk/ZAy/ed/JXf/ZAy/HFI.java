package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public abstract class HFI {
    public char ZAy(int i7, String str) {
        if (i7 >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i7);
    }

    public abstract int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy);

    public int ed(int i7, String str) {
        while (com.bytedance.adsdk.ZAy.ed.ys.ZAy.ZAy(ZAy(i7, str))) {
            i7++;
        }
        return i7;
    }
}
