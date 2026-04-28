package j5;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;
import y6.u0;

/* JADX INFO: renamed from: j5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3707c implements PAGSdk.PAGInitCallback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C3707c f33416f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33417a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33418b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f33419c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f33420d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3705a f33421e = new C3705a();

    public final void a(Context context, String str, InterfaceC3706b interfaceC3706b) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorG = u0.g(101, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
            Log.w(PangleMediationAdapter.TAG, adErrorG.toString());
            interfaceC3706b.a(adErrorG);
            return;
        }
        boolean z3 = this.f33417a;
        ArrayList arrayList = this.f33419c;
        if (z3) {
            arrayList.add(interfaceC3706b);
            return;
        }
        if (this.f33418b) {
            interfaceC3706b.b();
            return;
        }
        this.f33417a = true;
        arrayList.add(interfaceC3706b);
        this.f33421e.getClass();
        PAGConfig pAGConfigBuild = new PAGConfig.Builder().appId(str).setAdxId("207").setGDPRConsent(PangleMediationAdapter.getGDPRConsent()).setUserData("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"7.3.0.5.0\"}]").build();
        this.f33420d.getClass();
        PAGSdk.init(context, pAGConfigBuild, this);
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public final void fail(int i7, String str) {
        this.f33417a = false;
        this.f33418b = false;
        AdError adErrorQ = u0.q(i7, str);
        ArrayList arrayList = this.f33419c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC3706b) it.next()).a(adErrorQ);
        }
        arrayList.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public final void success() {
        this.f33417a = false;
        this.f33418b = true;
        ArrayList arrayList = this.f33419c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC3706b) it.next()).b();
        }
        arrayList.clear();
    }
}
