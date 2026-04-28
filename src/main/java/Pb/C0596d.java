package Pb;

import dc.InterfaceC3339j;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0596d extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rb.f f6563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dc.D f6566d;

    public C0596d(Rb.f snapshot, String str, String str2) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.f6563a = snapshot;
        this.f6564b = str;
        this.f6565c = str2;
        this.f6566d = U8.b.d(new C0595c((dc.J) snapshot.f7099c.get(1), this, 0));
    }

    @Override // Pb.b0
    public final long contentLength() {
        String str = this.f6565c;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = Qb.c.f6778a;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // Pb.b0
    public final J contentType() {
        String str = this.f6564b;
        if (str == null) {
            return null;
        }
        Pattern pattern = J.f6422d;
        return I.b(str);
    }

    @Override // Pb.b0
    public final InterfaceC3339j source() {
        return this.f6566d;
    }
}
