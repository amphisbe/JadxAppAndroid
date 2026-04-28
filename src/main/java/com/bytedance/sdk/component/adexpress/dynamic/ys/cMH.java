package com.bytedance.sdk.component.adexpress.dynamic.ys;

import com.bytedance.sdk.component.adexpress.dynamic.ys.ed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    public static float ZAy(float f5) {
        return (float) Math.ceil((f5 * 16.0f) / 16.0f);
    }

    public static List<ed.ZAy> ZAy(float f5, List<ed.ZAy> list) {
        ArrayList<ed.ZAy> arrayList = new ArrayList();
        Iterator<ed.ZAy> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((ed.ZAy) it.next().clone());
        }
        boolean z3 = true;
        int i7 = 0;
        int i9 = 0;
        for (ed.ZAy zAy : arrayList) {
            if (zAy.ed) {
                i7 = (int) (i7 + zAy.ZAy);
            } else {
                i9 = (int) (i9 + zAy.ZAy);
                z3 = false;
            }
        }
        if (z3 && f5 > i7) {
            return arrayList;
        }
        float f10 = i7;
        float f11 = f5 < f10 ? f5 / f10 : 1.0f;
        float f12 = f5 > f10 ? (f5 - f10) / i9 : 0.0f;
        if (f12 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z7 = false;
            for (ed.ZAy zAy2 : arrayList) {
                if (!zAy2.ed) {
                    float f13 = zAy2.JXf;
                    if (f13 != 0.0f && zAy2.ZAy * f12 > f13) {
                        zAy2.ZAy = f13;
                        zAy2.ed = true;
                        z7 = true;
                    }
                }
                arrayList2.add(zAy2);
            }
            if (z7) {
                return ZAy(f5, arrayList2);
            }
        }
        int i10 = 0;
        for (ed.ZAy zAy3 : arrayList) {
            if (zAy3.ed) {
                zAy3.ZAy = ZAy(zAy3.ZAy * f11);
            } else {
                zAy3.ZAy = ZAy(zAy3.ZAy * f12);
            }
            i10 = (int) (i10 + zAy3.ZAy);
        }
        float f14 = i10;
        if (f14 < f5) {
            float f15 = f5 - f14;
            for (int size = 0; size < arrayList.size() && f15 > 0.0f; size = (size + 1) % arrayList.size()) {
                ed.ZAy zAy4 = (ed.ZAy) arrayList.get(size);
                if ((f5 < f10 && zAy4.ed) || (f5 > f10 && !zAy4.ed)) {
                    zAy4.ZAy += 0.0625f;
                    f15 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
