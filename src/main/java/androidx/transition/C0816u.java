package androidx.transition;

import android.view.animation.AnimationUtils;
import androidx.fragment.app.RunnableC0755d;
import java.util.ArrayList;
import java.util.Arrays;
import o0.C4094e;
import o0.C4095f;
import o0.C4096g;

/* JADX INFO: renamed from: androidx.transition.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0816u extends y implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10312a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4095f f10315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B8.d f10316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RunnableC0755d f10317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f10318g;

    public C0816u(x xVar) {
        this.f10318g = xVar;
        B8.d dVar = new B8.d((byte) 0, 7);
        long[] jArr = new long[20];
        dVar.f577c = jArr;
        dVar.f578d = new float[20];
        dVar.f576b = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f10316e = dVar;
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void f(x xVar) {
        this.f10314c = true;
    }

    public final void g() {
        float fSqrt;
        int i7;
        if (this.f10315d != null) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f5 = this.f10312a;
        B8.d dVar = this.f10316e;
        int i9 = (dVar.f576b + 1) % 20;
        dVar.f576b = i9;
        ((long[]) dVar.f577c)[i9] = jCurrentAnimationTimeMillis;
        ((float[]) dVar.f578d)[i9] = f5;
        C4094e c4094e = new C4094e();
        float f10 = 0.0f;
        c4094e.f35275a = 0.0f;
        this.f10315d = new C4095f(c4094e);
        C4096g c4096g = new C4096g();
        c4096g.f35296b = 1.0f;
        int i10 = 0;
        c4096g.f35297c = false;
        c4096g.a(200.0f);
        C4095f c4095f = this.f10315d;
        c4095f.f35292m = c4096g;
        c4095f.f35283b = this.f10312a;
        c4095f.f35284c = true;
        if (c4095f.f35287f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = c4095f.f35291l;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        C4095f c4095f2 = this.f10315d;
        int i11 = dVar.f576b;
        long[] jArr = (long[]) dVar.f577c;
        long j = Long.MIN_VALUE;
        if (i11 != 0 || jArr[i11] != Long.MIN_VALUE) {
            long j9 = jArr[i11];
            long j10 = j9;
            while (true) {
                long j11 = jArr[i11];
                if (j11 == j) {
                    break;
                }
                float f11 = j9 - j11;
                float fAbs = Math.abs(j11 - j10);
                if (f11 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                if (i11 == 0) {
                    i11 = 20;
                }
                i11--;
                i10++;
                if (i10 >= 20) {
                    break;
                }
                j10 = j11;
                j = Long.MIN_VALUE;
            }
            if (i10 >= 2) {
                float[] fArr = (float[]) dVar.f578d;
                if (i10 == 2) {
                    int i12 = dVar.f576b;
                    int i13 = i12 == 0 ? 19 : i12 - 1;
                    float f12 = jArr[i12] - jArr[i13];
                    if (f12 != 0.0f) {
                        fSqrt = (fArr[i12] - fArr[i13]) / f12;
                    }
                } else {
                    int i14 = dVar.f576b;
                    int i15 = ((i14 - i10) + 21) % 20;
                    int i16 = (i14 + 21) % 20;
                    long j12 = jArr[i15];
                    float f13 = fArr[i15];
                    int i17 = i15 + 1;
                    int i18 = i17 % 20;
                    float f14 = 0.0f;
                    while (i18 != i16) {
                        long j13 = jArr[i18];
                        long[] jArr2 = jArr;
                        float f15 = j13 - j12;
                        if (f15 == f10) {
                            i7 = i16;
                        } else {
                            float f16 = fArr[i18];
                            i7 = i16;
                            float f17 = (f16 - f13) / f15;
                            float fAbs2 = (Math.abs(f17) * (f17 - ((float) (Math.sqrt(2.0f * Math.abs(f14)) * ((double) Math.signum(f14)))))) + f14;
                            if (i18 == i17) {
                                fAbs2 *= 0.5f;
                            }
                            f14 = fAbs2;
                            f13 = f16;
                            j12 = j13;
                        }
                        i18 = (i18 + 1) % 20;
                        jArr = jArr2;
                        i16 = i7;
                        f10 = 0.0f;
                    }
                    fSqrt = (float) (Math.sqrt(Math.abs(f14) * 2.0f) * ((double) Math.signum(f14)));
                }
                f10 = fSqrt * 1000.0f;
            }
        }
        c4095f2.f35282a = f10;
        this.f10315d.f35288g = this.f10318g.getTotalDurationMillis() + 1;
        C4095f c4095f3 = this.f10315d;
        c4095f3.f35289h = -1.0f;
        c4095f3.j = 4.0f;
        C0815t c0815t = new C0815t(this);
        ArrayList arrayList2 = c4095f3.k;
        if (arrayList2.contains(c0815t)) {
            return;
        }
        arrayList2.add(c0815t);
    }
}
