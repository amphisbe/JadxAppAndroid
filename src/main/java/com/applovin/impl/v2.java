package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class v2 implements Comparable, AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final List f16130A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List f16131B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List f16132C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List f16133D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Map f16134E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f16135F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f16136G;
    private final n6 H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f16137I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final String f16138J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Map f16139K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f16141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f16143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f16144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f16145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f16146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f16148i;
    private final boolean j;
    private final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f16149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f16150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f16151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f16152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f16153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f16154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16155r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f16156s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f16157t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f16158u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f16159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f16160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f16161x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f16162y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List f16163z;

    public enum a {
        MISSING("MISSING"),
        INCOMPLETE_INTEGRATION("INCOMPLETE INTEGRATION"),
        INVALID_INTEGRATION("INVALID INTEGRATION"),
        COMPLETE("COMPLETE");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16169a;

        a(String str) {
            this.f16169a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String b() {
            return this.f16169a;
        }
    }

    public enum b {
        NOT_SUPPORTED("Not Supported", -65536, "This network does not support test mode."),
        INVALID_INTEGRATION("Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above."),
        NOT_INITIALIZED("Not Initialized", -65536, "Please configure this network in your MAX dashboard."),
        DISABLED("Enable", -16776961, "Please re-launch the app to enable test ads."),
        READY("", -16776961, "");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f16178c;

        b(String str, int i7, String str2) {
            this.f16176a = str;
            this.f16177b = i7;
            this.f16178c = str2;
        }

        public String b() {
            return this.f16178c;
        }

        public String c() {
            return this.f16176a;
        }

        public int d() {
            return this.f16177b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0260 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02ca  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public v2(org.json.JSONObject r20, com.applovin.impl.sdk.k r21) {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.v2.<init>(org.json.JSONObject, com.applovin.impl.sdk.k):void");
    }

    private a a() {
        a aVar = this.f16143d ? this.f16144e ? a.COMPLETE : this.f16146g ? a.MISSING : a.INCOMPLETE_INTEGRATION : this.f16144e ? a.INCOMPLETE_INTEGRATION : a.MISSING;
        if (aVar == a.MISSING) {
            return aVar;
        }
        Iterator it = this.f16163z.iterator();
        while (it.hasNext()) {
            if (!((c4) it.next()).c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        Iterator it2 = this.f16130A.iterator();
        while (it2.hasNext()) {
            if (!((f1) it2.next()).c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        return (!this.f16152o || com.applovin.impl.sdk.k.F0()) ? F() ? a.INCOMPLETE_INTEGRATION : aVar : a.INVALID_INTEGRATION;
    }

    public boolean A() {
        return this.f16144e;
    }

    public boolean B() {
        return this.f16145f;
    }

    public boolean C() {
        return this.f16147h;
    }

    public boolean D() {
        return this.f16137I;
    }

    public boolean E() {
        return this.f16152o;
    }

    public boolean F() {
        if (!this.f16151n || !StringUtils.isValidString(this.f16156s)) {
            return false;
        }
        return !a7.d(this.f16156s).equals(a7.a(this.f16157t, this.f16156s.split("\\.").length));
    }

    public boolean G() {
        return this.f16143d;
    }

    public boolean H() {
        return this.f16141b == a.MISSING && this.k;
    }

    public boolean I() {
        return this.f16136G;
    }

    public boolean J() {
        return this.f16149l;
    }

    public boolean K() {
        return this.f16150m;
    }

    public String b() {
        return this.f16155r;
    }

    public String c() {
        return this.f16157t;
    }

    public Map d() {
        return this.f16139K;
    }

    public String e() {
        return this.f16138J;
    }

    public List f() {
        return this.f16130A;
    }

    public String g() {
        return this.f16154q;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    public int h() {
        return this.f16161x;
    }

    public int i() {
        return this.f16142c;
    }

    public final String j() {
        StringBuilder sb2 = new StringBuilder("\n---------- ");
        sb2.append(this.f16153p);
        sb2.append(" ----------\nStatus  - ");
        sb2.append(this.f16141b.b());
        sb2.append("\nSDK     - ");
        String str = "UNAVAILABLE";
        sb2.append((!this.f16143d || TextUtils.isEmpty(this.f16156s)) ? "UNAVAILABLE" : this.f16156s);
        sb2.append("\nAdapter - ");
        if (this.f16144e && !TextUtils.isEmpty(this.f16157t)) {
            str = this.f16157t;
        }
        sb2.append(str);
        for (c4 c4Var : n()) {
            if (!c4Var.c()) {
                sb2.append("\n* MISSING ");
                sb2.append(c4Var.b());
                sb2.append(": ");
                sb2.append(c4Var.a());
            }
        }
        for (f1 f1Var : f()) {
            if (!f1Var.c()) {
                sb2.append("\n* MISSING ");
                sb2.append(f1Var.b());
                sb2.append(": ");
                sb2.append(f1Var.a());
            }
        }
        return sb2.toString();
    }

    public String k() {
        return this.f16158u;
    }

    public List l() {
        return this.f16132C;
    }

    public String m() {
        return this.f16153p;
    }

    public List n() {
        return this.f16163z;
    }

    public final com.applovin.impl.sdk.k o() {
        return this.f16140a;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.f16155r.equals(string)) {
            this.f16142c = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter maxAdapterA = l3.a(string, this.f16140a);
            if (maxAdapterA != null) {
                String strA = l3.a(maxAdapterA);
                if (this.f16156s.equals(strA)) {
                    return;
                }
                this.f16156s = strA;
                this.f16140a.u().a(this.f16156s, string);
            }
        }
    }

    public String p() {
        return this.f16156s;
    }

    public a q() {
        return this.f16141b;
    }

    public List r() {
        return this.f16162y;
    }

    public List s() {
        return this.f16131B;
    }

    public n6 t() {
        return this.H;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MediatedNetwork{name=");
        sb2.append(this.f16153p);
        sb2.append(", displayName=");
        sb2.append(this.f16154q);
        sb2.append(", sdkAvailable=");
        sb2.append(this.f16143d);
        sb2.append(", sdkVersion=");
        sb2.append(this.f16156s);
        sb2.append(", adapterAvailable=");
        sb2.append(this.f16144e);
        sb2.append(", adapterVersion=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f16157t, "}");
    }

    public List u() {
        return this.f16133D;
    }

    public String v() {
        return this.f16159v;
    }

    public String w() {
        return this.f16160w;
    }

    public Map x() {
        return this.f16134E;
    }

    public b y() {
        if (!this.f16148i) {
            return b.NOT_SUPPORTED;
        }
        a aVar = this.f16141b;
        return (aVar == a.COMPLETE || (aVar == a.INCOMPLETE_INTEGRATION && G() && A())) ? !this.f16140a.s0().c() ? b.DISABLED : (this.j && (this.f16142c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.f16142c == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) ? b.NOT_INITIALIZED : b.READY : b.INVALID_INTEGRATION;
    }

    public boolean z() {
        return this.f16135F;
    }

    private List a(MaxAdapter maxAdapter, boolean z3) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add(MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAppOpenAdapter) {
            arrayList.add(MaxAdFormat.APP_OPEN);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add(MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add(MaxAdFormat.BANNER);
            arrayList.add(MaxAdFormat.LEADER);
            if (z3) {
                arrayList.add(MaxAdFormat.MREC);
            }
        }
        if (maxAdapter instanceof MaxNativeAdAdapter) {
            arrayList.add(MaxAdFormat.NATIVE);
        }
        return arrayList;
    }

    private List a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        ArrayList arrayList = new ArrayList();
        if (this.f16155r.equals("com.applovin.mediation.adapters.AppLovinMediationAdapter")) {
            c4 c4Var = new c4("com.google.android.gms.permission.AD_ID", "Please add\n<uses-permission android:name=\"com.google.android.gms.permission.AD_ID\" />\nto your AndroidManifest.xml", com.applovin.impl.sdk.k.o());
            if (c4Var.c()) {
                arrayList.add(c4Var);
            }
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "permissions", new JSONObject());
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                arrayList.add(new c4(next, jSONObject2.getString(next), com.applovin.impl.sdk.k.o()));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    private List a(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", null), null);
    }

    private List a(JSONObject jSONObject, String str, com.applovin.impl.sdk.k kVar) {
        JSONArray jSONArrayU = Z1.a.u("dependencies", jSONObject);
        JSONArray jSONArrayU2 = Z1.a.u("dependencies_v2", jSONObject);
        ArrayList arrayList = new ArrayList(jSONArrayU2.length() + jSONArrayU.length());
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new f1(jSONObject2, kVar));
            }
        }
        for (int i9 = 0; i9 < jSONArrayU2.length(); i9++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArrayU2, i9, (JSONObject) null);
            if (jSONObject3 != null && f1.a(str, JsonUtils.getString(jSONObject3, "min_adapter_version", null), JsonUtils.getString(jSONObject3, "max_adapter_version", null))) {
                arrayList.add(new f1(jSONObject3, kVar));
            }
        }
        return arrayList;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(v2 v2Var) {
        return this.f16154q.compareToIgnoreCase(v2Var.f16154q);
    }
}
