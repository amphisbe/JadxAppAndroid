package Wb;

import dc.C3337h;
import dc.InterfaceC3338i;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f8271f = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3338i f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3337h f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f8276e;

    public z(InterfaceC3338i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f8272a = sink;
        C3337h c3337h = new C3337h();
        this.f8273b = c3337h;
        this.f8274c = 16384;
        this.f8276e = new e(c3337h);
    }

    public final synchronized void a(C peerSettings) {
        try {
            Intrinsics.checkNotNullParameter(peerSettings, "peerSettings");
            if (this.f8275d) {
                throw new IOException("closed");
            }
            int i7 = this.f8274c;
            int i9 = peerSettings.f8140a;
            if ((i9 & 32) != 0) {
                i7 = peerSettings.f8141b[5];
            }
            this.f8274c = i7;
            if (((i9 & 2) != 0 ? peerSettings.f8141b[1] : -1) != -1) {
                e eVar = this.f8276e;
                int i10 = (i9 & 2) != 0 ? peerSettings.f8141b[1] : -1;
                eVar.getClass();
                int iMin = Math.min(i10, 16384);
                int i11 = eVar.f8171e;
                if (i11 != iMin) {
                    if (iMin < i11) {
                        eVar.f8169c = Math.min(eVar.f8169c, iMin);
                    }
                    eVar.f8170d = true;
                    eVar.f8171e = iMin;
                    int i12 = eVar.f8175i;
                    if (iMin < i12) {
                        if (iMin == 0) {
                            C0636c[] c0636cArr = eVar.f8172f;
                            Yb.d.V(null, c0636cArr, 0, c0636cArr.length);
                            eVar.f8173g = eVar.f8172f.length - 1;
                            eVar.f8174h = 0;
                            eVar.f8175i = 0;
                        } else {
                            eVar.a(i12 - iMin);
                        }
                    }
                }
            }
            d(0, 0, 4, 1);
            this.f8272a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z3, int i7, C3337h c3337h, int i9) {
        if (this.f8275d) {
            throw new IOException("closed");
        }
        d(i7, i9, 0, z3 ? 1 : 0);
        if (i9 > 0) {
            Intrinsics.checkNotNull(c3337h);
            this.f8272a.S(c3337h, i9);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f8275d = true;
        this.f8272a.close();
    }

    public final void d(int i7, int i9, int i10, int i11) {
        Level level = Level.FINE;
        Logger logger = f8271f;
        if (logger.isLoggable(level)) {
            logger.fine(g.a(i7, i9, i10, i11, false));
        }
        if (i9 > this.f8274c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f8274c + ": " + i9).toString());
        }
        if ((Integer.MIN_VALUE & i7) != 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "reserved bit set: ").toString());
        }
        byte[] bArr = Qb.c.f6778a;
        InterfaceC3338i interfaceC3338i = this.f8272a;
        Intrinsics.checkNotNullParameter(interfaceC3338i, "<this>");
        interfaceC3338i.writeByte((i9 >>> 16) & 255);
        interfaceC3338i.writeByte((i9 >>> 8) & 255);
        interfaceC3338i.writeByte(i9 & 255);
        interfaceC3338i.writeByte(i10 & 255);
        interfaceC3338i.writeByte(i11 & 255);
        interfaceC3338i.writeInt(i7 & Integer.MAX_VALUE);
    }

    public final synchronized void e(int i7, EnumC0635b errorCode, byte[] debugData) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(debugData, "debugData");
        if (this.f8275d) {
            throw new IOException("closed");
        }
        if (errorCode.f8150a == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        d(0, debugData.length + 8, 7, 0);
        this.f8272a.writeInt(i7);
        this.f8272a.writeInt(errorCode.f8150a);
        if (debugData.length != 0) {
            this.f8272a.write(debugData);
        }
        this.f8272a.flush();
    }

    public final synchronized void f(boolean z3, int i7, ArrayList headerBlock) {
        Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
        if (this.f8275d) {
            throw new IOException("closed");
        }
        this.f8276e.d(headerBlock);
        long j = this.f8273b.f31223b;
        long jMin = Math.min(this.f8274c, j);
        int i9 = j == jMin ? 4 : 0;
        if (z3) {
            i9 |= 1;
        }
        d(i7, (int) jMin, 1, i9);
        this.f8272a.S(this.f8273b, jMin);
        if (j > jMin) {
            long j9 = j - jMin;
            while (j9 > 0) {
                long jMin2 = Math.min(this.f8274c, j9);
                j9 -= jMin2;
                d(i7, (int) jMin2, 9, j9 == 0 ? 4 : 0);
                this.f8272a.S(this.f8273b, jMin2);
            }
        }
    }

    public final synchronized void flush() {
        if (this.f8275d) {
            throw new IOException("closed");
        }
        this.f8272a.flush();
    }

    public final synchronized void h(int i7, int i9, boolean z3) {
        if (this.f8275d) {
            throw new IOException("closed");
        }
        d(0, 8, 6, z3 ? 1 : 0);
        this.f8272a.writeInt(i7);
        this.f8272a.writeInt(i9);
        this.f8272a.flush();
    }

    public final synchronized void i(int i7, EnumC0635b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.f8275d) {
            throw new IOException("closed");
        }
        if (errorCode.f8150a == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        d(i7, 4, 3, 0);
        this.f8272a.writeInt(errorCode.f8150a);
        this.f8272a.flush();
    }

    public final synchronized void j(int i7, long j) {
        if (this.f8275d) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        d(i7, 4, 8, 0);
        this.f8272a.writeInt((int) j);
        this.f8272a.flush();
    }
}
