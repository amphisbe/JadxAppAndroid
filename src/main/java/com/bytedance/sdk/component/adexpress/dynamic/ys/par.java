package com.bytedance.sdk.component.adexpress.dynamic.ys;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.ys.ed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private static final Set<String> ZAy = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String ed;

    /* JADX WARN: Removed duplicated region for block: B:219:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x043a A[Catch: Exception -> 0x044b, TryCatch #2 {Exception -> 0x044b, blocks: (B:220:0x0430, B:222:0x043a, B:227:0x0444), top: B:277:0x0430 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.component.adexpress.dynamic.ys.ed.JXf ZAy(java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, boolean r27, int r28, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ r29, double r30, int r32, double r33, java.lang.String r35, com.bytedance.sdk.component.adexpress.ed.TH r36) {
        /*
            Method dump skipped, instruction units count: 1269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.ys.par.ZAy(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.ed.TH):com.bytedance.sdk.component.adexpress.dynamic.ys.ed$JXf");
    }

    public static double ed(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] ed(String str, float f5, boolean z3) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.pc.ZAy());
            textView.setTextSize(f5);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z3) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean ed() {
        return !TextUtils.isEmpty(ed);
    }

    public static String ZAy(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static ed.JXf ZAy(ed.JXf jXf, String str, String str2, String str3) {
        if (str.contains("union")) {
            jXf.ZAy = 0.0f;
            jXf.ed = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = ZAy(str);
            }
            if (TextUtils.isEmpty(str3)) {
                jXf.ZAy = 0.0f;
                jXf.ed = 0.0f;
            } else {
                return ZAy(str3, str2);
            }
        }
        return jXf;
    }

    public static ed.JXf ZAy(String str, String str2) {
        return ZAy(str, str2, false);
    }

    public static ed.JXf ZAy(String str, String str2, boolean z3) {
        ed.JXf jXf = new ed.JXf();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrZAy = ZAy(str, (float) ed(str2), z3);
            jXf.ZAy = iArrZAy[0];
            jXf.ed = iArrZAy[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                jXf.ed = 0.0f;
            }
        } catch (Exception unused) {
        }
        return jXf;
    }

    public static int[] ZAy(String str, float f5, boolean z3) {
        int[] iArrEd = ed(str, f5, z3);
        return new int[]{com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), iArrEd[0]), com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), iArrEd[1])};
    }

    public static String ZAy() {
        return ed;
    }
}
