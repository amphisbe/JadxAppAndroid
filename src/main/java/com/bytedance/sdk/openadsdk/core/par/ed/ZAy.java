package com.bytedance.sdk.openadsdk.core.par.ed;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends JXf implements Comparable<ZAy> {
    public long ZAy;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.par.ed.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0135ZAy {
        private JXf.EnumC0134JXf JXf = JXf.EnumC0134JXf.TRACKING_URL;
        private final String ZAy;
        private final long ed;

        public C0135ZAy(String str, long j) {
            this.ZAy = str;
            this.ed = j;
        }

        public ZAy ZAy() {
            return new ZAy(this.ed, this.ZAy, this.JXf, Boolean.FALSE);
        }
    }

    public ZAy(long j, String str, JXf.EnumC0134JXf enumC0134JXf, Boolean bool) {
        super(str, enumC0134JXf, bool);
        this.ZAy = j;
    }

    public long ZAy() {
        return this.ZAy;
    }

    public JSONObject ed() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", JXf());
        jSONObject.put("trackingMilliseconds", this.ZAy);
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    public static int ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Float.parseFloat(strArrSplit[2]) * 1000.0f) + (Integer.parseInt(strArrSplit[1]) * 60000) + (Integer.parseInt(strArrSplit[0]) * Constants.ONE_HOUR));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public boolean ZAy(long j) {
        return this.ZAy <= j && !ys();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(ZAy zAy) {
        if (zAy == null) {
            return 1;
        }
        long j = this.ZAy;
        long j9 = zAy.ZAy;
        if (j > j9) {
            return 1;
        }
        return j < j9 ? -1 : 0;
    }
}
