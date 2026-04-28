package T4;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.facebook.internal.A;
import com.facebook.internal.I;
import com.facebook.internal.x;
import com.facebook.v;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7579a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f7580b = new HashMap();

    public static final void a(String str) {
        if (Y4.a.b(b.class)) {
            return;
        }
        try {
            f7579a.b(str);
        } catch (Throwable th) {
            Y4.a.a(b.class, th);
        }
    }

    public static final boolean c() {
        if (Y4.a.b(b.class)) {
            return false;
        }
        try {
            A a3 = A.f19612a;
            x xVarB = A.b(v.b());
            if (xVarB != null) {
                return xVarB.f19754c.contains(I.Enabled);
            }
            return false;
        } catch (Throwable th) {
            Y4.a.a(b.class, th);
            return false;
        }
    }

    public final void b(String str) {
        if (Y4.a.b(this)) {
            return;
        }
        HashMap map = f7580b;
        try {
            NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) map.get(str);
            if (registrationListener != null) {
                Object systemService = v.a().getSystemService("servicediscovery");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
                }
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException unused) {
                    v vVar = v.f19952a;
                }
                map.remove(str);
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final boolean d(String str) {
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            HashMap map = f7580b;
            if (map.containsKey(str)) {
                return true;
            }
            v vVar = v.f19952a;
            String str2 = "fbsdk_" + Intrinsics.stringPlus("android-", u.Z("17.0.1", '.', '|')) + '_' + ((Object) str);
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = v.a().getSystemService("servicediscovery");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
            }
            a aVar = new a(str2, str);
            map.put(str, aVar);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
            return true;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }
}
