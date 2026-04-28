package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f25786a = new HashMap();

    public void a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            if (!(obj instanceof String)) {
                this.f25786a.put(str, obj + "");
            } else if (!TextUtils.isEmpty((String) obj)) {
                this.f25786a.put(str, (String) obj);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public Object b(String str) {
        return this.f25786a.get(str);
    }

    public void c(String str) {
        if (this.f25786a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f25786a.remove(str);
    }

    public boolean a(String str) {
        return this.f25786a.containsKey(str);
    }

    public Map<String, String> a() {
        return this.f25786a;
    }

    public void a(e eVar) {
        Map<String, String> map;
        Map<String, String> map2;
        if (eVar == null || (map = eVar.f25786a) == null || (map2 = this.f25786a) == null) {
            return;
        }
        map2.putAll(map);
    }
}
