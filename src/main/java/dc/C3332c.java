package dc;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3332c implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f31209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f31210b;

    public C3332c(I i7, z zVar) {
        this.f31209a = i7;
        this.f31210b = zVar;
    }

    @Override // dc.H
    public final void S(C3337h source, long j) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        P4.f.i(source.f31223b, 0L, j);
        while (true) {
            long j9 = 0;
            if (j <= 0) {
                return;
            }
            E e2 = source.f31222a;
            Intrinsics.checkNotNull(e2);
            while (true) {
                if (j9 >= 65536) {
                    break;
                }
                j9 += (long) (e2.f31189c - e2.f31188b);
                if (j9 >= j) {
                    j9 = j;
                    break;
                } else {
                    e2 = e2.f31192f;
                    Intrinsics.checkNotNull(e2);
                }
            }
            z zVar = this.f31210b;
            I i7 = this.f31209a;
            i7.h();
            try {
                zVar.S(source, j9);
                if (i7.i()) {
                    throw i7.k(null);
                }
                j -= j9;
            } catch (IOException e10) {
                if (!i7.i()) {
                    throw e10;
                }
                throw i7.k(e10);
            } finally {
                i7.i();
            }
        }
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        z zVar = this.f31210b;
        I i7 = this.f31209a;
        i7.h();
        try {
            zVar.close();
            if (i7.i()) {
                throw i7.k(null);
            }
        } catch (IOException e2) {
            if (!i7.i()) {
                throw e2;
            }
            throw i7.k(e2);
        } finally {
            i7.i();
        }
    }

    @Override // dc.H, java.io.Flushable
    public final void flush() throws IOException {
        z zVar = this.f31210b;
        I i7 = this.f31209a;
        i7.h();
        try {
            zVar.flush();
            if (i7.i()) {
                throw i7.k(null);
            }
        } catch (IOException e2) {
            if (!i7.i()) {
                throw e2;
            }
            throw i7.k(e2);
        } finally {
            i7.i();
        }
    }

    @Override // dc.H
    public final L timeout() {
        return this.f31209a;
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.f31210b + ')';
    }
}
