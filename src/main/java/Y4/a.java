package Y4;

import U8.b;
import com.facebook.L;
import com.facebook.v;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f8628a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f8629b;

    public static final void a(Object o9, Throwable th) {
        Intrinsics.checkNotNullParameter(o9, "o");
        if (f8629b) {
            f8628a.add(o9);
            v vVar = v.f19952a;
            if (L.c()) {
                T8.a.j(th);
                b.f(th, V4.b.f7932e).b();
            }
        }
    }

    public static final boolean b(Object o9) {
        Intrinsics.checkNotNullParameter(o9, "o");
        return f8628a.contains(o9);
    }
}
