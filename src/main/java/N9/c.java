package N9;

import J9.A;
import W9.p;
import com.applovin.impl.N;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f5969b;

    public c(g element, i left) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(element, "element");
        this.f5968a = left;
        this.f5969b = element;
    }

    private final Object writeReplace() {
        int iB = b();
        i[] iVarArr = new i[iB];
        Ref.IntRef intRef = new Ref.IntRef();
        fold(A.f4453a, new A4.h(3, iVarArr, intRef));
        if (intRef.element == iB) {
            return new b(iVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int b() {
        int i7 = 2;
        c cVar = this;
        while (true) {
            i iVar = cVar.f5968a;
            cVar = iVar instanceof c ? (c) iVar : null;
            if (cVar == null) {
                return i7;
            }
            i7++;
        }
    }

    public final boolean equals(Object obj) {
        boolean zAreEqual;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (cVar.b() != b()) {
                return false;
            }
            c cVar2 = this;
            while (true) {
                g gVar = cVar2.f5969b;
                if (!Intrinsics.areEqual(cVar.get(gVar.getKey()), gVar)) {
                    zAreEqual = false;
                    break;
                }
                i iVar = cVar2.f5968a;
                if (!(iVar instanceof c)) {
                    Intrinsics.checkNotNull(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar;
                    zAreEqual = Intrinsics.areEqual(cVar.get(gVar2.getKey()), gVar2);
                    break;
                }
                cVar2 = (c) iVar;
            }
            if (!zAreEqual) {
                return false;
            }
        }
        return true;
    }

    @Override // N9.i
    public final Object fold(Object obj, p operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(this.f5968a.fold(obj, operation), this.f5969b);
    }

    @Override // N9.i
    public final g get(h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        c cVar = this;
        while (true) {
            g gVar = cVar.f5969b.get(key);
            if (gVar != null) {
                return gVar;
            }
            i iVar = cVar.f5968a;
            if (!(iVar instanceof c)) {
                return iVar.get(key);
            }
            cVar = (c) iVar;
        }
    }

    public final int hashCode() {
        return this.f5969b.hashCode() + this.f5968a.hashCode();
    }

    @Override // N9.i
    public final i minusKey(h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        g gVar = this.f5969b;
        g gVar2 = gVar.get(key);
        i iVar = this.f5968a;
        if (gVar2 != null) {
            return iVar;
        }
        i iVarMinusKey = iVar.minusKey(key);
        return iVarMinusKey == iVar ? this : iVarMinusKey == j.f5971a ? gVar : new c(gVar, iVarMinusKey);
    }

    @Override // N9.i
    public final i plus(i context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context == j.f5971a ? this : (i) context.fold(this, new B4.d(3));
    }

    public final String toString() {
        return N.n(new StringBuilder("["), (String) fold("", new B4.d(2)), ']');
    }
}
