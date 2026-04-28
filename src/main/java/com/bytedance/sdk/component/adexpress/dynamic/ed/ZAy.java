package com.bytedance.sdk.component.adexpress.dynamic.ed;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.pc.qQ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static int ZAy(qQ qQVar) {
        if (qQVar == null) {
            return 0;
        }
        String strOB = qQVar.OB();
        String strYcf = qQVar.ycf();
        if (TextUtils.isEmpty(strYcf) || TextUtils.isEmpty(strOB) || !strYcf.equals("creative")) {
            return 0;
        }
        if (strOB.equals("shake")) {
            return 2;
        }
        if (strOB.equals("twist")) {
            return 3;
        }
        return strOB.equals("slide") ? 1 : 0;
    }
}
