package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import com.bytedance.adsdk.ZAy.ed.ed.ZAy.nZD;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class pc extends HFI {
    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        if ('(' != ZAy(i7, str)) {
            return zAy.ZAy(str, i7, deque);
        }
        deque.push(new nZD(com.bytedance.adsdk.ZAy.ed.pc.pc.LEFT_PAREN));
        return i7 + 1;
    }
}
