package gb;

import K9.AbstractC0528l;
import Za.C0672k;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3539c extends AbstractC3537a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f32412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32413b;

    @Override // gb.AbstractC3537a
    public final int b() {
        return this.f32413b;
    }

    @Override // gb.AbstractC3537a
    public final void g(int i7, C0672k value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object[] objArr = this.f32412a;
        if (objArr.length <= i7) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i7);
            Object[] objArrCopyOf = Arrays.copyOf(this.f32412a, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f32412a = objArrCopyOf;
        }
        Object[] objArr2 = this.f32412a;
        if (objArr2[i7] == null) {
            this.f32413b++;
        }
        objArr2[i7] = value;
    }

    @Override // gb.AbstractC3537a
    public final Object get(int i7) {
        return AbstractC0528l.w0(i7, this.f32412a);
    }

    @Override // gb.AbstractC3537a, java.lang.Iterable
    public final Iterator iterator() {
        return new C3538b(this);
    }
}
