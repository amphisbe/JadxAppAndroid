package p1;

import A0.A;
import A0.u;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.video.bt.component.e;
import g6.d;
import i1.AbstractC3665a;
import java.util.List;

/* JADX INFO: renamed from: p1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4187a extends AbstractC3665a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u f35816m = new u();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f35817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f35818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f35819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f35820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f35821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f35822s;

    public C4187a(List list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f35818o = 0;
            this.f35819p = -1;
            this.f35820q = C.SANS_SERIF_NAME;
            this.f35817n = false;
            this.f35821r = 0.85f;
            this.f35822s = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f35818o = bArr[24];
        this.f35819p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f35820q = "Serif".equals(new String(bArr, 43, bArr.length - 43, d.f32332c)) ? C.SERIF_NAME : str;
        int i7 = bArr[25] * 20;
        this.f35822s = i7;
        boolean z3 = (bArr[0] & 32) != 0;
        this.f35817n = z3;
        if (z3) {
            this.f35821r = A.i(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i7, 0.0f, 0.95f);
        } else {
            this.f35821r = 0.85f;
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, int i7, int i9, int i10, int i11, int i12) {
        if (i7 != i9) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i7 >>> 8) | ((i7 & 255) << 24)), i10, i11, i12 | 33);
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, int i7, int i9, int i10, int i11, int i12) {
        if (i7 != i9) {
            int i13 = i12 | 33;
            boolean z3 = (i7 & 1) != 0;
            boolean z7 = (i7 & 2) != 0;
            if (z3) {
                if (z7) {
                    e.n(3, i10, i11, i13, spannableStringBuilder);
                } else {
                    e.n(1, i10, i11, i13, spannableStringBuilder);
                }
            } else if (z7) {
                e.n(2, i10, i11, i13, spannableStringBuilder);
            }
            boolean z10 = (i7 & 4) != 0;
            if (z10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, i13);
            }
            if (z10 || z3 || z7) {
                return;
            }
            e.n(0, i10, i11, i13, spannableStringBuilder);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    @Override // i1.AbstractC3665a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final i1.b a(byte[] r23, int r24, boolean r25) throws i1.d {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.C4187a.a(byte[], int, boolean):i1.b");
    }
}
