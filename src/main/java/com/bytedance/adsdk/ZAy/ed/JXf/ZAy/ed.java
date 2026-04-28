package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import com.bytedance.adsdk.ZAy.ed.ed.ZAy.VN;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class ed extends HFI {
    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        if ('\'' != ZAy(i7, str)) {
            return zAy.ZAy(str, i7, deque);
        }
        int i9 = i7 + 1;
        int length = str.length();
        int i10 = i9;
        while (i10 < length && ZAy(i10, str) != '\'') {
            i10++;
        }
        if (ZAy(i10, str) != '\'') {
            throw new com.bytedance.adsdk.ZAy.ZAy.ZAy("String expression not surrounded by '", str.substring(i7));
        }
        deque.push(new VN(str.substring(i9, i10)));
        return i10 + 1;
    }
}
