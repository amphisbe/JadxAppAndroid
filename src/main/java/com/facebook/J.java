package com.facebook;

import android.os.Bundle;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C2996c;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.ttvideoengine.EngineAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19439b;

    public /* synthetic */ J(long j, int i7) {
        this.f19438a = i7;
        this.f19439b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.f19439b;
        switch (this.f19438a) {
            case 0:
                if (!Y4.a.b(L.class)) {
                    try {
                        if (L.f19449f.a()) {
                            com.facebook.internal.A a3 = com.facebook.internal.A.f19612a;
                            com.facebook.internal.x xVarH = com.facebook.internal.A.h(v.b(), false);
                            if (xVarH != null && xVarH.f19758g) {
                                C2996c c2996cB = AbstractC3003j.b(v.a());
                                String strA = (c2996cB == null || c2996cB.a() == null) ? null : c2996cB.a();
                                if (strA != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("advertiser_id", strA);
                                    bundle.putString("fields", "auto_event_setup_enabled");
                                    String str = C.j;
                                    C cK = Rb.c.K(null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, null);
                                    Intrinsics.checkNotNullParameter(bundle, "<set-?>");
                                    cK.f19389d = bundle;
                                    JSONObject jSONObject = cK.c().f19416b;
                                    if (jSONObject != null) {
                                        K k = L.f19450g;
                                        k.f19442c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                        k.f19443d = j;
                                        L.f19444a.m(k);
                                    }
                                }
                            }
                        }
                        L.f19446c.set(false);
                    } catch (Throwable th) {
                        Y4.a.a(L.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                EngineAdapter.lambda$startDeviceIdExecutor$1(j);
                break;
        }
    }
}
