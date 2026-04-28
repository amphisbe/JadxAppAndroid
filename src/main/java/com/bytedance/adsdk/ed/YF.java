package com.bytedance.adsdk.ed;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class YF {
    private boolean ZAy = false;
    private final Set<Object> ed = new ZAy();
    private final Map<String, com.bytedance.adsdk.ed.HFI.pc> JXf = new HashMap();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Comparator<Pair<String, Float>> f17160pc = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.ed.YF.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    public void ZAy(boolean z3) {
        this.ZAy = z3;
    }

    public void ZAy(String str, float f5) {
        if (this.ZAy) {
            com.bytedance.adsdk.ed.HFI.pc pcVar = this.JXf.get(str);
            if (pcVar == null) {
                pcVar = new com.bytedance.adsdk.ed.HFI.pc();
                this.JXf.put(str, pcVar);
            }
            pcVar.ZAy(f5);
            if (str.equals("__container")) {
                Iterator<Object> it = this.ed.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
