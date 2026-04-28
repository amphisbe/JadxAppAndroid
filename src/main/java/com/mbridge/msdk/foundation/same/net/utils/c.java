package com.mbridge.msdk.foundation.same.net.utils;

import android.text.TextUtils;
import com.applovin.impl.N;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, b> f25596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<Integer> f25597d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f25599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f25600c;

        public b(long j, int i7, String str) {
            this.f25600c = j;
            this.f25598a = i7;
            this.f25599b = str;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.utils.c$c, reason: collision with other inner class name */
    public static class C0219c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f25601a = new c();
    }

    private List<Integer> a() {
        return Arrays.asList(-1, -10, -1201, -1202, -1203, -1205, -1206, -1208, -1301, -1302, -1305, -1306, -1307, -1915, 10602, 10603, 10604, 10609, 10610, 10616);
    }

    public static c b() {
        return C0219c.f25601a;
    }

    private c() {
        this.f25594a = "IDErrorUtil";
        this.f25596c = new ConcurrentHashMap<>();
        this.f25597d = new ArrayList<>();
        g gVarH = N.h(h.b());
        gVarH = gVarH == null ? h.b().a() : gVarH;
        this.f25595b = gVarH.t() * 1000;
        if (gVarH.x() == null || gVarH.x().size() <= 0) {
            p0.b("IDErrorUtil", "Setting ercd is EMPTY and use default code list.");
            this.f25597d.addAll(a());
        } else {
            p0.b("IDErrorUtil", "Setting ercd not EMPTY will use setting.");
            this.f25597d.addAll(gVarH.x());
        }
    }

    public synchronized void a(String str, int i7, String str2, long j) {
        if (this.f25596c.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f25597d.contains(Integer.valueOf(i7))) {
            p0.b("IDErrorUtil", "addErrorInfo : " + str + " " + str2);
            this.f25596c.put(str, new b(j, i7, str2));
        }
    }

    public e a(com.mbridge.msdk.foundation.same.net.wrapper.e eVar) {
        String str = eVar.a().get(MBridgeConstans.APP_ID);
        String str2 = eVar.a().get(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String str3 = TextUtils.isEmpty(str2) ? "" : str2;
        String strReplace = eVar.a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = eVar.a().get("unit_ids");
            if (!TextUtils.isEmpty(strReplace)) {
                strReplace = strReplace.replace("[", "").replace("]", "");
            }
        }
        String str4 = strReplace;
        String str5 = eVar.a().get("ad_type");
        if (TextUtils.isEmpty(str5)) {
            str5 = "0";
        }
        return a(str, str4, str3, eVar.a().get(BidResponsed.KEY_TOKEN), str5);
    }

    private e a(String str, String str2, String str3, String str4, String str5) {
        int i7;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("_");
        sb2.append(str3);
        sb2.append("_");
        sb2.append(str2);
        String strI = com.mbridge.msdk.video.bt.component.e.i(sb2, "_", str5);
        b bVarA = a(strI);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.mbridge.msdk.tracker.network.g("data_res_type", "1"));
        if (bVarA != null && !TextUtils.isEmpty(bVarA.f25599b)) {
            try {
                if (bVarA.f25598a != -1) {
                    return e.a(new JSONObject(bVarA.f25599b), new com.mbridge.msdk.foundation.same.net.toolbox.a(200, bVarA.f25599b.getBytes(), arrayList));
                }
                if (!TextUtils.isEmpty(str4)) {
                    return null;
                }
                if (str5 != null && !TextUtils.isEmpty(str5) && (i7 = Integer.parseInt(str5)) != 287 && i7 != 94) {
                    if (System.currentTimeMillis() < ((long) (h.b().c(str, str2).u() * 1000)) + bVarA.f25600c) {
                        return e.a(new JSONObject(bVarA.f25599b), new com.mbridge.msdk.foundation.same.net.toolbox.a(200, bVarA.f25599b.getBytes(), arrayList));
                    }
                    this.f25596c.remove(strI);
                    return null;
                }
            } catch (Exception e2) {
                p0.b("IDErrorUtil", e2.getMessage());
            }
        }
        p0.b("IDErrorUtil", "getErrorInfo RETURN NULL");
        return null;
    }

    private synchronized b a(String str) {
        b bVar;
        p0.b("IDErrorUtil", "getErrorInfo : " + str);
        if (!this.f25596c.containsKey(str) || (bVar = this.f25596c.get(str)) == null) {
            return null;
        }
        if (bVar.f25598a == -1) {
            return bVar;
        }
        if (System.currentTimeMillis() > bVar.f25600c + ((long) this.f25595b)) {
            this.f25596c.remove(str);
            if (this.f25596c.size() > 0) {
                for (Map.Entry<String, b> entry : this.f25596c.entrySet()) {
                    p0.b("IDErrorUtil", "getErrorInfo : delete timeout entry");
                    if (System.currentTimeMillis() - entry.getValue().f25600c > this.f25595b) {
                        this.f25596c.remove(entry.getKey());
                    }
                }
            }
            return null;
        }
        p0.b("IDErrorUtil", "getErrorInfo : " + bVar.f25599b);
        return bVar;
    }
}
