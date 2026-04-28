package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.maxadapter.BuildConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f23141a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static List<Throwable> f23143c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f23142b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<g0> f23144d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<i0> f23145e = new CopyOnWriteArrayList();

    public static class a extends a7 {
        @Override // com.kwai.network.a.a7
        public void a() {
            e0 e0Var = (e0) ServiceManager.get(e0.class);
            Boolean boolValueOf = e0Var != null ? Boolean.valueOf(e0Var.a((h0) d5.SWITCH_ENABLE_CRASH_GATHER, true)) : null;
            gc.a("SwitchKeyConstants", "enable_crash_gather:" + boolValueOf);
            if (boolValueOf != null ? boolValueOf.booleanValue() : true) {
                gc.a("AdExceptionCollectorHelper", "init");
                y7.a(qp.a());
                qp.f23142b.set(true);
                List<Throwable> list = qp.f23143c;
                if (list == null) {
                    return;
                }
                Iterator<Throwable> it = list.iterator();
                while (it.hasNext()) {
                    y7.b(it.next());
                }
                qp.f23143c.clear();
                qp.f23143c = null;
            }
        }
    }

    public static /* synthetic */ void a(int i7, ExceptionMessage exceptionMessage) {
        if (i7 == 1 || i7 == 3 || i7 == 4) {
            gc.a("AdExceptionCollectorHelper", "onOccurred crashType=" + i7);
        }
        Iterator<i0> it = f23145e.iterator();
        while (it.hasNext()) {
            it.next().a(i7, exceptionMessage.f24048a);
        }
    }

    public static synchronized void a(Context context) {
        if (context != null) {
            if (!f23142b.get() && !f23141a) {
                f23141a = true;
                C3139f.a(new a());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0166  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0166 -> B:44:0x0168). Please report as a decompilation issue!!! */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.a.z7 a() {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.qp.a():com.kwai.network.a.z7");
    }

    public static /* synthetic */ l8 a(IKwaiAdSDK iKwaiAdSDK, Context context, int i7, int i9) {
        l8 l8Var = new l8();
        l8Var.a(a8.f21724g, (Object) UUID.randomUUID().toString());
        l8Var.a("mKsadAppId", iKwaiAdSDK.getAppId());
        l8Var.a("mKsadAppName", iKwaiAdSDK.getAppName());
        l8Var.a("mKsadAppPackageName", context.getPackageName());
        l8Var.a("mKsadAppVersion", C3139f.a(context));
        l8Var.a("mKsadSdkName", "com.kwai.network.sdk");
        l8Var.a("mKsadSdkVersion", BuildConfig.VERSION_NAME);
        l8Var.a("mKsadSdKVersionCode", Integer.valueOf(BuildConfig.VERSION_CODE));
        l8Var.a("mKsadSdkType", Integer.valueOf(i7));
        for (g0 g0Var : f23144d) {
            String strA = g0Var.a();
            JSONObject jSONObjectB = g0Var.b();
            if (strA != null && jSONObjectB != null) {
                l8Var.a(g0Var.a(), g0Var.b());
            }
        }
        return l8Var;
    }

    public static void a(Throwable th) {
        gc.a(th);
        if (!f23142b.get()) {
            if (f23143c == null) {
                f23143c = new CopyOnWriteArrayList();
            }
            f23143c.add(th);
            return;
        }
        y7.b(th);
    }
}
