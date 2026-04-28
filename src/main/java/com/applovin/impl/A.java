package com.applovin.impl;

import android.net.Uri;
import androidx.arch.core.util.Function;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.OnAttributionChangedListener;
import com.adjust.sdk.OnDeferredDeeplinkResponseListener;
import com.applovin.impl.h3;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.example.shortsky.App;
import com.facebook.internal.C3012t;
import com.facebook.internal.InterfaceC3010q;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Function, h3.a, O8.b, O8.a, OnAttributionChangedListener, OnDeferredDeeplinkResponseListener, InterfaceC3010q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13365a;

    public /* synthetic */ A(int i7) {
        this.f13365a = i7;
    }

    @Override // com.applovin.impl.h3.a
    public Object a(Object obj) {
        return j3.a((Long) obj);
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        v4 v4Var = (v4) obj;
        switch (this.f13365a) {
            case 0:
                return a3.a(v4Var);
            case 1:
            default:
                return AppLovinNativeAdImpl.lambda$getDirectDownloadParameters$4(v4Var);
            case 2:
                return q2.f(v4Var);
            case 3:
                return q2.b(v4Var);
            case 4:
                return q2.g(v4Var);
            case 5:
                return q2.d(v4Var);
            case 6:
                return q2.e(v4Var);
            case 7:
                return com.applovin.impl.sdk.ad.b.s(v4Var);
            case 8:
                return com.applovin.impl.sdk.ad.b.r(v4Var);
            case 9:
                return com.applovin.impl.sdk.ad.b.o(v4Var);
            case 10:
                return com.applovin.impl.sdk.ad.b.m(v4Var);
            case 11:
                return com.applovin.impl.sdk.ad.b.h(v4Var);
            case 12:
                return com.applovin.impl.sdk.ad.b.k(v4Var);
            case 13:
                return com.applovin.impl.sdk.ad.b.n(v4Var);
        }
    }

    @Override // com.facebook.internal.InterfaceC3010q
    public void f(boolean z3) {
        int i7 = 0;
        switch (this.f13365a) {
            case 19:
                if (z3 && com.facebook.L.c()) {
                    C3012t c3012t = C3012t.f19738a;
                    C3012t.a(new B4.b(14), com.facebook.internal.r.CrashReport);
                    C3012t.a(new B4.b(15), com.facebook.internal.r.ErrorReport);
                    C3012t.a(new B4.b(16), com.facebook.internal.r.AnrReport);
                    break;
                }
                break;
            case 20:
                if (z3 && !Y4.a.b(com.facebook.appevents.n.class)) {
                    try {
                        com.facebook.internal.A a3 = com.facebook.internal.A.f19612a;
                        com.facebook.appevents.m callback = new com.facebook.appevents.m();
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        com.facebook.internal.A.f19616e.add(callback);
                        com.facebook.internal.A.d();
                    } catch (Throwable th) {
                        Y4.a.a(com.facebook.appevents.n.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 21:
                if (z3) {
                    com.facebook.v.f19961l = true;
                }
                break;
            case 22:
                if (z3) {
                    com.facebook.v.f19962m = true;
                }
                break;
            case 23:
                if (z3) {
                    com.facebook.v.f19963n = true;
                }
                break;
            case 24:
                if (z3) {
                    Object obj = H4.b.class;
                    try {
                        if (!Y4.a.b(obj)) {
                            try {
                                com.facebook.v.c().execute(new H4.a(i7));
                            } catch (Exception unused) {
                                obj = com.facebook.v.f19952a;
                            }
                            break;
                        }
                    } catch (Throwable th2) {
                        Y4.a.a(obj, th2);
                        return;
                    }
                }
                break;
            case 25:
                if (z3) {
                    N4.g gVar = N4.g.f5941a;
                    if (!Y4.a.b(N4.g.class)) {
                        try {
                            N4.g.f5941a.a();
                            HashSet hashSet = N4.g.f5943c;
                            if (hashSet == null || hashSet.isEmpty()) {
                                HashMap map = N4.g.f5944d;
                                if (map != null) {
                                    if (map.isEmpty()) {
                                    }
                                }
                                N4.g.f5942b = false;
                            }
                            N4.g.f5942b = true;
                        } catch (Throwable th3) {
                            Y4.a.a(N4.g.class, th3);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 26:
                if (z3) {
                    com.facebook.H h9 = com.facebook.H.f19426d;
                    try {
                        com.facebook.C c5 = new com.facebook.C(null, Intrinsics.stringPlus(com.facebook.v.b(), "/cloudbridge_settings"), null, com.facebook.G.f19420a, new I4.c(i7));
                        B8.c cVar = com.facebook.internal.E.f19623c;
                        B8.c.p(h9, "I4.d", " \n\nCreating Graph Request: \n=============\n%s\n\n ", c5);
                        c5.d();
                    } catch (JSONException e2) {
                        B8.c cVar2 = com.facebook.internal.E.f19623c;
                        B8.c.p(h9, "I4.d", " \n\nGraph Request Exception: \n=============\n%s\n\n ", y6.u0.J(e2));
                        return;
                    }
                }
                break;
            case 27:
                if (z3) {
                    R4.b bVar = R4.b.f6959a;
                    if (!Y4.a.b(R4.b.class)) {
                        try {
                            R4.b.f6960b = true;
                            R4.b.f6959a.b();
                        } catch (Throwable th4) {
                            Y4.a.a(R4.b.class, th4);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 28:
                if (z3) {
                    P4.e eVar = P4.e.f6345a;
                    if (!Y4.a.b(P4.e.class)) {
                        try {
                            com.facebook.internal.L.M(new H4.a(6));
                        } catch (Throwable th5) {
                            Y4.a.a(P4.e.class, th5);
                            return;
                        }
                        break;
                    }
                }
                break;
            default:
                if (z3) {
                    L4.b bVar2 = L4.b.f5313a;
                    if (!Y4.a.b(L4.b.class)) {
                        try {
                            L4.b.f5314b = true;
                            L4.b.f5313a.a();
                        } catch (Throwable th6) {
                            Y4.a.a(L4.b.class, th6);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.adjust.sdk.OnDeferredDeeplinkResponseListener
    public boolean launchReceivedDeeplink(Uri uri) {
        boolean z3 = App.f19202a;
        String msg = "设置延迟深度链接回传 " + uri;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        return false;
    }

    @Override // com.adjust.sdk.OnAttributionChangedListener
    public void onAttributionChanged(AdjustAttribution ab2) {
        boolean z3 = App.f19202a;
        String msg = "发生归因变化时触发函数 " + ab2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        Intrinsics.checkNotNull(ab2);
        Intrinsics.checkNotNullParameter(ab2, "ab");
        E4.b0 b0Var = E4.b0.f2232a;
        if (E4.b0.l()) {
            J4.i.u(ab2);
        } else {
            J4.i.f4381a = ab2;
        }
    }
}
