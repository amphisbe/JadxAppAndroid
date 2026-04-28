package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class ys extends HFI {
    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        char cZAy;
        int i9 = i7;
        while (true) {
            cZAy = ZAy(i9, str);
            if (!com.bytedance.adsdk.ZAy.ed.ys.ZAy.ed(cZAy) && !com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf(cZAy)) {
                break;
            }
            i9++;
        }
        if (cZAy != '(') {
            return zAy.ZAy(str, i7, deque);
        }
        deque.push(new com.bytedance.adsdk.ZAy.ed.ed.ZAy.cMH(str.substring(i7, i9)));
        return i9 + 1;
    }
}
