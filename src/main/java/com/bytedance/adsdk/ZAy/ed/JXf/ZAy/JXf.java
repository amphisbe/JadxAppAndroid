package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import com.bytedance.adsdk.ZAy.ed.ed.ZAy.lw;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends HFI {
    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        char cZAy = ZAy(i7, str);
        return (com.bytedance.adsdk.ZAy.ed.ys.ZAy.ed(cZAy) || cZAy == '$') ? ZAy(str, i7, deque) : zAy.ZAy(str, i7, deque);
    }

    private int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque) {
        int i9;
        int i10 = 0;
        while (true) {
            i9 = i10 + i7;
            char cZAy = ZAy(i9, str);
            if (!com.bytedance.adsdk.ZAy.ed.ys.ZAy.ed(cZAy) && !com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf(cZAy) && '.' != cZAy && '[' != cZAy && ']' != cZAy && '_' != cZAy && '-' != cZAy && '$' != cZAy) {
                break;
            }
            i10++;
        }
        String strSubstring = str.substring(i7, i9);
        if (com.bytedance.adsdk.ZAy.ed.pc.ZAy.ZAy(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.ZAy.ed.ed.ZAy.qQ(strSubstring));
        } else {
            deque.push(new lw(strSubstring));
        }
        return i9;
    }
}
