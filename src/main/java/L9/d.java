package L9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends f implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5376e;

    public d(g map, int i7) {
        this.f5376e = i7;
        Intrinsics.checkNotNullParameter(map, "map");
        this.f5383d = map;
        this.f5381b = -1;
        this.f5382c = map.f5392h;
        h();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5376e) {
            case 0:
                b();
                int i7 = this.f5380a;
                g gVar = (g) this.f5383d;
                if (i7 >= gVar.f5390f) {
                    throw new NoSuchElementException();
                }
                this.f5380a = i7 + 1;
                this.f5381b = i7;
                e eVar = new e(gVar, i7);
                h();
                return eVar;
            case 1:
                b();
                int i9 = this.f5380a;
                g gVar2 = (g) this.f5383d;
                if (i9 >= gVar2.f5390f) {
                    throw new NoSuchElementException();
                }
                this.f5380a = i9 + 1;
                this.f5381b = i9;
                Object obj = gVar2.f5385a[i9];
                h();
                return obj;
            default:
                b();
                int i10 = this.f5380a;
                g gVar3 = (g) this.f5383d;
                if (i10 >= gVar3.f5390f) {
                    throw new NoSuchElementException();
                }
                this.f5380a = i10 + 1;
                this.f5381b = i10;
                Object[] objArr = gVar3.f5386b;
                Intrinsics.checkNotNull(objArr);
                Object obj2 = objArr[this.f5381b];
                h();
                return obj2;
        }
    }
}
