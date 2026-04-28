package K9;

import java.io.BufferedReader;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K9.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0527k implements lb.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4880b;

    public /* synthetic */ C0527k(Object obj, int i7) {
        this.f4879a = i7;
        this.f4880b = obj;
    }

    @Override // lb.i
    public final Iterator iterator() {
        switch (this.f4879a) {
            case 0:
                return ArrayIteratorKt.iterator((Object[]) this.f4880b);
            case 1:
                return ((Iterable) this.f4880b).iterator();
            case 2:
                return new U9.k(this);
            case 3:
                return (Iterator) this.f4880b;
            default:
                return new mb.d((CharSequence) this.f4880b);
        }
    }

    public C0527k(BufferedReader reader) {
        this.f4879a = 2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f4880b = reader;
    }
}
