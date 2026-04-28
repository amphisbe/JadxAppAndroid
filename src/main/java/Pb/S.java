package Pb;

import dc.C3333d;
import dc.C3340k;
import dc.InterfaceC3338i;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class S extends V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f6512c;

    public /* synthetic */ S(J j, Object obj, int i7) {
        this.f6510a = i7;
        this.f6512c = j;
        this.f6511b = obj;
    }

    @Override // Pb.V
    public final long contentLength() {
        switch (this.f6510a) {
            case 0:
                return ((File) this.f6511b).length();
            case 1:
                return ((File) this.f6511b).length();
            default:
                return ((C3340k) this.f6511b).d();
        }
    }

    @Override // Pb.V
    public final J contentType() {
        switch (this.f6510a) {
        }
        return this.f6512c;
    }

    @Override // Pb.V
    public final void writeTo(InterfaceC3338i sink) throws Throwable {
        FileInputStream fileInputStream;
        C3333d c3333dP = null;
        Object obj = this.f6511b;
        switch (this.f6510a) {
            case 0:
                Intrinsics.checkNotNullParameter(sink, "sink");
                C3333d c3333dO = U8.b.O((File) obj);
                try {
                    sink.B(c3333dO);
                    u0.e(c3333dO, null);
                    return;
                } finally {
                }
            case 1:
                try {
                    fileInputStream = new FileInputStream((File) obj);
                    try {
                        c3333dP = U8.b.P(fileInputStream);
                        sink.B(c3333dP);
                        android.support.v4.media.session.a.k(c3333dP, fileInputStream);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        android.support.v4.media.session.a.k(c3333dP, fileInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.F((C3340k) obj);
                return;
        }
    }

    public S(File file, J j) {
        this.f6510a = 1;
        this.f6511b = file;
        if (0 <= file.length()) {
            this.f6512c = j;
            return;
        }
        throw new IllegalArgumentException("skipSize cannot be larger than the file length. The file length is " + file.length() + ", but it was 0");
    }
}
