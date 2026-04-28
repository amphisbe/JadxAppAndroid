package ob;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import tb.C4461B;

/* JADX INFO: loaded from: classes4.dex */
public abstract class T implements Runnable, Comparable, O {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35595b = -1;

    public T(long j) {
        this.f35594a = j;
    }

    public final int b(long j, U u10, V v10) {
        synchronized (this) {
            if (this._heap == AbstractC4133C.f35560b) {
                return 2;
            }
            synchronized (u10) {
                try {
                    T[] tArr = u10.f37643a;
                    T t10 = tArr != null ? tArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V.f35597e;
                    v10.getClass();
                    if (V.f35599g.get(v10) != 0) {
                        return 1;
                    }
                    if (t10 == null) {
                        u10.f35596c = j;
                    } else {
                        long j9 = t10.f35594a;
                        if (j9 - j < 0) {
                            j = j9;
                        }
                        if (j - u10.f35596c > 0) {
                            u10.f35596c = j;
                        }
                    }
                    long j10 = this.f35594a;
                    long j11 = u10.f35596c;
                    if (j10 - j11 < 0) {
                        this.f35594a = j11;
                    }
                    u10.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(U u10) {
        if (this._heap == AbstractC4133C.f35560b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = u10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f35594a - ((T) obj).f35594a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // ob.O
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                G1.a aVar = AbstractC4133C.f35560b;
                if (obj == aVar) {
                    return;
                }
                U u10 = obj instanceof U ? (U) obj : null;
                if (u10 != null) {
                    synchronized (u10) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof C4461B ? (C4461B) obj2 : null) != null) {
                            u10.b(this.f35595b);
                        }
                    }
                }
                this._heap = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f35594a + ']';
    }
}
