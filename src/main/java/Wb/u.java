package Wb;

import dc.InterfaceC3339j;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f8244d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3339j f8245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f8246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0637d f8247c;

    static {
        Logger logger = Logger.getLogger(g.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(Http2::class.java.name)");
        f8244d = logger;
    }

    public u(InterfaceC3339j source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f8245a = source;
        t tVar = new t(source);
        this.f8246b = tVar;
        this.f8247c = new C0637d(tVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x024e, code lost:
    
        throw new java.io.IOException(m.AbstractC3879d.k(r8, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(boolean r20, Wb.l r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.u.a(boolean, Wb.l):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0138, code lost:
    
        if (r8 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013a, code lost:
    
        r18.i(Qb.c.f6779b, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(Wb.l r17, int r18, int r19, int r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.u.c(Wb.l, int, int, int):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f8245a.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        throw new java.io.IOException(m.AbstractC3879d.k(r7, "Header index too large "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List d(int r6, int r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.u.d(int, int, int, int):java.util.List");
    }

    public final void e(l lVar, int i7, int i9, int i10) throws IOException {
        int i11;
        int i12 = 1;
        if (i10 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z3 = false;
        boolean z7 = (i9 & 1) != 0;
        if ((i9 & 8) != 0) {
            byte b8 = this.f8245a.readByte();
            byte[] bArr = Qb.c.f6778a;
            i11 = b8 & 255;
        } else {
            i11 = 0;
        }
        if ((i9 & 32) != 0) {
            InterfaceC3339j interfaceC3339j = this.f8245a;
            interfaceC3339j.readInt();
            interfaceC3339j.readByte();
            byte[] bArr2 = Qb.c.f6778a;
            i7 -= 5;
        }
        List requestHeaders = d(s.a(i7, i9, i11), i11, i9, i10);
        Intrinsics.checkNotNullParameter(requestHeaders, "headerBlock");
        lVar.f8190b.getClass();
        if (i10 != 0 && (i10 & 1) == 0) {
            z3 = true;
        }
        if (z3) {
            q qVar = lVar.f8190b;
            qVar.getClass();
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            qVar.f8215i.c(new n(qVar.f8209c + '[' + i10 + "] onHeaders", qVar, i10, requestHeaders, z7), 0L);
            return;
        }
        q qVar2 = lVar.f8190b;
        synchronized (qVar2) {
            y yVarD = qVar2.d(i10);
            if (yVarD != null) {
                yVarD.i(Qb.c.u(requestHeaders), z7);
                return;
            }
            if (qVar2.f8212f) {
                return;
            }
            if (i10 <= qVar2.f8210d) {
                return;
            }
            if (i10 % 2 == qVar2.f8211e % 2) {
                return;
            }
            y yVar = new y(i10, qVar2, false, z7, Qb.c.u(requestHeaders));
            qVar2.f8210d = i10;
            qVar2.f8208b.put(Integer.valueOf(i10), yVar);
            qVar2.f8213g.e().c(new j(qVar2.f8209c + '[' + i10 + "] onStream", qVar2, yVar, i12), 0L);
        }
    }

    public final void f(l lVar, int i7, int i9, int i10) throws IOException {
        int i11;
        if (i10 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i9 & 8) != 0) {
            byte b8 = this.f8245a.readByte();
            byte[] bArr = Qb.c.f6778a;
            i11 = b8 & 255;
        } else {
            i11 = 0;
        }
        int i12 = this.f8245a.readInt() & Integer.MAX_VALUE;
        List requestHeaders = d(s.a(i7 - 4, i9, i11), i11, i9, i10);
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        q qVar = lVar.f8190b;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        synchronized (qVar) {
            if (qVar.f8229y.contains(Integer.valueOf(i12))) {
                qVar.j(i12, EnumC0635b.PROTOCOL_ERROR);
                return;
            }
            qVar.f8229y.add(Integer.valueOf(i12));
            qVar.f8215i.c(new n(qVar.f8209c + '[' + i12 + "] onRequest", qVar, i12, requestHeaders), 0L);
        }
    }
}
