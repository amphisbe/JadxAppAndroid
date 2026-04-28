package Q4;

import K9.AbstractC0528l;
import com.facebook.internal.L;
import com.facebook.v;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6688a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f6689b;

    static {
        String[] elements = {"fb_mobile_purchase", "StartTrial", "Subscribe"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f6689b = AbstractC0528l.H0(elements);
    }

    public static final boolean a() {
        boolean zBooleanValue;
        g gVar = g.f6701a;
        if (Y4.a.b(b.class)) {
            return false;
        }
        try {
            if (v.f(v.a()) || L.B()) {
                return false;
            }
            if (Y4.a.b(g.class)) {
                zBooleanValue = false;
            } else {
                try {
                    if (g.f6702b == null) {
                        g.f6702b = Boolean.valueOf(gVar.a(v.a()) != null);
                    }
                    Boolean bool = g.f6702b;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                } catch (Throwable th) {
                    Y4.a.a(g.class, th);
                }
                zBooleanValue = false;
            }
            return zBooleanValue;
        } catch (Throwable th2) {
            Y4.a.a(b.class, th2);
            return false;
        }
    }
}
