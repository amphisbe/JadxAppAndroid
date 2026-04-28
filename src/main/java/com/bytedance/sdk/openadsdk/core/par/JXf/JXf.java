package com.bytedance.sdk.openadsdk.core.par.JXf;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.vungle.ads.internal.Constants;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static SimpleDateFormat ZAy = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static boolean f18568pc = false;
    private final Map<ed, String> JXf;
    private final List<String> ed;

    public JXf(List<String> list, hjQ hjq) {
        int iGQ;
        this.ed = list;
        HashMap map = new HashMap();
        this.JXf = map;
        map.put(ed.CACHEBUSTING, JXf());
        map.put(ed.TIMESTAMP, ed());
        map.put(ed.APPBUNDLE, uLe.ZAy().getPackageName());
        ed edVar = ed.PLAYERSTATE;
        map.put(edVar, "");
        if (hjq != null && ((iGQ = hjq.GQ()) == 3 || iGQ == 7 || iGQ == 8)) {
            map.put(edVar, Constants.TEMPLATE_TYPE_FULLSCREEN);
        }
        map.put(ed.SERVERSIDE, "0");
    }

    private String JXf() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    private String ed() {
        if (ZAy == null) {
            ZAy = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", Locale.getDefault());
        }
        String str = ZAy.format(new Date());
        if (!f18568pc) {
            return str;
        }
        int iZJF = pOH.zJF();
        if (iZJF < 0) {
            if (iZJF > -10) {
                StringBuilder sbC = AbstractC4428f.c(str, "-0");
                sbC.append(-iZJF);
                return sbC.toString();
            }
            return str + iZJF;
        }
        if (iZJF < 10) {
            return str + "+0" + iZJF;
        }
        return str + "+" + iZJF;
    }

    public List<String> ZAy() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.ed) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (ed edVar : ed.values()) {
                    String str = this.JXf.get(edVar);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = edVar == ed.__MRC_IMPRESSION_ID__ ? strReplaceAll.replaceAll(edVar.name(), str) : strReplaceAll.replaceAll("\\[" + edVar.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }

    public JXf ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy) {
        if (zAy != null) {
            this.JXf.put(ed.ERRORCODE, zAy.ZAy());
        }
        return this;
    }

    public JXf ZAy(long j) {
        if (j >= 0) {
            String strEd = ed(j);
            if (!TextUtils.isEmpty(strEd)) {
                this.JXf.put(ed.CONTENTPLAYHEAD, strEd);
            }
        }
        return this;
    }

    public JXf ZAy(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.JXf.put(ed.__MRC_IMPRESSION_ID__, str);
        }
        return this;
    }

    public JXf ed(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (Throwable unused) {
            }
            this.JXf.put(ed.ASSETURI, str);
        }
        return this;
    }

    private String ed(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % 1000));
    }
}
