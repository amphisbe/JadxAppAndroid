package f2;

import android.content.Context;
import com.example.shortsky.App;

/* JADX INFO: renamed from: f2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3427a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3427a f31737a = new C3427a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static k f31738b;

    public static final k a(Context context) {
        k kVar = f31738b;
        if (kVar != null) {
            return kVar;
        }
        synchronized (f31737a) {
            try {
                k kVar2 = f31738b;
                if (kVar2 != null) {
                    return kVar2;
                }
                Object applicationContext = context.getApplicationContext();
                InterfaceC3432f interfaceC3432f = applicationContext instanceof InterfaceC3432f ? (InterfaceC3432f) applicationContext : null;
                k kVarA = interfaceC3432f != null ? ((App) interfaceC3432f).a() : new Y1.h(context).e();
                f31738b = kVarA;
                return kVarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
