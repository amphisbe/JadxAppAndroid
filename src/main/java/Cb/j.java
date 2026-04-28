package Cb;

import Eb.C0452y;
import K9.B;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import mb.t;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1091b;

    public /* synthetic */ j(Object obj, int i7) {
        this.f1090a = i7;
        this.f1091b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f1090a) {
            case 0:
                return new i((C0452y) this.f1091b);
            case 1:
                return ArrayIteratorKt.iterator((Object[]) this.f1091b);
            case 2:
                return new B((Iterator) ((W9.a) this.f1091b).invoke());
            case 3:
                return ((lb.i) this.f1091b).iterator();
            default:
                CharSequence charSequence = (CharSequence) this.f1091b;
                Intrinsics.checkNotNullParameter(charSequence, "<this>");
                return new t(charSequence);
        }
    }

    public j(W9.a iteratorFactory) {
        this.f1090a = 2;
        Intrinsics.checkNotNullParameter(iteratorFactory, "iteratorFactory");
        this.f1091b = iteratorFactory;
    }
}
