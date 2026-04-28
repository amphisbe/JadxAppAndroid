package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.C1084a0;
import com.applovin.impl.j2;
import com.applovin.impl.n6;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v2;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class e3 extends k2 implements AppLovinCommunicatorSubscriber, C1084a0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List f13848A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List f13849B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List f13850C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f13851D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List f13852E;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.applovin.impl.sdk.k f13853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f13854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f13855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f13856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f13857i;
    private String j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f13858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f13859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final StringBuilder f13860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicBoolean f13861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f13863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f13864r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f13865s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f13866t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f13867u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f13868v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f13869w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f13870x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f13871y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f13872z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13873a;

        static {
            int[] iArr = new int[C1084a0.b.values().length];
            f13873a = iArr;
            try {
                iArr[C1084a0.b.APP_DETAILS_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13873a[C1084a0.b.INVALID_DEVELOPER_URI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13873a[C1084a0.b.APPADSTXT_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13873a[C1084a0.b.MISSING_APPLOVIN_ENTRIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13873a[C1084a0.b.MISSING_NON_APPLOVIN_ENTRIES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        AD_UNITS,
        SELECT_LIVE_NETWORKS,
        SELECT_TEST_MODE_NETWORKS,
        INITIALIZATION_AD_UNITS,
        COUNT
    }

    public enum c {
        SUCCESS,
        WARNING,
        ERROR
    }

    public enum d {
        CMP,
        NETWORK_CONSENT_STATUSES,
        DO_NOT_SELL,
        COUNT
    }

    public enum e {
        APP_INFO,
        MAX,
        PRIVACY,
        ADS,
        INCOMPLETE_NETWORKS,
        MICRO_SDK_PARTNER_NETWORKS,
        COMPLETED_NETWORKS,
        MISSING_NETWORKS,
        COUNT
    }

    public e3(Context context) {
        super(context);
        this.f13860n = new StringBuilder("");
        this.f13861o = new AtomicBoolean();
        this.f13863q = new ArrayList();
        this.f13864r = new ArrayList();
        this.f13865s = new ArrayList();
        this.f13866t = new ArrayList();
        this.f13867u = new ArrayList();
        this.f13868v = new ArrayList();
        this.f13869w = new ArrayList();
        this.f13870x = new ArrayList();
        this.f13871y = new ArrayList();
        this.f13872z = new ArrayList();
        this.f13848A = new ArrayList();
        this.f13849B = new ArrayList();
        this.f13850C = new ArrayList();
        this.f13851D = new ArrayList();
        this.f13852E = new ArrayList();
    }

    private List g() {
        boolean zC = this.f13853e.s0().c();
        List listB = this.f13853e.s0().b();
        return zC ? a((String) null, a(listB, false)) : a(a(listB, true), (String) null);
    }

    private List j() {
        String str;
        ArrayList arrayList = new ArrayList(7);
        try {
            str = this.f14214a.getPackageManager().getPackageInfo(this.f14214a.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        arrayList.add(j2.a().d("Package Name").c(this.f14214a.getPackageName()).a());
        j2.b bVarD = j2.a().d("App Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(bVarD.c(str).a());
        arrayList.add(j2.a().d("OS").c(a7.d()).a());
        arrayList.add(j2.a().d("Account").c(StringUtils.isValidString(this.f13858l) ? this.f13858l : "None").a());
        arrayList.add(j2.a().d("Mediation Provider").c(StringUtils.isValidString(this.f13853e.V()) ? this.f13853e.V() : "None").a());
        arrayList.add(j2.a().d("OM SDK Version").c(this.f13853e.d0().c()).a());
        arrayList.add(a(com.applovin.impl.sdk.k.F0()));
        return arrayList;
    }

    private j2 l() {
        String strD = this.f13853e.r0().d();
        boolean zIsValidString = StringUtils.isValidString(strD);
        boolean zIsValidString2 = StringUtils.isValidString(this.f13853e.r0().j());
        j2.b bVarD = j2.a(j2.c.DETAIL).d("CMP (Consent Management Platform)");
        if (!zIsValidString) {
            strD = zIsValidString2 ? "Unknown" : "None";
        }
        j2.b bVarC = bVarD.c(strD);
        if (this.f13859m) {
            bVarC.a(true);
            if (zIsValidString2) {
                bVarC.a(this.f14214a);
            } else {
                bVarC.b("TC Data Not Found");
                bVarC.a("By January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
                boolean z3 = this.f13853e.w().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
                bVarC.a(z3 ? R.drawable.applovin_ic_x_mark : R.drawable.applovin_ic_warning);
                bVarC.b(AbstractC1100i0.a(z3 ? R.color.applovin_sdk_xmarkColor : R.color.applovin_sdk_warningColor, this.f14214a));
            }
        }
        return bVarC.a();
    }

    private j2 m() {
        return j2.a().d("MAX Terms and Privacy Policy Flow").a(this.f14214a).a(true).a();
    }

    private j2 n() {
        boolean zHasSupportedCmp = this.f13853e.t().hasSupportedCmp();
        return j2.a().d("Google UMP SDK").a(zHasSupportedCmp ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark).b(AbstractC1100i0.a(zHasSupportedCmp ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.f14214a)).b("Google UMP SDK").a("In order to use MAX Terms and Privacy Policy Flow, you must add the Google User Messaging Platform SDK as a dependency.\n\nFor more details, see:\nhttps://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow").a(!zHasSupportedCmp).a();
    }

    private List q() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(j2.a().d("SDK Version").c(AppLovinSdk.VERSION).a());
        String str = (String) this.f13853e.a(l4.f14272B3);
        j2.b bVarD = j2.a().d("Plugin Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(bVarD.c(str).a());
        arrayList.add(e());
        if (this.f13853e.H0()) {
            String strA = a7.a(this.f13853e.n0());
            arrayList.add(b("Unity Version", StringUtils.isValidString(strA) ? strA : "None"));
        }
        if (this.f13853e.y().j()) {
            arrayList.add(m());
            arrayList.add(n());
        } else if (this.f13853e.y().l()) {
            arrayList.add(u());
        }
        return arrayList;
    }

    private j2 r() {
        return j2.a().d("Network Consent Statuses").a(this.f14214a).a(true).a();
    }

    private List s() {
        ArrayList arrayList = new ArrayList(d.COUNT.ordinal());
        arrayList.add(l());
        if (StringUtils.isValidString(this.f13853e.r0().j())) {
            arrayList.add(r());
        } else {
            arrayList.add(new f4(AbstractC1106l0.b(), false, this.f14214a));
        }
        arrayList.add(new f4(AbstractC1106l0.a(), true, this.f14214a));
        return arrayList;
    }

    private j2 u() {
        return j2.a().d("Terms Flow").a(R.drawable.applovin_ic_x_mark).b(AbstractC1100i0.a(R.color.applovin_sdk_xmarkColor, this.f14214a)).b("Terms Flow has been replaced").a(this.f13853e.y().g()).a(true).a();
    }

    private void z() {
        StringBuilder sb2 = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        sb2.append("\n========== APP INFO ==========");
        sb2.append("\nDev Build - " + a7.c(this.f13853e));
        sb2.append("\nTest Mode - ".concat(this.f13853e.s0().c() ? "enabled" : "disabled"));
        sb2.append("\nTarget SDK - " + this.f13853e.B().D().get("target_sdk"));
        sb2.append("\n========== MAX ==========");
        String str = AppLovinSdk.VERSION;
        String str2 = (String) this.f13853e.a(l4.f14272B3);
        String strB = C1099i.b();
        sb2.append("\nSDK Version - " + str);
        StringBuilder sb3 = new StringBuilder("\nPlugin Version - ");
        if (!StringUtils.isValidString(str2)) {
            str2 = "None";
        }
        sb3.append(str2);
        sb2.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder("\nAd Review Version - ");
        if (!StringUtils.isValidString(strB)) {
            strB = "Disabled";
        }
        sb4.append(strB);
        sb2.append(sb4.toString());
        if (this.f13853e.H0()) {
            String strA = a7.a(this.f13853e.n0());
            StringBuilder sb5 = new StringBuilder("\nUnity Version - ");
            sb5.append(StringUtils.isValidString(strA) ? strA : "None");
            sb2.append(sb5.toString());
        }
        sb2.append("\n========== PRIVACY ==========");
        sb2.append(AbstractC1106l0.a(this.f14214a));
        sb2.append(this.f13853e.y().e());
        sb2.append("\n========== CMP (CONSENT MANAGEMENT PLATFORM) ==========");
        sb2.append(this.f13853e.r0().i());
        sb2.append("\n========== NETWORK CONSENT STATUSES ==========");
        Iterator it = d().iterator();
        while (it.hasNext()) {
            sb2.append(((n6) it.next()).e());
        }
        sb2.append("\n========== NETWORKS ==========");
        Iterator it2 = this.f13864r.iterator();
        while (it2.hasNext()) {
            a(sb2, ((v2) it2.next()).j());
        }
        Iterator it3 = this.f13865s.iterator();
        while (it3.hasNext()) {
            a(sb2, ((v2) it3.next()).j());
        }
        Iterator it4 = this.f13863q.iterator();
        while (it4.hasNext()) {
            a(sb2, ((v2) it4.next()).j());
        }
        sb2.append("\n========== AD UNITS ==========");
        Iterator it5 = this.f13855g.iterator();
        while (it5.hasNext()) {
            a(sb2, ((C1107m) it5.next()).e());
        }
        sb2.append("\n========== END ==========");
        com.applovin.impl.sdk.o.g("MediationDebuggerListAdapter", sb2.toString());
        this.f13860n.append(sb2.toString());
    }

    public boolean a(j2 j2Var) {
        if (j2Var.k() == null) {
            return false;
        }
        return "MAX Terms and Privacy Policy Flow".equals(j2Var.k().toString());
    }

    public void b(boolean z3) {
        this.f13862p = z3;
    }

    @Override // com.applovin.impl.k2
    public List c(int i7) {
        return i7 == e.APP_INFO.ordinal() ? this.f13870x : i7 == e.MAX.ordinal() ? this.f13871y : i7 == e.PRIVACY.ordinal() ? this.f13872z : i7 == e.ADS.ordinal() ? this.f13848A : i7 == e.INCOMPLETE_NETWORKS.ordinal() ? this.f13849B : i7 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal() ? this.f13850C : i7 == e.COMPLETED_NETWORKS.ordinal() ? this.f13851D : this.f13852E;
    }

    public List d() {
        ArrayList<n6> arrayList = new ArrayList();
        Iterator it = this.f13854f.iterator();
        while (it.hasNext()) {
            arrayList.add(((v2) it.next()).t());
        }
        String strK = this.f13853e.r0().k();
        if (strK != null) {
            String strC = this.f13853e.r0().c();
            for (n6 n6Var : arrayList) {
                if (n6Var.f() == n6.a.TCF_VENDOR && n6Var.d() != null) {
                    n6Var.a(Boolean.valueOf(p6.a(strK, n6Var.d().intValue() - 1)));
                } else if (n6Var.f() == n6.a.ATP_NETWORK && n6Var.d() != null) {
                    n6Var.a(p6.a(n6Var.d().intValue(), strC));
                }
            }
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((n6) it2.next()).a(null);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.k2
    public j2 e(int i7) {
        return i7 == e.APP_INFO.ordinal() ? new j4("APP INFO") : i7 == e.MAX.ordinal() ? new j4("MAX") : i7 == e.PRIVACY.ordinal() ? new j4("PRIVACY") : i7 == e.ADS.ordinal() ? new j4("ADS") : i7 == e.INCOMPLETE_NETWORKS.ordinal() ? new j4("INCOMPLETE SDK INTEGRATIONS") : i7 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal() ? new j4("APPLOVIN MICRO SDK PARTNERS") : i7 == e.COMPLETED_NETWORKS.ordinal() ? new j4("COMPLETED SDK INTEGRATIONS") : new j4("MISSING SDK INTEGRATIONS");
    }

    public List f() {
        return this.f13855g;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    public String h() {
        return this.k;
    }

    public String i() {
        return this.j;
    }

    public List k() {
        return this.f13867u;
    }

    public List o() {
        return this.f13856h;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f13872z = s();
            c();
            return;
        }
        if ("network_sdk_version_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f13849B = a(this.f13863q);
            this.f13850C = a(this.f13864r);
            this.f13851D = a(this.f13865s);
            c();
            return;
        }
        if ("live_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f13848A = a(a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("live_networks"), true), (String) null);
            c();
        } else if ("test_mode_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f13848A = a((String) null, a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("test_mode_networks"), false));
            c();
        }
    }

    public String p() {
        return this.f13860n.toString();
    }

    public com.applovin.impl.sdk.k t() {
        return this.f13853e;
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.f13861o.get() + "}";
    }

    public List v() {
        return this.f13869w;
    }

    public List w() {
        return this.f13868v;
    }

    public boolean x() {
        return this.f13862p;
    }

    public boolean y() {
        return this.f13861o.get();
    }

    @Override // com.applovin.impl.k2
    public int b() {
        return e.COUNT.ordinal();
    }

    private void b(List list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1109n c1109nF = ((C1107m) it.next()).f();
            Iterator it2 = c1109nF.a().iterator();
            while (it2.hasNext()) {
                hashSet.add(((v7) it2.next()).b());
            }
            Iterator it3 = c1109nF.e().iterator();
            while (it3.hasNext()) {
                hashSet2.add(((v7) it3.next()).b());
            }
        }
        this.f13867u = new ArrayList(hashSet);
        this.f13868v = new ArrayList(hashSet2);
        Collections.sort(this.f13867u);
        Collections.sort(this.f13868v);
    }

    public void a(List list, List list2, List list3, List list4, String str, String str2, String str3, boolean z3, com.applovin.impl.sdk.k kVar) {
        this.f13853e = kVar;
        this.f13854f = list;
        this.f13855g = list2;
        this.f13856h = list3;
        this.f13857i = list4;
        this.j = str;
        this.k = str2;
        this.f13858l = str3;
        this.f13859m = z3;
        if (list != null && this.f13861o.compareAndSet(false, true)) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("MediationDebuggerListAdapter", "Populating networks...");
            }
            c(list);
            b(list2);
            d(this.f13865s);
            this.f13870x.addAll(j());
            this.f13871y.addAll(q());
            this.f13872z.addAll(s());
            this.f13848A.addAll(g());
            this.f13849B = a(this.f13863q);
            this.f13850C = a(this.f13864r);
            this.f13851D = a(this.f13865s);
            this.f13852E = a(this.f13866t);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add("privacy_setting_updated");
            arrayList.add("network_sdk_version_updated");
            arrayList.add("live_networks_updated");
            arrayList.add("test_mode_networks_updated");
            AppLovinCommunicator.getInstance(this.f14214a).subscribe(this, arrayList);
            z();
        }
        AppLovinSdkUtils.runOnUiThread(new M(this, 4));
    }

    @Override // com.applovin.impl.k2
    public int d(int i7) {
        if (i7 == e.APP_INFO.ordinal()) {
            return this.f13870x.size();
        }
        if (i7 == e.MAX.ordinal()) {
            return this.f13871y.size();
        }
        if (i7 == e.PRIVACY.ordinal()) {
            return this.f13872z.size();
        }
        if (i7 == e.ADS.ordinal()) {
            return this.f13848A.size();
        }
        if (i7 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.f13849B.size();
        }
        if (i7 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return this.f13850C.size();
        }
        if (i7 == e.COMPLETED_NETWORKS.ordinal()) {
            return this.f13851D.size();
        }
        return this.f13852E.size();
    }

    private j2 b(String str, String str2) {
        j2.b bVarD = j2.a().d(str);
        if (StringUtils.isValidString(str2)) {
            bVarD.c(str2);
        } else {
            bVarD.a(R.drawable.applovin_ic_x_mark);
            bVarD.b(AbstractC1100i0.a(R.color.applovin_sdk_xmarkColor, this.f14214a));
        }
        return bVarD.a();
    }

    private void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v2 v2Var = (v2) it.next();
            if (!v2Var.H()) {
                if (v2Var.q() != v2.a.INCOMPLETE_INTEGRATION && v2Var.q() != v2.a.INVALID_INTEGRATION) {
                    if (v2Var.q() == v2.a.COMPLETE) {
                        if (v2Var.z()) {
                            this.f13864r.add(v2Var);
                        } else {
                            this.f13865s.add(v2Var);
                        }
                    } else if (v2Var.q() == v2.a.MISSING) {
                        this.f13866t.add(v2Var);
                    }
                } else if (v2Var.z()) {
                    this.f13864r.add(v2Var);
                } else {
                    this.f13863q.add(v2Var);
                }
            }
        }
    }

    private j2 e() {
        String strI;
        j2.b bVarD = j2.a().d("Ad Review Version");
        String strB = C1099i.b();
        if (StringUtils.isValidString(strB)) {
            String strA = C1099i.a();
            if (!StringUtils.isValidString(strA) || strA.equals(this.f13853e.i0())) {
                strI = null;
            } else {
                strI = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your "), this.f13853e.H0() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated", " from the correct account.");
            }
        } else {
            strI = "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.";
        }
        if (strI != null) {
            bVarD.b("MAX Ad Review").a(strI).a(R.drawable.applovin_ic_x_mark).b(AbstractC1100i0.a(R.color.applovin_sdk_xmarkColor, this.f14214a)).a(true);
        } else {
            bVarD.c(strB);
        }
        return bVarD.a();
    }

    private j2 b(String str) {
        j2.b bVarA = j2.a();
        if (this.f13853e.s0().c()) {
            bVarA.a(this.f14214a);
        }
        j2.b bVarD = bVarA.d((StringUtils.isValidString(str) ? "" : "Select ").concat("Test Mode Network"));
        if (!this.f13853e.s0().c()) {
            str = "Enable";
        }
        return bVarD.c(str).c(-16776961).a("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").a(true).a();
    }

    private void d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v2 v2Var = (v2) it.next();
            if (v2Var.y() == v2.b.READY) {
                this.f13869w.add(v2Var);
            }
        }
    }

    @Override // com.applovin.impl.C1084a0.a
    public void a(C1130y c1130y, String str) {
        C1132z c1132z;
        String strA;
        c cVarA;
        c cVar;
        String strG;
        ArrayList arrayList = new ArrayList();
        for (C1132z c1132z2 : this.f13857i) {
            List list = (List) c1130y.a().get(c1132z2.b());
            if (list == null || !list.contains(c1132z2)) {
                this.f13853e.O();
                if (com.applovin.impl.sdk.o.a()) {
                    com.applovin.impl.sdk.o oVarO = this.f13853e.O();
                    StringBuilder sbC = AbstractC4428f.c(str, " is missing a required entry: ");
                    sbC.append(c1132z2.d());
                    oVarO.b("MediationDebuggerListAdapter", sbC.toString());
                }
                arrayList.add(c1132z2);
            }
        }
        if (arrayList.isEmpty()) {
            strG = AbstractC4549a.g("All required entries found at ", str, ".");
            cVar = c.SUCCESS;
        } else {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    c1132z = (C1132z) it.next();
                    if (c1132z.g()) {
                        break;
                    }
                } else {
                    c1132z = null;
                    break;
                }
            }
            if (c1132z != null) {
                C1084a0.b bVar = C1084a0.b.MISSING_APPLOVIN_ENTRIES;
                strA = a(bVar, str, c1132z.d());
                cVarA = a(bVar);
            } else {
                C1084a0.b bVar2 = C1084a0.b.MISSING_NON_APPLOVIN_ENTRIES;
                strA = a(bVar2, str, null);
                cVarA = a(bVar2);
            }
            String str2 = strA;
            cVar = cVarA;
            strG = str2;
        }
        this.f13871y.add(a(strG, cVar));
        c();
    }

    @Override // com.applovin.impl.C1084a0.a
    public void a(C1084a0.b bVar, String str) {
        if (bVar == C1084a0.b.APP_DETAILS_NOT_FOUND) {
            this.f13853e.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13853e.O().a("MediationDebuggerListAdapter", "Could not retrieve app details for this package name; app-ads.txt row will not show on the mediation debugger.");
                return;
            }
            return;
        }
        this.f13871y.add(a(a(bVar, str, null), a(bVar)));
        c();
    }

    private void a(StringBuilder sb2, String str) {
        String string = sb2.toString();
        if (str.length() + string.length() >= ((Integer) this.f13853e.a(l4.f14566r)).intValue()) {
            com.applovin.impl.sdk.o.g("MediationDebuggerListAdapter", string);
            this.f13860n.append(string);
            sb2.setLength(1);
        }
        sb2.append(str);
    }

    private List a(String str, String str2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(j2.a().d("View Ad Units (" + this.f13855g.size() + ")").a(this.f14214a).a(true).a());
        arrayList.add(a(str));
        arrayList.add(b(str2));
        if (!this.f13856h.isEmpty()) {
            arrayList.add(j2.a().d("Selective Init Ad Units (" + this.f13856h.size() + ")").a(this.f14214a).a(true).a());
        }
        arrayList.add(j2.a().d("Test Mode Enabled").c(String.valueOf(this.f13853e.s0().c())).a());
        return arrayList;
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new o3((v2) it.next(), this.f14214a));
        }
        return arrayList;
    }

    private j2 a(String str) {
        j2.b bVarA = j2.a();
        if (!this.f13853e.s0().c()) {
            bVarA.a(this.f14214a);
        }
        j2.b bVarD = bVarA.d((StringUtils.isValidString(str) ? "" : "Select ").concat("Live Network"));
        if (this.f13853e.s0().c()) {
            str = "Enable";
        }
        return bVarD.c(str).c(-16776961).a("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").a(true).a();
    }

    private j2 a(boolean z3) {
        return j2.a().d("Java 8").a(z3 ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark).b(AbstractC1100i0.a(z3 ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.f14214a)).b("Upgrade to Java 8").a("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://developers.applovin.com/en/android/overview/integration").a(!z3).a();
    }

    private j2 a(String str, c cVar) {
        int i7;
        int iA;
        if (cVar == c.SUCCESS) {
            i7 = R.drawable.applovin_ic_check_mark_bordered;
            iA = AbstractC1100i0.a(R.color.applovin_sdk_checkmarkColor, this.f14214a);
        } else if (cVar == c.WARNING) {
            i7 = R.drawable.applovin_ic_warning;
            iA = AbstractC1100i0.a(R.color.applovin_sdk_warningColor, this.f14214a);
        } else {
            i7 = R.drawable.applovin_ic_x_mark;
            iA = AbstractC1100i0.a(R.color.applovin_sdk_xmarkColor, this.f14214a);
        }
        return j2.a().d("app-ads.txt").a(i7).b(iA).b("app-ads.txt").a(str).a(true).a();
    }

    private String a(C1084a0.b bVar, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "app-ads.txt URL";
        }
        int i7 = a.f13873a[bVar.ordinal()];
        if (i7 == 1) {
            return "Could not retrieve app details from the Play Store for this package name. Check back once this app has been published on the Play Store.";
        }
        if (i7 == 2) {
            return "Unable to find a valid developer URL from the Play Store listing.";
        }
        if (i7 == 3) {
            return AbstractC4549a.g("Unable to find app-ads.txt file or parse entries of the file at ", str, ".\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        }
        if (i7 == 4) {
            return AbstractC4549a.i("Text file at ", str, " is missing the required AppLovin line:\n\n", str2, "\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        }
        if (i7 != 5) {
            return "";
        }
        return AbstractC4549a.g("Text file at ", str, " is missing some of the suggested lines.\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
    }

    private c a(C1084a0.b bVar) {
        int i7 = a.f13873a[bVar.ordinal()];
        if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
            return c.ERROR;
        }
        if (i7 != 5) {
            return c.ERROR;
        }
        return c.WARNING;
    }

    private String a(List list, boolean z3) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (z3) {
            for (m2 m2Var : this.f13867u) {
                if (list.equals(m2Var.b())) {
                    return m2Var.a();
                }
            }
            for (m2 m2Var2 : this.f13868v) {
                if (list.equals(m2Var2.b())) {
                    return m2Var2.a();
                }
            }
        } else {
            for (v2 v2Var : this.f13869w) {
                if (list.equals(v2Var.u())) {
                    return v2Var.g();
                }
            }
        }
        return String.join(",", list);
    }
}
