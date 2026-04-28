package Rb;

import W9.l;
import dc.C3337h;
import dc.H;
import dc.o;
import dc.z;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7127b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lambda f7129d;

    public i(H h9, Ab.a aVar) {
        super(h9);
        this.f7129d = aVar;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [W9.l, kotlin.jvm.internal.Lambda] */
    @Override // dc.o, dc.H
    public final void S(C3337h source, long j) throws EOFException {
        switch (this.f7127b) {
            case 0:
                Intrinsics.checkNotNullParameter(source, "source");
                if (this.f7128c) {
                    source.skip(j);
                } else {
                    try {
                        super.S(source, j);
                    } catch (IOException e2) {
                        this.f7128c = true;
                        this.f7129d.invoke(e2);
                        return;
                    }
                }
                break;
            default:
                if (this.f7128c) {
                    source.skip(j);
                } else {
                    try {
                        super.S(source, j);
                    } catch (IOException e10) {
                        this.f7128c = true;
                        ((Ab.a) this.f7129d).invoke(e10);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [W9.l, kotlin.jvm.internal.Lambda] */
    @Override // dc.o, dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f7127b) {
            case 0:
                if (!this.f7128c) {
                    try {
                        super.close();
                    } catch (IOException e2) {
                        this.f7128c = true;
                        this.f7129d.invoke(e2);
                    }
                    break;
                }
                break;
            default:
                try {
                    super.close();
                } catch (IOException e10) {
                    this.f7128c = true;
                    ((Ab.a) this.f7129d).invoke(e10);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [W9.l, kotlin.jvm.internal.Lambda] */
    @Override // dc.o, dc.H, java.io.Flushable
    public final void flush() {
        switch (this.f7127b) {
            case 0:
                if (!this.f7128c) {
                    try {
                        super.flush();
                    } catch (IOException e2) {
                        this.f7128c = true;
                        this.f7129d.invoke(e2);
                    }
                    break;
                }
                break;
            default:
                try {
                    super.flush();
                } catch (IOException e10) {
                    this.f7128c = true;
                    ((Ab.a) this.f7129d).invoke(e10);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(z delegate, l onException) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(onException, "onException");
        this.f7129d = (Lambda) onException;
    }
}
