package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import com.bytedance.adsdk.ZAy.ed.ed.ZAy.GEA;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends HFI {
    private boolean ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque) {
        if ('-' != ZAy(i7, str)) {
            return com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf(ZAy(i7, str));
        }
        if (deque.peek() != null && !com.bytedance.adsdk.ZAy.ed.pc.JXf.ZAy(deque.peek().ZAy())) {
            return false;
        }
        if (com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf(ZAy(i7 + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i7));
    }

    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        char cZAy;
        if (!ZAy(str, i7, deque)) {
            return zAy.ZAy(str, i7, deque);
        }
        int i9 = ZAy(i7, str) == '-' ? i7 + 1 : i7;
        boolean z3 = false;
        while (true) {
            cZAy = ZAy(i9, str);
            if (!com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf(cZAy) && (z3 || cZAy != '.')) {
                break;
            }
            i9++;
            if (cZAy == '.') {
                z3 = true;
            }
        }
        if (cZAy != '.') {
            deque.push(new GEA(str.substring(i7, i9)));
            return i9;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i7, i9));
    }
}
