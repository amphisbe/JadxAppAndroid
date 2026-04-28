package i1;

import E0.f;
import E0.g;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: i1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3665a implements c, E0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f33157a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M0.a[] f33162f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f33165i;
    public d j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f33166l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33158b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f33159c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f33160d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f[] f33161e = new e[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33163g = 2;

    public AbstractC3665a() {
        M0.a[] aVarArr = new M0.a[2];
        int i7 = 0;
        while (true) {
            if (i7 >= this.f33163g) {
                break;
            }
            this.f33161e[i7] = new e(1);
            i7++;
        }
        this.f33162f = aVarArr;
        this.f33164h = 2;
        for (int i9 = 0; i9 < this.f33164h; i9++) {
            this.f33162f[i9] = new M0.a(this, 1);
        }
        g gVar = new g(this);
        this.f33157a = gVar;
        gVar.start();
        int i10 = this.f33163g;
        f[] fVarArr = this.f33161e;
        A0.b.g(i10 == fVarArr.length);
        for (f fVar : fVarArr) {
            fVar.q(1024);
        }
    }

    public abstract b a(byte[] bArr, int i7, boolean z3);

    @Override // E0.c
    public final void b(e eVar) {
        synchronized (this.f33158b) {
            try {
                d dVar = this.j;
                if (dVar != null) {
                    throw dVar;
                }
                A0.b.e(eVar == this.f33165i);
                this.f33159c.addLast(eVar);
                if (!this.f33159c.isEmpty() && this.f33164h > 0) {
                    this.f33158b.notify();
                }
                this.f33165i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d c(f fVar, M0.a aVar, boolean z3) {
        e eVar = (e) fVar;
        try {
            ByteBuffer byteBuffer = eVar.f2059d;
            byteBuffer.getClass();
            aVar.p(eVar.f2061f, a(byteBuffer.array(), byteBuffer.limit(), z3), eVar.f33167i);
            aVar.f827b &= Integer.MAX_VALUE;
            return null;
        } catch (d e2) {
            return e2;
        }
    }

    public final boolean d() {
        d dVar;
        d dVarC;
        synchronized (this.f33158b) {
            while (!this.f33166l) {
                try {
                    if (!this.f33159c.isEmpty() && this.f33164h > 0) {
                        break;
                    }
                    this.f33158b.wait();
                } finally {
                }
            }
            if (this.f33166l) {
                return false;
            }
            f fVar = (f) this.f33159c.removeFirst();
            M0.a[] aVarArr = this.f33162f;
            int i7 = this.f33164h - 1;
            this.f33164h = i7;
            M0.a aVar = aVarArr[i7];
            boolean z3 = this.k;
            this.k = false;
            if (fVar.f(4)) {
                aVar.a(4);
            } else {
                if (fVar.f(Integer.MIN_VALUE)) {
                    aVar.a(Integer.MIN_VALUE);
                }
                try {
                    dVarC = c(fVar, aVar, z3);
                } catch (OutOfMemoryError e2) {
                    dVar = new d("Unexpected decode error", e2);
                    dVarC = dVar;
                } catch (RuntimeException e10) {
                    dVar = new d("Unexpected decode error", e10);
                    dVarC = dVar;
                }
                if (dVarC != null) {
                    synchronized (this.f33158b) {
                        this.j = dVarC;
                    }
                    return false;
                }
            }
            synchronized (this.f33158b) {
                try {
                    if (this.k || aVar.f(Integer.MIN_VALUE)) {
                        aVar.o();
                    } else {
                        this.f33160d.addLast(aVar);
                    }
                    fVar.o();
                    int i9 = this.f33163g;
                    this.f33163g = i9 + 1;
                    this.f33161e[i9] = fVar;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // E0.c
    public final Object dequeueInputBuffer() {
        f fVar;
        synchronized (this.f33158b) {
            try {
                d dVar = this.j;
                if (dVar != null) {
                    throw dVar;
                }
                A0.b.g(this.f33165i == null);
                int i7 = this.f33163g;
                if (i7 == 0) {
                    fVar = null;
                } else {
                    f[] fVarArr = this.f33161e;
                    int i9 = i7 - 1;
                    this.f33163g = i9;
                    fVar = fVarArr[i9];
                }
                this.f33165i = fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @Override // E0.c
    public final M0.a dequeueOutputBuffer() {
        synchronized (this.f33158b) {
            try {
                d dVar = this.j;
                if (dVar != null) {
                    throw dVar;
                }
                if (this.f33160d.isEmpty()) {
                    return null;
                }
                return (M0.a) this.f33160d.removeFirst();
            } finally {
            }
        }
    }

    @Override // E0.c
    public final void flush() {
        synchronized (this.f33158b) {
            try {
                this.k = true;
                f fVar = this.f33165i;
                if (fVar != null) {
                    fVar.o();
                    int i7 = this.f33163g;
                    this.f33163g = i7 + 1;
                    this.f33161e[i7] = fVar;
                    this.f33165i = null;
                }
                while (!this.f33159c.isEmpty()) {
                    f fVar2 = (f) this.f33159c.removeFirst();
                    fVar2.o();
                    int i9 = this.f33163g;
                    this.f33163g = i9 + 1;
                    this.f33161e[i9] = fVar2;
                }
                while (!this.f33160d.isEmpty()) {
                    ((M0.a) this.f33160d.removeFirst()).o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E0.c
    public final void release() {
        synchronized (this.f33158b) {
            this.f33166l = true;
            this.f33158b.notify();
        }
        try {
            this.f33157a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // i1.c
    public final void setPositionUs(long j) {
    }
}
