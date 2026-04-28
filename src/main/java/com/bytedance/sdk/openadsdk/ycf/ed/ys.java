package com.bytedance.sdk.openadsdk.ycf.ed;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ys {
    private static final Map<Integer, ed> ZAy = new ConcurrentHashMap();

    public static class ZAy {
        public int ZAy;
        public int ed = -1;

        public ZAy(int i7) {
            this.ZAy = i7;
        }
    }

    private static boolean JXf(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        String strZAy = pOH.ZAy(hjq);
        return ((!"open_ad".equals(strZAy) && !"fullscreen_interstitial_ad".equals(strZAy) && !"rewarded_video".equals(strZAy)) || Ztl.ed(hjq) || hjq.iXK() == 5 || hjq.iXK() == 33 || !hjQ.ys(hjq) || hjq.JA() == null) ? false : true;
    }

    public static void ZAy(View view, hjQ hjq, ZAy zAy) {
        if (view == null || hjq == null || hjq.Mxq()) {
            return;
        }
        boolean zJXf = JXf(hjq);
        if (Ztl.ed(hjq) && zAy != null) {
            zAy.ZAy = -1;
        }
        ZAy(ZAy(view, hjq, zJXf, zAy));
    }

    public static void ed(Integer num) {
        ZAy.remove(num);
    }

    public static Integer ed(hjQ hjq) {
        return Integer.valueOf((hjq.Ud() + hjq.dsM()).hashCode());
    }

    private static ed ZAy(View view, hjQ hjq, boolean z3, ZAy zAy) {
        if (view == null || hjq == null || hjq.dsM() == null) {
            return null;
        }
        Integer numEd = ed(hjq);
        Map<Integer, ed> map = ZAy;
        if (map.containsKey(numEd)) {
            ed edVar = map.get(numEd);
            if (edVar != null) {
                edVar.ZAy(view);
            }
            return edVar;
        }
        ed edVarZAy = ed.ZAy(z3, numEd, view, hjq, zAy);
        map.put(numEd, edVarZAy);
        return edVarZAy;
    }

    private static void ZAy(ed edVar) {
        if (edVar == null) {
            return;
        }
        edVar.ZAy();
    }

    public static void ZAy(hjQ hjq, int i7) {
        if (hjq == null || hjq.dsM() == null) {
            return;
        }
        ZAy(ZAy.get(ed(hjq)), i7);
    }

    public static void ZAy(ed edVar, int i7) {
        if (edVar == null) {
            return;
        }
        edVar.ZAy(i7);
    }

    public static void ZAy(hjQ hjq) {
        if (hjq == null || hjq.dsM() == null) {
            return;
        }
        Integer numEd = ed(hjq);
        Map<Integer, ed> map = ZAy;
        ed edVar = map.get(numEd);
        if (edVar != null) {
            edVar.cMH();
        }
        ed(numEd);
        if (map.size() <= 0) {
            qQ.ZAy();
        }
    }

    public static ed ZAy(Integer num) {
        return ZAy.get(num);
    }
}
