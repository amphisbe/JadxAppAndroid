package K9;

import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0519c extends AbstractC0520d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0520d f4869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4871c;

    public C0519c(AbstractC0520d list, int i7, int i9) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f4869a = list;
        this.f4870b = i7;
        U8.b.n(i7, i9, list.b());
        this.f4871c = i9 - i7;
    }

    @Override // K9.AbstractC0520d
    public final int b() {
        return this.f4871c;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        int i9 = this.f4871c;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return this.f4869a.get(this.f4870b + i7);
    }
}
