package B4;

import E4.C0413k;
import F0.C0464k;
import G0.w;
import L0.Q;
import android.util.Log;
import androidx.transition.InterfaceC0817v;
import androidx.transition.InterfaceC0818w;
import androidx.transition.x;
import b1.InterfaceC0833h;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.example.shortsky.modules.test.TestActivity;
import com.facebook.C;
import com.facebook.D;
import com.facebook.E;
import com.facebook.L;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C3012t;
import com.facebook.internal.InterfaceC3010q;
import com.facebook.internal.r;
import com.facebook.v;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.hjq.toast.Toaster;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p6.InterfaceC4215d;
import p6.q;
import y0.C4651m;
import y0.M;
import y6.O0;
import z6.C4745a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements OnAdInspectorClosedListener, l5.d, AppLovinSdk.SdkInitializationListener, PurchasesUpdatedListener, A0.k, A0.l, InterfaceC4215d, InterfaceC3010q, InterfaceC0818w, InterfaceC0833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f485a;

    public /* synthetic */ b(int i7) {
        this.f485a = i7;
    }

    @Override // p6.InterfaceC4215d
    public Object a(Ba.d dVar) {
        switch (this.f485a) {
            case 7:
                return TransportRegistrar.lambda$getComponents$0(dVar);
            case 8:
                return TransportRegistrar.lambda$getComponents$1(dVar);
            case 9:
                return TransportRegistrar.lambda$getComponents$2(dVar);
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$5(dVar);
            case 13:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(dVar);
            case 17:
                Set setF = dVar.f(q.a(V6.a.class));
                V6.c cVar = V6.c.f7950c;
                if (cVar == null) {
                    synchronized (V6.c.class) {
                        try {
                            cVar = V6.c.f7950c;
                            if (cVar == null) {
                                cVar = new V6.c(0);
                                V6.c.f7950c = cVar;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return new V6.b(setF, cVar);
            case 18:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(dVar);
            case 19:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(dVar);
            case 20:
                return FirebaseSessionsRegistrar.getComponents$lambda$2(dVar);
            case 21:
                return FirebaseSessionsRegistrar.getComponents$lambda$3(dVar);
            case 22:
                return FirebaseSessionsRegistrar.getComponents$lambda$4(dVar);
        }
    }

    @Override // l5.d
    public Object apply(Object obj) {
        C6.a.f950b.getClass();
        return C4745a.f39938a.B((O0) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // androidx.transition.InterfaceC0818w
    public void b(InterfaceC0817v interfaceC0817v, x xVar, boolean z3) {
        switch (this.f485a) {
            case 24:
                interfaceC0817v.b(xVar);
                break;
            case 25:
                interfaceC0817v.e(xVar);
                break;
            case 26:
                interfaceC0817v.f(xVar);
                break;
            case 27:
                interfaceC0817v.a();
                break;
            default:
                interfaceC0817v.c();
                break;
        }
    }

    @Override // A0.l
    public void c(Object obj, C4651m c4651m) {
        if (obj != null) {
            throw new ClassCastException();
        }
        w.lambda$new$0(null, c4651m);
    }

    public void d(Object obj) {
        ((Q) obj).f5105b.getClass();
    }

    @Override // b1.InterfaceC0833h
    public boolean evaluate(int i7, int i9, int i10, int i11, int i12) {
        return false;
    }

    @Override // com.facebook.internal.InterfaceC3010q
    public void f(boolean z3) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        int i7 = 0;
        int i9 = 1;
        switch (this.f485a) {
            case 12:
                if (z3) {
                    J4.d dVar = J4.d.f4355a;
                    if (Y4.a.b(J4.d.class)) {
                        return;
                    }
                    try {
                        J4.d.f4360f.set(true);
                        return;
                    } catch (Throwable th) {
                        Y4.a.a(J4.d.class, th);
                        return;
                    }
                }
                J4.d dVar2 = J4.d.f4355a;
                if (Y4.a.b(J4.d.class)) {
                    return;
                }
                try {
                    J4.d.f4360f.set(false);
                    return;
                } catch (Throwable th2) {
                    Y4.a.a(J4.d.class, th2);
                    return;
                }
            case 13:
            default:
                if (z3) {
                    AtomicBoolean atomicBoolean = W4.c.f8099a;
                    synchronized (W4.c.class) {
                        if (Y4.a.b(W4.c.class)) {
                            return;
                        }
                        try {
                            if (W4.c.f8099a.getAndSet(true)) {
                                return;
                            }
                            v vVar = v.f19952a;
                            if (L.c()) {
                                W4.c.a();
                            }
                            int i10 = W4.a.f8093a;
                            if (!Y4.a.b(W4.a.class)) {
                                try {
                                    W4.a.f8094b.scheduleWithFixedDelay(W4.a.f8096d, 0L, 500, TimeUnit.MILLISECONDS);
                                } catch (Throwable th3) {
                                    Y4.a.a(W4.a.class, th3);
                                }
                            }
                            break;
                        } catch (Throwable th4) {
                            Y4.a.a(W4.c.class, th4);
                        }
                        return;
                    }
                }
                return;
            case 14:
                if (z3) {
                    synchronized (X4.a.f8311b) {
                        v vVar2 = v.f19952a;
                        if (L.c()) {
                            Z5.e.B();
                        }
                        if (X4.a.f8312c != null) {
                            Log.w("X4.a", "Already enabled!");
                        } else {
                            X4.a aVar = new X4.a(Thread.getDefaultUncaughtExceptionHandler());
                            X4.a.f8312c = aVar;
                            Thread.setDefaultUncaughtExceptionHandler(aVar);
                        }
                    }
                    C3012t c3012t = C3012t.f19738a;
                    if (C3012t.b(r.CrashShield)) {
                        T8.a.f7603b = true;
                        if (L.c() && !com.facebook.internal.L.B()) {
                            File fileA0 = Yb.d.a0();
                            if (fileA0 == null) {
                                fileArrListFiles = new File[0];
                            } else {
                                fileArrListFiles = fileA0.listFiles(new B6.b(4));
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            int length = fileArrListFiles.length;
                            int i11 = 0;
                            while (i11 < length) {
                                File file = fileArrListFiles[i11];
                                i11++;
                                V4.d dVarZ = U8.b.z(file);
                                if (dVarZ.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", dVarZ.toString());
                                        String str = C.j;
                                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                        String str2 = String.format("%s/instruments", Arrays.copyOf(new Object[]{v.b()}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                                        arrayList.add(Rb.c.L(null, str2, jSONObject, new V4.a(dVarZ, i7)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                E requests = new E(arrayList);
                                String str3 = C.j;
                                Intrinsics.checkNotNullParameter(requests, "requests");
                                AbstractC3003j.i(requests);
                                new D(requests).executeOnExecutor(v.c(), new Void[0]);
                            }
                        }
                        Y4.a.f8629b = true;
                    }
                    C3012t c3012t2 = C3012t.f19738a;
                    C3012t.b(r.ThreadCheck);
                    return;
                }
                return;
            case 15:
                if (z3) {
                    v vVar3 = v.f19952a;
                    if (!L.c() || com.facebook.internal.L.B()) {
                        return;
                    }
                    File fileA02 = Yb.d.a0();
                    if (fileA02 == null) {
                        fileArrListFiles2 = new File[0];
                    } else {
                        fileArrListFiles2 = fileA02.listFiles(new B6.b(5));
                        Intrinsics.checkNotNullExpressionValue(fileArrListFiles2, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int length2 = fileArrListFiles2.length;
                    int i12 = 0;
                    while (i12 < length2) {
                        File file2 = fileArrListFiles2[i12];
                        i12++;
                        Intrinsics.checkNotNullParameter(file2, "file");
                        Z4.a aVar2 = new Z4.a();
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "file.name");
                        aVar2.f8761a = name;
                        JSONObject jSONObjectH0 = Yb.d.h0(name);
                        if (jSONObjectH0 != null) {
                            aVar2.f8763c = Long.valueOf(jSONObjectH0.optLong(CampaignEx.JSON_KEY_TIMESTAMP, 0L));
                            aVar2.f8762b = jSONObjectH0.optString("error_message", null);
                        }
                        if (aVar2.f8762b != null && aVar2.f8763c != null) {
                            arrayList2.add(aVar2);
                        }
                    }
                    K9.q.n0(arrayList2, new B6.a(10));
                    JSONArray jSONArray = new JSONArray();
                    while (i7 < arrayList2.size() && i7 < 1000) {
                        jSONArray.put(arrayList2.get(i7));
                        i7++;
                    }
                    Yb.d.k0("error_reports", jSONArray, new V4.a(arrayList2, i9));
                    return;
                }
                return;
        }
    }

    @Override // A0.k
    public void invoke(Object obj) {
        M m3 = (M) obj;
        switch (this.f485a) {
            case 4:
                m3.onSeekProcessed();
                break;
            default:
                m3.onPlayerError(new C0464k(2, 1003, new A0.f("Player release timed out.")));
                break;
        }
    }

    @Override // com.google.android.gms.ads.OnAdInspectorClosedListener
    public void onAdInspectorClosed(AdInspectorError adInspectorError) {
        int i7 = TestActivity.f19376e;
        Toaster.show((CharSequence) ("code: " + (adInspectorError != null ? Integer.valueOf(adInspectorError.getCode()) : null) + ", message: " + (adInspectorError != null ? adInspectorError.getMessage() : null)));
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List list) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        y2.g.a(AbstractC3879d.k(billingResult.getResponseCode(), "purchasesUpdatedListener : "));
        if (billingResult.getResponseCode() != 0 || list == null) {
            C0413k.f2279e.invoke(String.valueOf(billingResult.getResponseCode()));
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            W9.l lVar = C0413k.f2278d;
            Intrinsics.checkNotNull(purchase);
            lVar.invoke(purchase);
        }
    }

    @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
    public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
        y2.g.a("max init " + appLovinSdkConfiguration);
    }
}
