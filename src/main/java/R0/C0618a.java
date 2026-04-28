package R0;

import M.InterfaceC0592z;
import M.L0;
import android.util.Log;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import g1.C3500b;
import g1.InterfaceC3502d;
import java.lang.reflect.Array;
import y0.C4655q;

/* JADX INFO: renamed from: R0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0618a implements InterfaceC0592z, InterfaceC3502d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f6807d;

    public /* synthetic */ C0618a(int i7, int i9, int i10, Object obj) {
        this.f6804a = i10;
        this.f6805b = i7;
        this.f6806c = i9;
        this.f6807d = obj;
    }

    @Override // g1.InterfaceC3502d
    public int a() {
        return this.f6805b;
    }

    public byte b(int i7, int i9) {
        return ((byte[][]) this.f6807d)[i9][i7];
    }

    public void c(int i7, int i9, int i10) {
        ((byte[][]) this.f6807d)[i9][i7] = (byte) i10;
    }

    public void d(int i7, int i9, boolean z3) {
        ((byte[][]) this.f6807d)[i9][i7] = z3 ? (byte) 1 : (byte) 0;
    }

    @Override // g1.InterfaceC3502d
    public int getSampleCount() {
        return this.f6806c;
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        int i7 = l0.f5489a.g(7).f2031b;
        View view2 = (View) this.f6807d;
        int i9 = this.f6805b;
        if (i9 >= 0) {
            view2.getLayoutParams().height = i9 + i7;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f6806c + i7, view2.getPaddingRight(), view2.getPaddingBottom());
        return l0;
    }

    @Override // g1.InterfaceC3502d
    public int readNextSampleSize() {
        int i7 = this.f6805b;
        return i7 == -1 ? ((A0.u) this.f6807d).r() : i7;
    }

    public String toString() {
        switch (this.f6804a) {
            case 5:
                int i7 = this.f6805b;
                int i9 = this.f6806c;
                StringBuilder sb2 = new StringBuilder((i7 * 2 * i9) + 2);
                for (int i10 = 0; i10 < i9; i10++) {
                    byte[] bArr = ((byte[][]) this.f6807d)[i10];
                    for (int i11 = 0; i11 < i7; i11++) {
                        byte b8 = bArr[i11];
                        if (b8 == 0) {
                            sb2.append(" 0");
                        } else if (b8 != 1) {
                            sb2.append("  ");
                        } else {
                            sb2.append(" 1");
                        }
                    }
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C0618a() {
        this.f6804a = 1;
        this.f6807d = new C0618a[256];
        this.f6805b = 0;
        this.f6806c = 0;
    }

    public C0618a(int i7, int i9, int i10) {
        this.f6804a = i10;
        switch (i10) {
            case 5:
                this.f6807d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i9, i7);
                this.f6805b = i7;
                this.f6806c = i9;
                break;
            default:
                this.f6807d = null;
                this.f6805b = i7;
                int i11 = i9 & 7;
                this.f6806c = i11 == 0 ? 8 : i11;
                break;
        }
    }

    public C0618a(View view, int i7, int i9) {
        this.f6804a = 2;
        this.f6805b = i7;
        this.f6807d = view;
        this.f6806c = i9;
    }

    public C0618a(C3500b c3500b, C4655q c4655q) {
        this.f6804a = 3;
        A0.u uVar = c3500b.f32031c;
        this.f6807d = uVar;
        uVar.y(12);
        int iR = uVar.r();
        if (MimeTypes.AUDIO_RAW.equals(c4655q.f39178l)) {
            int iP = A0.A.p(c4655q.f39163A, c4655q.f39191y);
            if (iR == 0 || iR % iP != 0) {
                StringBuilder sb2 = new StringBuilder(88);
                sb2.append("Audio sample size mismatch. stsd sample size: ");
                sb2.append(iP);
                sb2.append(", stsz sample size: ");
                sb2.append(iR);
                Log.w("AtomParsers", sb2.toString());
                iR = iP;
            }
        }
        this.f6805b = iR == 0 ? -1 : iR;
        this.f6806c = uVar.r();
    }
}
