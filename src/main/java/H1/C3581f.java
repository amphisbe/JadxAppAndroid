package h1;

import A0.u;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: h1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3581f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3582g f32552a = new C3582g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f32553b = new u(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32554c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32556e;

    public final int a(int i7) {
        int i9;
        int i10 = 0;
        this.f32555d = 0;
        do {
            int i11 = this.f32555d;
            int i12 = i7 + i11;
            C3582g c3582g = this.f32552a;
            if (i12 >= c3582g.f32559c) {
                break;
            }
            int[] iArr = c3582g.f32562f;
            this.f32555d = i11 + 1;
            i9 = iArr[i11 + i7];
            i10 += i9;
        } while (i9 == 255);
        return i10;
    }

    public final boolean b(R0.k kVar) throws InterruptedIOException {
        int i7;
        A0.b.g(kVar != null);
        boolean z3 = this.f32556e;
        u uVar = this.f32553b;
        if (z3) {
            this.f32556e = false;
            uVar.v(0);
        }
        while (!this.f32556e) {
            int i9 = this.f32554c;
            C3582g c3582g = this.f32552a;
            if (i9 < 0) {
                if (c3582g.b(kVar, -1L) && c3582g.a(kVar, true)) {
                    int iA = c3582g.f32560d;
                    if ((c3582g.f32557a & 1) == 1 && uVar.f69b == 0) {
                        iA += a(0);
                        i7 = this.f32555d;
                    } else {
                        i7 = 0;
                    }
                    try {
                        kVar.skipFully(iA);
                        this.f32554c = i7;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.f32554c);
            int i10 = this.f32554c + this.f32555d;
            if (iA2 > 0) {
                uVar.b(uVar.f69b + iA2);
                try {
                    kVar.readFully(uVar.f70c, uVar.f69b, iA2, false);
                    uVar.x(uVar.f69b + iA2);
                    this.f32556e = c3582g.f32562f[i10 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i10 == c3582g.f32559c) {
                i10 = -1;
            }
            this.f32554c = i10;
        }
        return true;
    }
}
