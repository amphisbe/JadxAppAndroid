package lb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f34246d;

    public h(o oVar) {
        this.f34243a = 1;
        this.f34246d = oVar;
        this.f34245c = oVar.f34259a.iterator();
    }

    public void a() {
        Object objInvoke;
        int i7 = this.f34244b;
        U9.h hVar = (U9.h) this.f34246d;
        if (i7 == -2) {
            objInvoke = ((W9.a) hVar.f7864b).invoke();
        } else {
            W9.l lVar = (W9.l) hVar.f7865c;
            Object obj = this.f34245c;
            Intrinsics.checkNotNull(obj);
            objInvoke = lVar.invoke(obj);
        }
        this.f34245c = objInvoke;
        this.f34244b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        o oVar;
        Iterator it;
        switch (this.f34243a) {
            case 0:
                if (this.f34244b < 0) {
                    a();
                }
                return this.f34244b == 1;
        }
        while (true) {
            int i7 = this.f34244b;
            oVar = (o) this.f34246d;
            int i9 = oVar.f34260b;
            it = (Iterator) this.f34245c;
            if (i7 < i9 && it.hasNext()) {
                it.next();
                this.f34244b++;
            }
        }
        return this.f34244b < oVar.f34261c && it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        o oVar;
        Iterator it;
        switch (this.f34243a) {
            case 0:
                if (this.f34244b < 0) {
                    a();
                }
                if (this.f34244b == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f34245c;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f34244b = -1;
                return obj;
        }
        while (true) {
            int i7 = this.f34244b;
            oVar = (o) this.f34246d;
            int i9 = oVar.f34260b;
            it = (Iterator) this.f34245c;
            if (i7 < i9 && it.hasNext()) {
                it.next();
                this.f34244b++;
            }
        }
        int i10 = this.f34244b;
        if (i10 >= oVar.f34261c) {
            throw new NoSuchElementException();
        }
        this.f34244b = i10 + 1;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f34243a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(U9.h hVar) {
        this.f34243a = 0;
        this.f34246d = hVar;
        this.f34244b = -2;
    }
}
