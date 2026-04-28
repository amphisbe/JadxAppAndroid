package gb;

import Za.C0672k;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3547k extends AbstractC3537a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3547k f32432a = new C3547k();

    @Override // gb.AbstractC3537a
    public final int b() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gb.AbstractC3537a
    public final void g(int i7, C0672k c0672k) {
        Void value = (Void) c0672k;
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    @Override // gb.AbstractC3537a
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return null;
    }

    @Override // gb.AbstractC3537a, java.lang.Iterable
    public final Iterator iterator() {
        return new C3546j();
    }
}
