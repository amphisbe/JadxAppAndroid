package ob;

import i4.C3670a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import tb.AbstractC4469g;
import tb.C4468f;
import tb.C4471i;

/* JADX INFO: renamed from: ob.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4167w extends N9.a implements N9.f {
    public static final C4166v Key = new C4166v(N9.e.f5970a, new C3670a(29));

    public AbstractC4167w() {
        super(N9.e.f5970a);
    }

    public static /* synthetic */ AbstractC4167w limitedParallelism$default(AbstractC4167w abstractC4167w, int i7, String str, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i9 & 2) != 0) {
            str = null;
        }
        return abstractC4167w.limitedParallelism(i7, str);
    }

    public abstract void dispatch(N9.i iVar, Runnable runnable);

    public void dispatchYield(N9.i iVar, Runnable runnable) {
        dispatch(iVar, runnable);
    }

    @Override // N9.a, N9.i
    public <E extends N9.g> E get(N9.h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(key instanceof C4166v)) {
            if (N9.e.f5970a != key) {
                return null;
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return this;
        }
        C4166v c4166v = (C4166v) key;
        N9.h key2 = getKey();
        c4166v.getClass();
        Intrinsics.checkNotNullParameter(key2, "key");
        if (key2 != c4166v && c4166v.f35662b != key2) {
            return null;
        }
        Intrinsics.checkNotNullParameter(this, "element");
        E e2 = (E) c4166v.f35661a.invoke(this);
        if (e2 != null) {
            return e2;
        }
        return null;
    }

    @Override // N9.f
    public final <T> N9.d interceptContinuation(N9.d dVar) {
        return new C4468f(this, dVar);
    }

    public boolean isDispatchNeeded(N9.i iVar) {
        return !(this instanceof G0);
    }

    public AbstractC4167w limitedParallelism(int i7, String str) {
        AbstractC4469g.c(i7);
        return new C4471i(this, i7, str);
    }

    @Override // N9.a, N9.i
    public N9.i minusKey(N9.h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z3 = key instanceof C4166v;
        N9.j jVar = N9.j.f5971a;
        if (z3) {
            C4166v c4166v = (C4166v) key;
            N9.h key2 = getKey();
            c4166v.getClass();
            Intrinsics.checkNotNullParameter(key2, "key");
            if (key2 == c4166v || c4166v.f35662b == key2) {
                Intrinsics.checkNotNullParameter(this, "element");
                if (((N9.g) c4166v.f35661a.invoke(this)) != null) {
                    return jVar;
                }
            }
        } else if (N9.e.f5970a == key) {
            return jVar;
        }
        return this;
    }

    public final AbstractC4167w plus(AbstractC4167w abstractC4167w) {
        return abstractC4167w;
    }

    @Override // N9.f
    public final void releaseInterceptedContinuation(N9.d dVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        C4468f c4468f = (C4468f) dVar;
        c4468f.getClass();
        do {
            atomicReferenceFieldUpdater = C4468f.f37652h;
        } while (atomicReferenceFieldUpdater.get(c4468f) == AbstractC4469g.f37658b);
        Object obj = atomicReferenceFieldUpdater.get(c4468f);
        C4155k c4155k = obj instanceof C4155k ? (C4155k) obj : null;
        if (c4155k != null) {
            c4155k.m();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC4133C.p(this);
    }

    public /* synthetic */ AbstractC4167w limitedParallelism(int i7) {
        return limitedParallelism(i7, null);
    }
}
