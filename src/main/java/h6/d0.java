package h6;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f32705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d0[] f32706b;

    static {
        d0 d0Var = new d0("INSTANCE", 0);
        f32705a = d0Var;
        f32706b = new d0[]{d0Var};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f32706b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        U8.b.o(false, "no calls to next() since the last call to remove()");
    }
}
