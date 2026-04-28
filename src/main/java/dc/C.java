package dc;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class C implements InterfaceC3338i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f31181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3337h f31182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31183c;

    public C(H sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f31181a = sink;
        this.f31182b = new C3337h();
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i A(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.c0(string);
        h();
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final long B(J source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long j9 = source.read(this.f31182b, 8192L);
            if (j9 == -1) {
                return j;
            }
            j += j9;
            h();
        }
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i C(long j) {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.W(j);
        h();
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i F(C3340k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.P(byteString);
        h();
        return this;
    }

    @Override // dc.H
    public final void S(C3337h source, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.S(source, j);
        h();
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i T(int i7, int i9, byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.R(source, i7, i9);
        h();
        return this;
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        H h9 = this.f31181a;
        if (this.f31183c) {
            return;
        }
        try {
            C3337h c3337h = this.f31182b;
            long j = c3337h.f31223b;
            if (j > 0) {
                h9.S(c3337h, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            h9.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f31183c = true;
        if (th != null) {
            throw th;
        }
    }

    public final InterfaceC3338i d() {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        C3337h c3337h = this.f31182b;
        long j = c3337h.f31223b;
        if (j > 0) {
            this.f31181a.S(c3337h, j);
        }
        return this;
    }

    @Override // dc.InterfaceC3338i, dc.H, java.io.Flushable
    public final void flush() {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        C3337h c3337h = this.f31182b;
        long j = c3337h.f31223b;
        H h9 = this.f31181a;
        if (j > 0) {
            h9.S(c3337h, j);
        }
        h9.flush();
    }

    public final InterfaceC3338i h() {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        C3337h c3337h = this.f31182b;
        long jL = c3337h.l();
        if (jL > 0) {
            this.f31181a.S(c3337h, jL);
        }
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f31183c;
    }

    @Override // dc.H
    public final L timeout() {
        return this.f31181a.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f31181a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f31182b.write(source);
        h();
        return iWrite;
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i writeByte(int i7) {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.U(i7);
        h();
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i writeInt(int i7) {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.Y(i7);
        h();
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i writeShort(int i7) {
        if (this.f31183c) {
            throw new IllegalStateException("closed");
        }
        this.f31182b.Z(i7);
        h();
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final C3337h z() {
        return this.f31182b;
    }

    @Override // dc.InterfaceC3338i
    public final InterfaceC3338i write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f31183c) {
            this.f31182b.Q(source);
            h();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
