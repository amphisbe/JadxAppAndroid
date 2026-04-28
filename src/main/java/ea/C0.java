package ea;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f31478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31479b;

    public C0(ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f31478a = new WeakReference(classLoader);
        this.f31479b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0) && this.f31478a.get() == ((C0) obj).f31478a.get();
    }

    public final int hashCode() {
        return this.f31479b;
    }

    public final String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f31478a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
