package J0;

import A0.A;
import A0.x;
import F0.AbstractC0458e;
import F0.C0459f;
import F0.C0460g;
import F0.C0464k;
import L0.T;
import R0.AbstractC0619b;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import m.AbstractC3879d;
import y0.AbstractC4645g;
import y0.AbstractC4653o;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends AbstractC0458e {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final byte[] f4241C0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public V6.c f4242A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public long f4243A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public V6.c f4244B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f4245B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public MediaCrypto f4246C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f4247D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final long f4248E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f4249F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f4250G;
    public l H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C4655q f4251I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public MediaFormat f4252J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f4253K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f4254L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayDeque f4255M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public o f4256N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public n f4257O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f4258P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f4259Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f4260R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f4261S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f4262T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4263U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4264V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f4265W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f4266X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f4267Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f4268Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public i f4269a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f4270b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4271c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f4272d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ByteBuffer f4273e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f4274f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f4275g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f4276h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f4277i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4278j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f4279k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f4280l;
    public int l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f4281m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f4282m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f4283n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4284n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final E0.f f4285o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f4286o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final E0.f f4287p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f4288p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final E0.f f4289q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f4290q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final h f4291r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f4292r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final x f4293s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f4294s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f4295t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f4296t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final MediaCodec.BufferInfo f4297u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f4298u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long[] f4299v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f4300v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long[] f4301w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f4302w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long[] f4303x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public C0464k f4304x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C4655q f4305y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public C0459f f4306y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C4655q f4307z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f4308z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i7, k kVar, float f5) {
        super(i7);
        q qVar = q.f4309b;
        this.f4280l = kVar;
        this.f4281m = qVar;
        this.f4283n = f5;
        this.f4285o = new E0.f(0);
        this.f4287p = new E0.f(0);
        this.f4289q = new E0.f(2);
        h hVar = new h(2);
        hVar.k = 32;
        this.f4291r = hVar;
        x xVar = new x();
        xVar.f76c = new long[10];
        xVar.f77d = new Object[10];
        this.f4293s = xVar;
        this.f4295t = new ArrayList();
        this.f4297u = new MediaCodec.BufferInfo();
        this.f4249F = 1.0f;
        this.f4250G = 1.0f;
        this.f4248E = -9223372036854775807L;
        this.f4299v = new long[10];
        this.f4301w = new long[10];
        this.f4303x = new long[10];
        this.f4308z0 = -9223372036854775807L;
        this.f4243A0 = -9223372036854775807L;
        hVar.q(0);
        hVar.f2059d.order(ByteOrder.nativeOrder());
        this.f4254L = -1.0f;
        this.f4258P = 0;
        this.l0 = 0;
        this.f4271c0 = -1;
        this.f4272d0 = -1;
        this.f4270b0 = -9223372036854775807L;
        this.f4292r0 = -9223372036854775807L;
        this.f4294s0 = -9223372036854775807L;
        this.f4282m0 = 0;
        this.f4284n0 = 0;
    }

    public final boolean A(long j, long j9) throws C0464k {
        boolean z3;
        boolean z7;
        MediaCodec.BufferInfo bufferInfo;
        boolean zX;
        int iK;
        boolean z10;
        boolean z11 = this.f4272d0 >= 0;
        MediaCodec.BufferInfo bufferInfo2 = this.f4297u;
        if (!z11) {
            if (this.f4263U && this.f4288p0) {
                try {
                    iK = this.H.k(bufferInfo2);
                } catch (IllegalStateException unused) {
                    W();
                    if (this.f4298u0) {
                        Z();
                    }
                    return false;
                }
            } else {
                iK = this.H.k(bufferInfo2);
            }
            if (iK < 0) {
                if (iK != -2) {
                    if (this.f4268Z && (this.f4296t0 || this.f4282m0 == 2)) {
                        W();
                    }
                    return false;
                }
                this.f4290q0 = true;
                MediaFormat mediaFormatB = this.H.b();
                if (this.f4258P != 0 && mediaFormatB.getInteger("width") == 32 && mediaFormatB.getInteger("height") == 32) {
                    this.f4267Y = true;
                } else {
                    if (this.f4265W) {
                        mediaFormatB.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, 1);
                    }
                    this.f4252J = mediaFormatB;
                    this.f4253K = true;
                }
                return true;
            }
            if (this.f4267Y) {
                this.f4267Y = false;
                this.H.n(iK, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                W();
                return false;
            }
            this.f4272d0 = iK;
            ByteBuffer byteBufferS = this.H.s(iK);
            this.f4273e0 = byteBufferS;
            if (byteBufferS != null) {
                byteBufferS.position(bufferInfo2.offset);
                this.f4273e0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f4264V && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j10 = this.f4292r0;
                if (j10 != -9223372036854775807L) {
                    bufferInfo2.presentationTimeUs = j10;
                }
            }
            long j11 = bufferInfo2.presentationTimeUs;
            ArrayList arrayList = this.f4295t;
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    z10 = false;
                    break;
                }
                if (((Long) arrayList.get(i7)).longValue() == j11) {
                    arrayList.remove(i7);
                    z10 = true;
                    break;
                }
                i7++;
            }
            this.f4274f0 = z10;
            long j12 = this.f4294s0;
            long j13 = bufferInfo2.presentationTimeUs;
            this.f4275g0 = j12 == j13;
            j0(j13);
        }
        if (this.f4263U && this.f4288p0) {
            try {
                z3 = true;
                z7 = false;
                try {
                    zX = X(j, j9, this.H, this.f4273e0, this.f4272d0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f4274f0, this.f4275g0, this.f4307z);
                    bufferInfo = bufferInfo2;
                } catch (IllegalStateException unused2) {
                    W();
                    if (this.f4298u0) {
                        Z();
                    }
                    return z7;
                }
            } catch (IllegalStateException unused3) {
                z7 = false;
            }
        } else {
            z3 = true;
            z7 = false;
            bufferInfo = bufferInfo2;
            zX = X(j, j9, this.H, this.f4273e0, this.f4272d0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f4274f0, this.f4275g0, this.f4307z);
        }
        if (zX) {
            T(bufferInfo.presentationTimeUs);
            boolean z12 = (bufferInfo.flags & 4) != 0 ? z3 : z7;
            this.f4272d0 = -1;
            this.f4273e0 = null;
            if (!z12) {
                return z3;
            }
            W();
        }
        return z7;
    }

    public final boolean B() throws C0464k {
        boolean z3;
        l lVar = this.H;
        if (lVar == null || this.f4282m0 == 2 || this.f4296t0) {
            return false;
        }
        if (this.f4271c0 < 0) {
            int iJ = lVar.j();
            this.f4271c0 = iJ;
            if (iJ < 0) {
                return false;
            }
            this.f4287p.f2059d = this.H.d(iJ);
            this.f4287p.o();
        }
        if (this.f4282m0 == 1) {
            if (!this.f4268Z) {
                this.f4288p0 = true;
                this.H.m(this.f4271c0, 0, 4, 0L);
                this.f4271c0 = -1;
                this.f4287p.f2059d = null;
            }
            this.f4282m0 = 2;
            return false;
        }
        if (this.f4266X) {
            this.f4266X = false;
            this.f4287p.f2059d.put(f4241C0);
            this.H.m(this.f4271c0, 38, 0, 0L);
            this.f4271c0 = -1;
            this.f4287p.f2059d = null;
            this.f4286o0 = true;
            return true;
        }
        if (this.l0 == 1) {
            for (int i7 = 0; i7 < this.f4251I.f39180n.size(); i7++) {
                this.f4287p.f2059d.put((byte[]) this.f4251I.f39180n.get(i7));
            }
            this.l0 = 2;
        }
        int iPosition = this.f4287p.f2059d.position();
        qc.c cVar = this.f2761b;
        cVar.c();
        try {
            int iO = o(cVar, this.f4287p, 0);
            if (e()) {
                this.f4294s0 = this.f4292r0;
            }
            if (iO == -3) {
                return false;
            }
            if (iO == -5) {
                if (this.l0 == 2) {
                    this.f4287p.o();
                    this.l0 = 1;
                }
                R(cVar);
                return true;
            }
            if (this.f4287p.f(4)) {
                if (this.l0 == 2) {
                    this.f4287p.o();
                    this.l0 = 1;
                }
                this.f4296t0 = true;
                if (!this.f4286o0) {
                    W();
                    return false;
                }
                try {
                    if (!this.f4268Z) {
                        this.f4288p0 = true;
                        this.H.m(this.f4271c0, 0, 4, 0L);
                        this.f4271c0 = -1;
                        this.f4287p.f2059d = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e2) {
                    throw b(e2, this.f4305y, false, AbstractC4645g.a(e2.getErrorCode()));
                }
            }
            if (!this.f4286o0 && !this.f4287p.f(1)) {
                this.f4287p.o();
                if (this.l0 == 2) {
                    this.l0 = 1;
                }
                return true;
            }
            boolean zF = this.f4287p.f(1073741824);
            if (zF) {
                E0.b bVar = this.f4287p.f2058c;
                if (iPosition == 0) {
                    bVar.getClass();
                } else {
                    if (bVar.f2052d == null) {
                        int[] iArr = new int[1];
                        bVar.f2052d = iArr;
                        bVar.f2057i.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = bVar.f2052d;
                    iArr2[0] = iArr2[0] + iPosition;
                }
            }
            if (this.f4259Q && !zF) {
                ByteBuffer byteBuffer = this.f4287p.f2059d;
                int iPosition2 = byteBuffer.position();
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    int i11 = i9 + 1;
                    if (i11 >= iPosition2) {
                        byteBuffer.clear();
                        break;
                    }
                    int i12 = byteBuffer.get(i9) & 255;
                    if (i10 == 3) {
                        if (i12 == 1 && (byteBuffer.get(i11) & 31) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            byteBufferDuplicate.position(i9 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer.position(0);
                            byteBuffer.put(byteBufferDuplicate);
                            break;
                        }
                    } else if (i12 == 0) {
                        i10++;
                    }
                    if (i12 != 0) {
                        i10 = 0;
                    }
                    i9 = i11;
                }
                if (this.f4287p.f2059d.position() == 0) {
                    return true;
                }
                this.f4259Q = false;
            }
            E0.f fVar = this.f4287p;
            long jMax = fVar.f2061f;
            i iVar = this.f4269a0;
            if (iVar != null) {
                C4655q c4655q = this.f4305y;
                if (iVar.f4223b == 0) {
                    iVar.f4222a = jMax;
                }
                if (iVar.f4224c) {
                    z3 = zF;
                    long j = this.f4292r0;
                    i iVar2 = this.f4269a0;
                    C4655q c4655q2 = this.f4305y;
                    iVar2.getClass();
                    this.f4292r0 = Math.max(j, Math.max(0L, ((iVar2.f4223b - 529) * 1000000) / c4655q2.f39192z) + iVar2.f4222a);
                    jMax = jMax;
                } else {
                    ByteBuffer byteBuffer2 = fVar.f2059d;
                    byteBuffer2.getClass();
                    int i13 = 0;
                    for (int i14 = 0; i14 < 4; i14++) {
                        i13 = (i13 << 8) | (byteBuffer2.get(i14) & 255);
                    }
                    int iP = AbstractC0619b.p(i13);
                    if (iP == -1) {
                        iVar.f4224c = true;
                        iVar.f4223b = 0L;
                        iVar.f4222a = fVar.f2061f;
                        Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                        jMax = fVar.f2061f;
                        z3 = zF;
                        long j9 = this.f4292r0;
                        i iVar22 = this.f4269a0;
                        C4655q c4655q22 = this.f4305y;
                        iVar22.getClass();
                        this.f4292r0 = Math.max(j9, Math.max(0L, ((iVar22.f4223b - 529) * 1000000) / c4655q22.f39192z) + iVar22.f4222a);
                        jMax = jMax;
                    } else {
                        z3 = zF;
                        jMax = Math.max(0L, ((iVar.f4223b - 529) * 1000000) / c4655q.f39192z) + iVar.f4222a;
                        iVar.f4223b += (long) iP;
                        long j92 = this.f4292r0;
                        i iVar222 = this.f4269a0;
                        C4655q c4655q222 = this.f4305y;
                        iVar222.getClass();
                        this.f4292r0 = Math.max(j92, Math.max(0L, ((iVar222.f4223b - 529) * 1000000) / c4655q222.f39192z) + iVar222.f4222a);
                        jMax = jMax;
                    }
                }
            } else {
                z3 = zF;
            }
            if (this.f4287p.f(Integer.MIN_VALUE)) {
                this.f4295t.add(Long.valueOf(jMax));
            }
            if (this.f4300v0) {
                x xVar = this.f4293s;
                C4655q c4655q3 = this.f4305y;
                synchronized (xVar) {
                    int i15 = xVar.f75b;
                    if (i15 > 0) {
                        if (jMax <= ((long[]) xVar.f76c)[((xVar.f74a + i15) - 1) % ((Object[]) xVar.f77d).length]) {
                            synchronized (xVar) {
                                xVar.f74a = 0;
                                xVar.f75b = 0;
                                Arrays.fill((Object[]) xVar.f77d, (Object) null);
                            }
                        }
                    }
                    xVar.k();
                    int i16 = xVar.f74a;
                    int i17 = xVar.f75b;
                    Object[] objArr = (Object[]) xVar.f77d;
                    int length = (i16 + i17) % objArr.length;
                    ((long[]) xVar.f76c)[length] = jMax;
                    objArr[length] = c4655q3;
                    xVar.f75b = i17 + 1;
                }
                this.f4300v0 = false;
            }
            this.f4292r0 = Math.max(this.f4292r0, jMax);
            this.f4287p.r();
            if (this.f4287p.f(C.ENCODING_PCM_MU_LAW)) {
                K(this.f4287p);
            }
            V(this.f4287p);
            try {
                if (z3) {
                    this.H.g(this.f4271c0, this.f4287p.f2058c, jMax);
                } else {
                    this.H.m(this.f4271c0, this.f4287p.f2059d.limit(), 0, jMax);
                }
                this.f4271c0 = -1;
                this.f4287p.f2059d = null;
                this.f4286o0 = true;
                this.l0 = 0;
                this.f4306y0.getClass();
                return true;
            } catch (MediaCodec.CryptoException e10) {
                throw b(e10, this.f4305y, false, AbstractC4645g.a(e10.getErrorCode()));
            }
        } catch (E0.e e11) {
            O(e11);
            Y(0);
            C();
            return true;
        }
    }

    public final void C() {
        try {
            this.H.flush();
        } finally {
            b0();
        }
    }

    public final boolean D() {
        if (this.H == null) {
            return false;
        }
        if (this.f4284n0 == 3 || this.f4260R || ((this.f4261S && !this.f4290q0) || (this.f4262T && this.f4288p0))) {
            Z();
            return true;
        }
        C();
        return false;
    }

    public final List E(boolean z3) {
        C4655q c4655q = this.f4305y;
        q qVar = this.f4281m;
        List listH = H(qVar, c4655q, z3);
        if (listH.isEmpty() && z3) {
            listH = H(qVar, this.f4305y, false);
            if (!listH.isEmpty()) {
                String str = this.f4305y.f39178l;
                String strValueOf = String.valueOf(listH);
                StringBuilder sbB = AbstractC4653o.b(strValueOf.length() + AbstractC3879d.g(99, str), "Drm session requires secure decoder for ", str, ", but no secure decoder available. Trying to proceed with ", strValueOf);
                sbB.append(".");
                Log.w("MediaCodecRenderer", sbB.toString());
            }
        }
        return listH;
    }

    public boolean F() {
        return false;
    }

    public abstract float G(float f5, C4655q[] c4655qArr);

    public abstract List H(q qVar, C4655q c4655q, boolean z3);

    public final I0.i I(V6.c cVar) {
        cVar.getClass();
        return null;
    }

    public abstract A5.e J(n nVar, C4655q c4655q, MediaCrypto mediaCrypto, float f5);

    public void K(E0.f fVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(J0.n r17, android.media.MediaCrypto r18) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.p.L(J0.n, android.media.MediaCrypto):void");
    }

    public final void M() throws C0464k {
        C4655q c4655q;
        if (this.H != null || this.f4276h0 || (c4655q = this.f4305y) == null) {
            return;
        }
        if (this.f4244B == null && f0(c4655q)) {
            C4655q c4655q2 = this.f4305y;
            y();
            String str = c4655q2.f39178l;
            boolean zEquals = MimeTypes.AUDIO_AAC.equals(str);
            h hVar = this.f4291r;
            if (zEquals || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                hVar.getClass();
                hVar.k = 32;
            } else {
                hVar.getClass();
                hVar.k = 1;
            }
            this.f4276h0 = true;
            return;
        }
        d0(this.f4244B);
        String str2 = this.f4305y.f39178l;
        V6.c cVar = this.f4242A;
        if (cVar != null) {
            if (this.f4246C == null) {
                I(cVar);
                if (this.f4242A.p() == null) {
                    return;
                }
            }
            if (I0.i.f3888a) {
                int iA = this.f4242A.A();
                if (iA == 1) {
                    I0.b bVarP = this.f4242A.p();
                    bVarP.getClass();
                    throw b(bVarP, this.f4305y, false, bVarP.f3881a);
                }
                if (iA != 4) {
                    return;
                }
            }
        }
        try {
            N(this.f4246C, this.f4247D);
        } catch (o e2) {
            throw b(e2, this.f4305y, false, 4001);
        }
    }

    public final void N(MediaCrypto mediaCrypto, boolean z3) throws o {
        String diagnosticInfo;
        if (this.f4255M == null) {
            try {
                List listE = E(z3);
                this.f4255M = new ArrayDeque();
                if (!listE.isEmpty()) {
                    this.f4255M.add((n) listE.get(0));
                }
                this.f4256N = null;
            } catch (t e2) {
                throw new o(this.f4305y, e2, z3, -49998);
            }
        }
        if (this.f4255M.isEmpty()) {
            throw new o(this.f4305y, null, z3, -49999);
        }
        while (this.H == null) {
            n nVar = (n) this.f4255M.peekFirst();
            if (!e0(nVar)) {
                return;
            }
            try {
                L(nVar, mediaCrypto);
            } catch (Exception e10) {
                String strValueOf = String.valueOf(nVar);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                sb2.append("Failed to initialize decoder: ");
                sb2.append(strValueOf);
                A0.b.s("MediaCodecRenderer", sb2.toString(), e10);
                this.f4255M.removeFirst();
                C4655q c4655q = this.f4305y;
                String str = nVar.f4230a;
                String strValueOf2 = String.valueOf(c4655q);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + AbstractC3879d.g(23, str));
                sb3.append("Decoder init failed: ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(strValueOf2);
                String string = sb3.toString();
                String str2 = c4655q.f39178l;
                if (A.f7a >= 21) {
                    diagnosticInfo = e10 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e10).getDiagnosticInfo() : null;
                } else {
                    diagnosticInfo = null;
                }
                o oVar = new o(string, e10, str2, z3, nVar, diagnosticInfo);
                O(oVar);
                o oVar2 = this.f4256N;
                if (oVar2 == null) {
                    this.f4256N = oVar;
                } else {
                    this.f4256N = new o(oVar2.getMessage(), oVar2.getCause(), oVar2.f4237a, oVar2.f4238b, oVar2.f4239c, oVar2.f4240d);
                }
                if (this.f4255M.isEmpty()) {
                    throw this.f4256N;
                }
            }
        }
        this.f4255M = null;
    }

    public abstract void O(Exception exc);

    public abstract void P(String str, long j, long j9);

    public abstract void Q(String str);

    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public F0.C0460g R(qc.c r13) throws F0.C0464k {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.p.R(qc.c):F0.g");
    }

    public abstract void S(C4655q c4655q, MediaFormat mediaFormat);

    public void T(long j) {
        while (true) {
            int i7 = this.f4245B0;
            if (i7 == 0) {
                return;
            }
            long[] jArr = this.f4303x;
            if (j < jArr[0]) {
                return;
            }
            long[] jArr2 = this.f4299v;
            this.f4308z0 = jArr2[0];
            long[] jArr3 = this.f4301w;
            this.f4243A0 = jArr3[0];
            int i9 = i7 - 1;
            this.f4245B0 = i9;
            System.arraycopy(jArr2, 1, jArr2, 0, i9);
            System.arraycopy(jArr3, 1, jArr3, 0, this.f4245B0);
            System.arraycopy(jArr, 1, jArr, 0, this.f4245B0);
            U();
        }
    }

    public abstract void U();

    public abstract void V(E0.f fVar);

    public final void W() throws C0464k {
        int i7 = this.f4284n0;
        if (i7 == 1) {
            C();
            return;
        }
        if (i7 == 2) {
            C();
            i0();
        } else if (i7 != 3) {
            this.f4298u0 = true;
            a0();
        } else {
            Z();
            M();
        }
    }

    public abstract boolean X(long j, long j9, l lVar, ByteBuffer byteBuffer, int i7, int i9, int i10, long j10, boolean z3, boolean z7, C4655q c4655q);

    public final boolean Y(int i7) throws C0464k {
        qc.c cVar = this.f2761b;
        cVar.c();
        E0.f fVar = this.f4285o;
        fVar.o();
        int iO = o(cVar, fVar, i7 | 4);
        if (iO == -5) {
            R(cVar);
            return true;
        }
        if (iO != -4 || !fVar.f(4)) {
            return false;
        }
        this.f4296t0 = true;
        W();
        return false;
    }

    public final void Z() {
        try {
            l lVar = this.H;
            if (lVar != null) {
                lVar.release();
                this.f4306y0.getClass();
                Q(this.f4257O.f4230a);
            }
            this.H = null;
            try {
                MediaCrypto mediaCrypto = this.f4246C;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.H = null;
            try {
                MediaCrypto mediaCrypto2 = this.f4246C;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void a0() {
    }

    public void b0() {
        this.f4271c0 = -1;
        this.f4287p.f2059d = null;
        this.f4272d0 = -1;
        this.f4273e0 = null;
        this.f4270b0 = -9223372036854775807L;
        this.f4288p0 = false;
        this.f4286o0 = false;
        this.f4266X = false;
        this.f4267Y = false;
        this.f4274f0 = false;
        this.f4275g0 = false;
        this.f4295t.clear();
        this.f4292r0 = -9223372036854775807L;
        this.f4294s0 = -9223372036854775807L;
        i iVar = this.f4269a0;
        if (iVar != null) {
            iVar.f4222a = 0L;
            iVar.f4223b = 0L;
            iVar.f4224c = false;
        }
        this.f4282m0 = 0;
        this.f4284n0 = 0;
        this.l0 = this.f4279k0 ? 1 : 0;
    }

    public final void c0() {
        b0();
        this.f4304x0 = null;
        this.f4269a0 = null;
        this.f4255M = null;
        this.f4257O = null;
        this.f4251I = null;
        this.f4252J = null;
        this.f4253K = false;
        this.f4290q0 = false;
        this.f4254L = -1.0f;
        this.f4258P = 0;
        this.f4259Q = false;
        this.f4260R = false;
        this.f4261S = false;
        this.f4262T = false;
        this.f4263U = false;
        this.f4264V = false;
        this.f4265W = false;
        this.f4268Z = false;
        this.f4279k0 = false;
        this.l0 = 0;
        this.f4247D = false;
    }

    public final void d0(V6.c cVar) {
        V6.c cVar2 = this.f4242A;
        if (cVar2 != cVar) {
            if (cVar != null) {
                cVar.g(null);
            }
            if (cVar2 != null) {
                cVar2.D(null);
            }
        }
        this.f4242A = cVar;
    }

    public boolean e0(n nVar) {
        return true;
    }

    @Override // F0.AbstractC0458e
    public boolean f() {
        return this.f4298u0;
    }

    public boolean f0(C4655q c4655q) {
        return false;
    }

    @Override // F0.AbstractC0458e
    public boolean g() {
        boolean zIsReady;
        if (this.f4305y == null) {
            return false;
        }
        if (e()) {
            zIsReady = this.j;
        } else {
            T t10 = this.f2765f;
            t10.getClass();
            zIsReady = t10.isReady();
        }
        if (!zIsReady) {
            if (!(this.f4272d0 >= 0) && (this.f4270b0 == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.f4270b0)) {
                return false;
            }
        }
        return true;
    }

    public abstract int g0(q qVar, C4655q c4655q);

    public final boolean h0(C4655q c4655q) throws C0464k {
        if (A.f7a >= 23 && this.H != null && this.f4284n0 != 3 && this.f2764e != 0) {
            float f5 = this.f4250G;
            C4655q[] c4655qArr = this.f2766g;
            c4655qArr.getClass();
            float fG = G(f5, c4655qArr);
            float f10 = this.f4254L;
            if (f10 == fG) {
                return true;
            }
            if (fG == -1.0f) {
                if (this.f4286o0) {
                    this.f4282m0 = 1;
                    this.f4284n0 = 3;
                    return false;
                }
                Z();
                M();
                return false;
            }
            if (f10 == -1.0f && fG <= this.f4283n) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fG);
            this.H.h(bundle);
            this.f4254L = fG;
        }
        return true;
    }

    public final void i0() throws C0464k {
        try {
            MediaCrypto mediaCrypto = this.f4246C;
            I(this.f4244B).getClass();
            mediaCrypto.setMediaDrmSession(null);
            d0(this.f4244B);
            this.f4282m0 = 0;
            this.f4284n0 = 0;
        } catch (MediaCryptoException e2) {
            throw b(e2, this.f4305y, false, 6006);
        }
    }

    @Override // F0.AbstractC0458e
    public void j(long j, boolean z3) throws C0464k {
        int i7;
        this.f4296t0 = false;
        this.f4298u0 = false;
        this.f4302w0 = false;
        if (this.f4276h0) {
            this.f4291r.o();
            this.f4289q.o();
            this.f4277i0 = false;
        } else if (D()) {
            M();
        }
        x xVar = this.f4293s;
        synchronized (xVar) {
            i7 = xVar.f75b;
        }
        if (i7 > 0) {
            this.f4300v0 = true;
        }
        x xVar2 = this.f4293s;
        synchronized (xVar2) {
            xVar2.f74a = 0;
            xVar2.f75b = 0;
            Arrays.fill((Object[]) xVar2.f77d, (Object) null);
        }
        int i9 = this.f4245B0;
        if (i9 != 0) {
            int i10 = i9 - 1;
            this.f4243A0 = this.f4301w[i10];
            this.f4308z0 = this.f4299v[i10];
            this.f4245B0 = 0;
        }
    }

    public final void j0(long j) {
        Object objO;
        Object objO2;
        x xVar = this.f4293s;
        synchronized (xVar) {
            objO = null;
            objO2 = null;
            while (xVar.f75b > 0 && j - ((long[]) xVar.f76c)[xVar.f74a] >= 0) {
                objO2 = xVar.o();
            }
        }
        C4655q c4655q = (C4655q) objO2;
        if (c4655q == null && this.f4253K) {
            x xVar2 = this.f4293s;
            synchronized (xVar2) {
                if (xVar2.f75b != 0) {
                    objO = xVar2.o();
                }
            }
            c4655q = (C4655q) objO;
        }
        if (c4655q != null) {
            this.f4307z = c4655q;
        } else if (!this.f4253K || this.f4307z == null) {
            return;
        }
        S(this.f4307z, this.f4252J);
        this.f4253K = false;
    }

    @Override // F0.AbstractC0458e
    public final void n(C4655q[] c4655qArr, long j, long j9) {
        if (this.f4243A0 == -9223372036854775807L) {
            A0.b.g(this.f4308z0 == -9223372036854775807L);
            this.f4308z0 = j;
            this.f4243A0 = j9;
            return;
        }
        int i7 = this.f4245B0;
        long[] jArr = this.f4301w;
        if (i7 == jArr.length) {
            long j10 = jArr[i7 - 1];
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Too many stream changes, so dropping offset: ");
            sb2.append(j10);
            Log.w("MediaCodecRenderer", sb2.toString());
        } else {
            this.f4245B0 = i7 + 1;
        }
        int i9 = this.f4245B0 - 1;
        this.f4299v[i9] = j;
        jArr[i9] = j9;
        this.f4303x[i9] = this.f4292r0;
    }

    @Override // F0.AbstractC0458e
    public final void p(long j, long j9) throws C0464k {
        boolean z3 = false;
        if (this.f4302w0) {
            this.f4302w0 = false;
            W();
        }
        C0464k c0464k = this.f4304x0;
        if (c0464k != null) {
            this.f4304x0 = null;
            throw c0464k;
        }
        try {
            if (this.f4298u0) {
                a0();
                return;
            }
            if (this.f4305y != null || Y(2)) {
                M();
                if (this.f4276h0) {
                    A0.b.b("bypassRender");
                    while (v(j, j9)) {
                    }
                    A0.b.k();
                } else if (this.H != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    A0.b.b("drainAndFeed");
                    while (A(j, j9)) {
                        long j10 = this.f4248E;
                        if (!(j10 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j10)) {
                            break;
                        }
                    }
                    while (B()) {
                        long j11 = this.f4248E;
                        if (!(j11 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j11)) {
                            break;
                        }
                    }
                    A0.b.k();
                } else {
                    this.f4306y0.getClass();
                    T t10 = this.f2765f;
                    t10.getClass();
                    t10.skipData(j - this.f2767h);
                    Y(1);
                }
                synchronized (this.f4306y0) {
                }
            }
        } catch (IllegalStateException e2) {
            int i7 = A.f7a;
            if (i7 < 21 || !(e2 instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            O(e2);
            if (i7 >= 21) {
                if (e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).isRecoverable() : false) {
                    z3 = true;
                }
            }
            if (z3) {
                Z();
            }
            throw b(x(e2, this.f4257O), this.f4305y, z3, 4003);
        }
    }

    @Override // F0.AbstractC0458e
    public void s(float f5, float f10) throws C0464k {
        this.f4249F = f5;
        this.f4250G = f10;
        h0(this.f4251I);
    }

    @Override // F0.AbstractC0458e
    public final int t(C4655q c4655q) throws C0464k {
        try {
            return g0(this.f4281m, c4655q);
        } catch (t e2) {
            throw b(e2, c4655q, false, 4002);
        }
    }

    @Override // F0.AbstractC0458e
    public final int u() {
        return 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final boolean v(long j, long j9) throws C0464k {
        boolean z3;
        h hVar;
        A0.b.g(!this.f4298u0);
        h hVar2 = this.f4291r;
        int i7 = hVar2.j;
        if (!(i7 > 0)) {
            z3 = 0;
            hVar = hVar2;
        } else {
            if (!X(j, j9, null, hVar2.f2059d, this.f4272d0, 0, i7, hVar2.f2061f, hVar2.f(Integer.MIN_VALUE), hVar2.f(4), this.f4307z)) {
                return false;
            }
            hVar = hVar2;
            T(hVar.f4221i);
            hVar.o();
            z3 = 0;
        }
        if (this.f4296t0) {
            this.f4298u0 = true;
            return z3;
        }
        boolean z7 = this.f4277i0;
        E0.f fVar = this.f4289q;
        if (z7) {
            A0.b.g(hVar.s(fVar));
            this.f4277i0 = z3;
        }
        if (this.f4278j0) {
            if (hVar.j > 0) {
                return true;
            }
            y();
            this.f4278j0 = z3;
            M();
            if (!this.f4276h0) {
                return z3;
            }
        }
        A0.b.g(!this.f4296t0);
        qc.c cVar = this.f2761b;
        cVar.c();
        fVar.o();
        while (true) {
            fVar.o();
            int iO = o(cVar, fVar, z3);
            if (iO == -5) {
                R(cVar);
                break;
            }
            if (iO != -4) {
                if (iO != -3) {
                    throw new IllegalStateException();
                }
            } else {
                if (fVar.f(4)) {
                    this.f4296t0 = true;
                    break;
                }
                if (this.f4300v0) {
                    C4655q c4655q = this.f4305y;
                    c4655q.getClass();
                    this.f4307z = c4655q;
                    S(c4655q, null);
                    this.f4300v0 = z3;
                }
                fVar.r();
                if (!hVar.s(fVar)) {
                    this.f4277i0 = true;
                    break;
                }
            }
        }
        if (hVar.j > 0) {
            hVar.r();
        }
        if (hVar.j > 0 || this.f4296t0 || this.f4278j0) {
            return true;
        }
        return z3;
    }

    public abstract C0460g w(n nVar, C4655q c4655q, C4655q c4655q2);

    public m x(IllegalStateException illegalStateException, n nVar) {
        return new m(illegalStateException, nVar);
    }

    public final void y() {
        this.f4278j0 = false;
        this.f4291r.o();
        this.f4289q.o();
        this.f4277i0 = false;
        this.f4276h0 = false;
    }

    public final boolean z() throws C0464k {
        if (this.f4286o0) {
            this.f4282m0 = 1;
            if (this.f4260R || this.f4262T) {
                this.f4284n0 = 3;
                return false;
            }
            this.f4284n0 = 2;
        } else {
            i0();
        }
        return true;
    }
}
