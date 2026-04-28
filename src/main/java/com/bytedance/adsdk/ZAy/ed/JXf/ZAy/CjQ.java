package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import com.bytedance.adsdk.ZAy.ed.ed.ZAy.NJ;
import com.mbridge.msdk.video.bt.component.e;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends HFI {
    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        if (!com.bytedance.adsdk.ZAy.ed.ys.ZAy.pc(ZAy(i7, str))) {
            return zAy.ZAy(str, i7, deque);
        }
        int i9 = i7 + 1;
        String str2 = new String(new char[]{ZAy(i7, str), ZAy(i9, str)});
        if (com.bytedance.adsdk.ZAy.ed.pc.JXf.ZAy(str2) != null) {
            deque.push(new NJ(com.bytedance.adsdk.ZAy.ed.pc.JXf.ZAy(str2)));
            return i7 + 2;
        }
        String strValueOf = String.valueOf(ZAy(i7, str));
        if (com.bytedance.adsdk.ZAy.ed.pc.JXf.ZAy(strValueOf) != null) {
            deque.push(new NJ(com.bytedance.adsdk.ZAy.ed.pc.JXf.ZAy(strValueOf)));
            return i9;
        }
        StringBuilder sbK = e.k("Unrecognized:", strValueOf, "examine:");
        sbK.append(str.substring(0, i7));
        throw new IllegalArgumentException(sbK.toString());
    }
}
