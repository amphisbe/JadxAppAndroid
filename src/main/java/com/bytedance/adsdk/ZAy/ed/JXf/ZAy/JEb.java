package com.bytedance.adsdk.ZAy.ed.JXf.ZAy;

import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends HFI {
    @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI
    public int ZAy(String str, int i7, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        com.bytedance.adsdk.ZAy.ed.ed.ZAy zAyPollFirst;
        if (')' != ZAy(i7, str)) {
            return zAy.ZAy(str, i7, deque);
        }
        LinkedList<com.bytedance.adsdk.ZAy.ed.ed.ZAy> linkedList = new LinkedList();
        while (true) {
            zAyPollFirst = deque.pollFirst();
            if (zAyPollFirst == null || zAyPollFirst.ZAy() == com.bytedance.adsdk.ZAy.ed.pc.ed.METHOD || zAyPollFirst.ZAy() == com.bytedance.adsdk.ZAy.ed.pc.pc.LEFT_PAREN) {
                break;
            }
            linkedList.addFirst(zAyPollFirst);
        }
        if (zAyPollFirst == null) {
            throw new IllegalArgumentException(str.substring(0, i7));
        }
        if (zAyPollFirst.ZAy() != com.bytedance.adsdk.ZAy.ed.pc.ed.METHOD) {
            deque.push(com.bytedance.adsdk.ZAy.ed.ys.ed.ZAy(linkedList, str, i7));
            return i7 + 1;
        }
        com.bytedance.adsdk.ZAy.ed.ed.ZAy.cMH cmh = (com.bytedance.adsdk.ZAy.ed.ed.ZAy.cMH) zAyPollFirst;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy2 : linkedList) {
            if (zAy2.ZAy() == com.bytedance.adsdk.ZAy.ed.pc.pc.COMMA) {
                linkedList2.add(com.bytedance.adsdk.ZAy.ed.ys.ed.ZAy(linkedList3, str, i7));
                linkedList3.clear();
            } else {
                linkedList3.addLast(zAy2);
            }
        }
        if (!linkedList3.isEmpty()) {
            linkedList2.add(com.bytedance.adsdk.ZAy.ed.ys.ed.ZAy(linkedList3, str, i7));
        }
        cmh.ZAy((com.bytedance.adsdk.ZAy.ed.ed.ZAy[]) linkedList2.toArray(new com.bytedance.adsdk.ZAy.ed.ed.ZAy[linkedList2.size()]));
        int i9 = i7 + 1;
        deque.push(cmh);
        return i9;
    }
}
