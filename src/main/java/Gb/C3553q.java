package gb;

import Za.C0672k;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3553q extends AbstractC3537a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0672k f32444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32445b;

    public C3553q(int i7, C0672k value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f32444a = value;
        this.f32445b = i7;
    }

    @Override // gb.AbstractC3537a
    public final int b() {
        return 1;
    }

    @Override // gb.AbstractC3537a
    public final void g(int i7, C0672k value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    @Override // gb.AbstractC3537a
    public final Object get(int i7) {
        if (i7 == this.f32445b) {
            return this.f32444a;
        }
        return null;
    }

    @Override // gb.AbstractC3537a, java.lang.Iterable
    public final Iterator iterator() {
        return new C3552p(this);
    }
}
