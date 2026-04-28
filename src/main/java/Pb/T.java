package Pb;

import dc.InterfaceC3338i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class T extends V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f6513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f6515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6516d;

    public T(J j, byte[] bArr, int i7, int i9) {
        this.f6513a = j;
        this.f6514b = i7;
        this.f6515c = bArr;
        this.f6516d = i9;
    }

    @Override // Pb.V
    public final long contentLength() {
        return this.f6514b;
    }

    @Override // Pb.V
    public final J contentType() {
        return this.f6513a;
    }

    @Override // Pb.V
    public final void writeTo(InterfaceC3338i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        sink.T(this.f6516d, this.f6514b, this.f6515c);
    }
}
