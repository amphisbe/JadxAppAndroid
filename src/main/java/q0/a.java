package Q0;

import A0.A;
import A0.u;
import E0.f;
import F0.AbstractC0458e;
import F0.U;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import qc.c;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC0458e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f6649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u f6650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6651n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public U f6652o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6653p;

    public a() {
        super(6);
        this.f6649l = new f(1);
        this.f6650m = new u();
    }

    @Override // F0.AbstractC0458e
    public final String d() {
        return "CameraMotionRenderer";
    }

    @Override // F0.AbstractC0458e
    public final boolean f() {
        return e();
    }

    @Override // F0.AbstractC0458e
    public final boolean g() {
        return true;
    }

    @Override // F0.AbstractC0458e
    public final void h() {
        U u10 = this.f6652o;
        if (u10 != null) {
            u10.b();
        }
    }

    @Override // F0.AbstractC0458e, F0.N
    public final void handleMessage(int i7, Object obj) {
        if (i7 == 8) {
            this.f6652o = (U) obj;
        }
    }

    @Override // F0.AbstractC0458e
    public final void j(long j, boolean z3) {
        this.f6653p = Long.MIN_VALUE;
        U u10 = this.f6652o;
        if (u10 != null) {
            u10.b();
        }
    }

    @Override // F0.AbstractC0458e
    public final void n(C4655q[] c4655qArr, long j, long j9) {
        this.f6651n = j9;
    }

    @Override // F0.AbstractC0458e
    public final void p(long j, long j9) {
        float[] fArr;
        while (!e() && this.f6653p < 100000 + j) {
            f fVar = this.f6649l;
            fVar.o();
            c cVar = this.f2761b;
            cVar.c();
            if (o(cVar, fVar, 0) != -4 || fVar.f(4)) {
                return;
            }
            this.f6653p = fVar.f2061f;
            if (this.f6652o != null && !fVar.f(Integer.MIN_VALUE)) {
                fVar.r();
                ByteBuffer byteBuffer = fVar.f2059d;
                int i7 = A.f7a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    u uVar = this.f6650m;
                    uVar.w(bArrArray, iLimit);
                    uVar.y(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i9 = 0; i9 < 3; i9++) {
                        fArr2[i9] = Float.intBitsToFloat(uVar.f());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f6652o.a(fArr, this.f6653p - this.f6651n);
                }
            }
        }
    }

    @Override // F0.AbstractC0458e
    public final int t(C4655q c4655q) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(c4655q.f39178l) ? 4 : 0;
    }
}
