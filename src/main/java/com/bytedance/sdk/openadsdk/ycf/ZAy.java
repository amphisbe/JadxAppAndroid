package com.bytedance.sdk.openadsdk.ycf;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {
    private static int ZAy(int i7) {
        int i9 = 2;
        if (i7 != 2) {
            i9 = 3;
            if (i7 != 3) {
                i9 = 4;
                if (i7 != 4) {
                    i9 = 5;
                    if (i7 != 5 && i7 != 15) {
                        return -1;
                    }
                }
            }
        }
        return i9;
    }

    public static List<String> ZAy(List<String> list, boolean z3) {
        String strZAy = QgL.ZAy(uLe.ZAy());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strZAy)) {
                next = next.replace("{UID}", strZAy).replace("__UID__", strZAy);
            }
            if (z3) {
                next = ZAy(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e2) {
            VN.JXf("TrackAdUrlUtils", e2.getMessage());
            return str;
        }
    }

    public static List<String> ZAy(List<String> list, boolean z3, hjQ hjq) {
        String strZAy = QgL.ZAy(uLe.ZAy());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strZAy)) {
                next = next.replace("{UID}", strZAy).replace("__UID__", strZAy);
            }
            if (next.contains("__CID__") && hjq != null && !TextUtils.isEmpty(hjq.dsM())) {
                next = next.replace("__CID__", hjq.dsM());
            }
            if (next.contains("__CTYPE__") && hjq != null) {
                next = next.replace("__CTYPE__", String.valueOf(ZAy(hjq.GZ())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(pOH.pc()));
            }
            if (z3) {
                next = ZAy(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
