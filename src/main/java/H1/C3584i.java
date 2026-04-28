package h1;

import A0.u;
import R0.AbstractC0619b;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: h1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3584i extends AbstractC3585j {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f32564o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f32565n;

    @Override // h1.AbstractC3585j
    public final long b(u uVar) {
        int i7;
        byte[] bArr = uVar.f70c;
        byte b8 = bArr[0];
        int i9 = b8 & 255;
        int i10 = b8 & 3;
        if (i10 != 0) {
            i7 = 2;
            if (i10 != 1 && i10 != 2) {
                i7 = bArr[1] & 63;
            }
        } else {
            i7 = 1;
        }
        int i11 = i9 >> 3;
        int i12 = i11 & 3;
        return (((long) this.f32574i) * (((long) i7) * ((long) (i11 >= 16 ? 2500 << i12 : i11 >= 12 ? 10000 << (i11 & 1) : i12 == 3 ? 60000 : 10000 << i12)))) / 1000000;
    }

    @Override // h1.AbstractC3585j
    public final boolean c(u uVar, long j, androidx.viewpager.widget.b bVar) {
        if (this.f32565n) {
            ((C4655q) bVar.f10326b).getClass();
            boolean z3 = uVar.d() == 1332770163;
            uVar.y(0);
            return z3;
        }
        byte[] bArrCopyOf = Arrays.copyOf(uVar.f70c, uVar.f69b);
        int i7 = bArrCopyOf[9] & 255;
        ArrayList arrayListA = AbstractC0619b.a(bArrCopyOf);
        C4654p c4654p = new C4654p();
        c4654p.k = MimeTypes.AUDIO_OPUS;
        c4654p.f39159x = i7;
        c4654p.f39160y = 48000;
        c4654p.f39148m = arrayListA;
        bVar.f10326b = new C4655q(c4654p);
        this.f32565n = true;
        return true;
    }

    @Override // h1.AbstractC3585j
    public final void d(boolean z3) {
        super.d(z3);
        if (z3) {
            this.f32565n = false;
        }
    }
}
