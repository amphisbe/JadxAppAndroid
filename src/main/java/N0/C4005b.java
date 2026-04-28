package n0;

import K9.t;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4005b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f34857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f34858b;

    public C4005b(Map preferencesMap, boolean z3) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.f34857a = preferencesMap;
        this.f34858b = new AtomicBoolean(z3);
    }

    public final Object a(C4008e key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f34857a.get(key);
    }

    public final void b(C4008e key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        AtomicBoolean atomicBoolean = this.f34858b;
        if (atomicBoolean.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
        Map map = this.f34857a;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (atomicBoolean.get()) {
                throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
            }
            map.remove(key);
            return;
        }
        if (!(obj instanceof Set)) {
            map.put(key, obj);
            return;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(t.g1((Iterable) obj));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(value.toSet())");
        map.put(key, setUnmodifiableSet);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4005b)) {
            return false;
        }
        return Intrinsics.areEqual(this.f34857a, ((C4005b) obj).f34857a);
    }

    public final int hashCode() {
        return this.f34857a.hashCode();
    }

    public final String toString() {
        return t.J0(this.f34857a.entrySet(), ",\n", "{\n", "\n}", C4004a.f34856e, 24);
    }

    public /* synthetic */ C4005b(boolean z3) {
        this(new LinkedHashMap(), z3);
    }
}
