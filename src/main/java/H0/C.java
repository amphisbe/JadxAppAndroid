package H0;

import F0.C0459f;
import F0.C0460g;
import F0.C0464k;
import F0.C0475w;
import F0.Q;
import F0.T;
import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import y0.C4641c;
import y0.C4642d;
import y0.C4654p;
import y0.C4655q;
import y0.K;

/* JADX INFO: loaded from: classes.dex */
public final class C extends J0.p implements F0.C {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final Context f3535D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final l f3536E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final A f3537F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f3538G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f3539H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public C4655q f3540I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public long f3541J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f3542K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f3543L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f3544M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public C0475w f3545N0;

    public C(Context context, J0.k kVar, Handler handler, T t10, A a3) {
        super(1, kVar, 44100.0f);
        this.f3535D0 = context.getApplicationContext();
        this.f3537F0 = a3;
        this.f3536E0 = new l(handler, t10);
        a3.f3523p = new R1.q(this, 12);
    }

    @Override // J0.p
    public final float G(float f5, C4655q[] c4655qArr) {
        int iMax = -1;
        for (C4655q c4655q : c4655qArr) {
            int i7 = c4655q.f39192z;
            if (i7 != -1) {
                iMax = Math.max(iMax, i7);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f5 * iMax;
    }

    @Override // J0.p
    public final List H(J0.q qVar, C4655q c4655q, boolean z3) {
        String str = c4655q.f39178l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f3537F0.g(c4655q) != 0) {
            List listD = J0.w.d(MimeTypes.AUDIO_RAW, false, false);
            J0.n nVar = listD.isEmpty() ? null : (J0.n) listD.get(0);
            if (nVar != null) {
                return Collections.singletonList(nVar);
            }
        }
        qVar.getClass();
        ArrayList arrayList = new ArrayList(J0.w.d(str, z3, false));
        Collections.sort(arrayList, new J0.r(new F0.r(c4655q, 3), 0));
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(J0.w.d(MimeTypes.AUDIO_E_AC3, z3, false));
            arrayList = arrayList2;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    @Override // J0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final A5.e J(J0.n r13, y0.C4655q r14, android.media.MediaCrypto r15, float r16) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C.J(J0.n, y0.q, android.media.MediaCrypto, float):A5.e");
    }

    @Override // J0.p
    public final void O(Exception exc) {
        A0.b.j("MediaCodecAudioRenderer", "Audio codec error", exc);
        l lVar = this.f3536E0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new RunnableC0486g(lVar, exc, 0));
        }
    }

    @Override // J0.p
    public final void P(String str, long j, long j9) {
        l lVar = this.f3536E0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new RunnableC0487h(lVar, str, j, j9, 0));
        }
    }

    @Override // J0.p
    public final void Q(String str) {
        l lVar = this.f3536E0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new A0.p(6, lVar, str));
        }
    }

    @Override // J0.p
    public final C0460g R(qc.c cVar) throws C0464k {
        C0460g c0460gR = super.R(cVar);
        C4655q c4655q = (C4655q) cVar.f36530c;
        l lVar = this.f3536E0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new F0.F(1, lVar, c4655q, c0460gR));
        }
        return c0460gR;
    }

    @Override // J0.p
    public final void S(C4655q c4655q, MediaFormat mediaFormat) throws C0464k {
        int i7;
        C4655q c4655q2 = this.f3540I0;
        int[] iArr = null;
        if (c4655q2 != null) {
            c4655q = c4655q2;
        } else if (this.H != null) {
            boolean zEquals = MimeTypes.AUDIO_RAW.equals(c4655q.f39178l);
            int iO = c4655q.f39163A;
            if (!zEquals) {
                if (A0.A.f7a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                    iO = mediaFormat.getInteger("pcm-encoding");
                } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                    iO = A0.A.o(mediaFormat.getInteger("v-bits-per-sample"));
                } else if (!MimeTypes.AUDIO_RAW.equals(c4655q.f39178l)) {
                    iO = 2;
                }
            }
            C4654p c4654p = new C4654p();
            c4654p.k = MimeTypes.AUDIO_RAW;
            c4654p.f39161z = iO;
            c4654p.f39134A = c4655q.f39164B;
            c4654p.f39135B = c4655q.f39165C;
            c4654p.f39159x = mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT);
            c4654p.f39160y = mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE);
            C4655q c4655q3 = new C4655q(c4654p);
            if (this.f3539H0 && c4655q3.f39191y == 6 && (i7 = c4655q.f39191y) < 6) {
                iArr = new int[i7];
                for (int i9 = 0; i9 < i7; i9++) {
                    iArr[i9] = i9;
                }
            }
            c4655q = c4655q3;
        }
        try {
            this.f3537F0.b(c4655q, iArr);
        } catch (m e2) {
            throw b(e2, e2.f3629a, false, 5001);
        }
    }

    @Override // J0.p
    public final void U() {
        this.f3537F0.f3489E = true;
    }

    @Override // J0.p
    public final void V(E0.f fVar) {
        if (!this.f3542K0 || fVar.f(Integer.MIN_VALUE)) {
            return;
        }
        if (Math.abs(fVar.f2061f - this.f3541J0) > 500000) {
            this.f3541J0 = fVar.f2061f;
        }
        this.f3542K0 = false;
    }

    @Override // J0.p
    public final boolean X(long j, long j9, J0.l lVar, ByteBuffer byteBuffer, int i7, int i9, int i10, long j10, boolean z3, boolean z7, C4655q c4655q) throws C0464k {
        byteBuffer.getClass();
        if (this.f3540I0 != null && (i9 & 2) != 0) {
            lVar.getClass();
            lVar.n(i7, false);
            return true;
        }
        A a3 = this.f3537F0;
        if (z3) {
            if (lVar != null) {
                lVar.n(i7, false);
            }
            this.f4306y0.getClass();
            a3.f3489E = true;
            return true;
        }
        try {
            if (!a3.k(byteBuffer, j10, i10)) {
                return false;
            }
            if (lVar != null) {
                lVar.n(i7, false);
            }
            this.f4306y0.getClass();
            return true;
        } catch (n e2) {
            throw b(e2, e2.f3631b, e2.f3630a, 5001);
        } catch (p e10) {
            throw b(e10, c4655q, e10.f3632a, 5002);
        }
    }

    @Override // F0.C
    public final void a(K k) {
        A a3 = this.f3537F0;
        a3.getClass();
        K k9 = new K(A0.A.i(k.f38982a, 0.1f, 8.0f), A0.A.i(k.f38983b, 0.1f, 8.0f));
        if (!a3.k || A0.A.f7a < 23) {
            a3.s(k9, a3.h().f3693b);
        } else {
            a3.t(k9);
        }
    }

    @Override // J0.p
    public final void a0() throws C0464k {
        try {
            A a3 = this.f3537F0;
            if (!a3.f3500Q && a3.n() && a3.c()) {
                a3.p();
                a3.f3500Q = true;
            }
        } catch (p e2) {
            throw b(e2, e2.f3633b, e2.f3632a, 5002);
        }
    }

    @Override // F0.AbstractC0458e
    public final F0.C c() {
        return this;
    }

    @Override // F0.AbstractC0458e
    public final String d() {
        return "MediaCodecAudioRenderer";
    }

    @Override // J0.p, F0.AbstractC0458e
    public final boolean f() {
        if (this.f4298u0) {
            A a3 = this.f3537F0;
            if (!a3.n() || (a3.f3500Q && !a3.l())) {
                return true;
            }
        }
        return false;
    }

    @Override // J0.p
    public final boolean f0(C4655q c4655q) {
        return this.f3537F0.g(c4655q) != 0;
    }

    @Override // J0.p, F0.AbstractC0458e
    public final boolean g() {
        return this.f3537F0.l() || super.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if ((r4.isEmpty() ? null : (J0.n) r4.get(0)) != null) goto L29;
     */
    @Override // J0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g0(J0.q r10, y0.C4655q r11) {
        /*
            r9 = this;
            java.lang.String r0 = r11.f39178l
            java.lang.String r1 = "audio"
            java.lang.String r0 = y0.G.d(r0)
            boolean r0 = r1.equals(r0)
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            int r0 = A0.A.f7a
            r2 = 21
            if (r0 < r2) goto L19
            r0 = 32
            goto L1a
        L19:
            r0 = r1
        L1a:
            r2 = 1
            int r3 = r11.f39167E
            if (r3 == 0) goto L21
            r4 = r2
            goto L22
        L21:
            r4 = r1
        L22:
            r5 = 2
            if (r3 == 0) goto L2a
            if (r3 != r5) goto L28
            goto L2a
        L28:
            r3 = r1
            goto L2b
        L2a:
            r3 = r2
        L2b:
            java.lang.String r6 = "audio/raw"
            H0.A r7 = r9.f3537F0
            if (r3 == 0) goto L51
            int r8 = r7.g(r11)
            if (r8 == 0) goto L51
            if (r4 == 0) goto L4d
            java.util.List r4 = J0.w.d(r6, r1, r1)
            boolean r8 = r4.isEmpty()
            if (r8 == 0) goto L45
            r4 = 0
            goto L4b
        L45:
            java.lang.Object r4 = r4.get(r1)
            J0.n r4 = (J0.n) r4
        L4b:
            if (r4 == 0) goto L51
        L4d:
            r10 = 12
            r10 = r10 | r0
            return r10
        L51:
            java.lang.String r4 = r11.f39178l
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L61
            int r4 = r7.g(r11)
            if (r4 == 0) goto L60
            goto L61
        L60:
            return r2
        L61:
            y0.p r4 = new y0.p
            r4.<init>()
            r4.k = r6
            int r6 = r11.f39191y
            r4.f39159x = r6
            int r6 = r11.f39192z
            r4.f39160y = r6
            r4.f39161z = r5
            y0.q r6 = new y0.q
            r6.<init>(r4)
            int r4 = r7.g(r6)
            if (r4 == 0) goto Laa
            java.util.List r10 = r9.H(r10, r11, r1)
            boolean r4 = r10.isEmpty()
            if (r4 == 0) goto L88
            return r2
        L88:
            if (r3 != 0) goto L8b
            return r5
        L8b:
            java.lang.Object r10 = r10.get(r1)
            J0.n r10 = (J0.n) r10
            boolean r1 = r10.c(r11)
            if (r1 == 0) goto La0
            boolean r10 = r10.d(r11)
            if (r10 == 0) goto La0
            r10 = 16
            goto La2
        La0:
            r10 = 8
        La2:
            if (r1 == 0) goto La6
            r11 = 4
            goto La7
        La6:
            r11 = 3
        La7:
            r10 = r10 | r11
            r10 = r10 | r0
            return r10
        Laa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C.g0(J0.q, y0.q):int");
    }

    @Override // F0.C
    public final K getPlaybackParameters() {
        A a3 = this.f3537F0;
        return a3.k ? a3.f3530w : a3.h().f3692a;
    }

    @Override // F0.C
    public final long getPositionUs() {
        if (this.f2764e == 2) {
            l0();
        }
        return this.f3541J0;
    }

    @Override // F0.AbstractC0458e
    public final void h() {
        l lVar = this.f3536E0;
        this.f3544M0 = true;
        try {
            this.f3537F0.d();
            try {
                this.f4305y = null;
                this.f4308z0 = -9223372036854775807L;
                this.f4243A0 = -9223372036854775807L;
                this.f4245B0 = 0;
                D();
            } finally {
            }
        } catch (Throwable th) {
            try {
                this.f4305y = null;
                this.f4308z0 = -9223372036854775807L;
                this.f4243A0 = -9223372036854775807L;
                this.f4245B0 = 0;
                D();
                throw th;
            } finally {
            }
        }
    }

    @Override // F0.AbstractC0458e, F0.N
    public final void handleMessage(int i7, Object obj) {
        A a3 = this.f3537F0;
        if (i7 == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            if (a3.H != fFloatValue) {
                a3.H = fFloatValue;
                if (a3.n()) {
                    if (A0.A.f7a >= 21) {
                        a3.f3526s.setVolume(a3.H);
                        return;
                    }
                    AudioTrack audioTrack = a3.f3526s;
                    float f5 = a3.H;
                    audioTrack.setStereoVolume(f5, f5);
                }
                return;
            }
            return;
        }
        if (i7 == 3) {
            C4641c c4641c = (C4641c) obj;
            if (a3.f3527t.equals(c4641c)) {
                return;
            }
            a3.f3527t = c4641c;
            if (a3.f3506W) {
                return;
            }
            a3.d();
            return;
        }
        if (i7 == 6) {
            C4642d c4642d = (C4642d) obj;
            if (a3.f3505V.equals(c4642d)) {
                return;
            }
            c4642d.getClass();
            if (a3.f3526s != null) {
                a3.f3505V.getClass();
            }
            a3.f3505V = c4642d;
            return;
        }
        switch (i7) {
            case 9:
                a3.s(a3.h().f3692a, ((Boolean) obj).booleanValue());
                break;
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                if (a3.f3504U != iIntValue) {
                    a3.f3504U = iIntValue;
                    a3.f3503T = iIntValue != 0;
                    a3.d();
                }
                break;
            case 11:
                this.f3545N0 = (C0475w) obj;
                break;
        }
    }

    @Override // F0.AbstractC0458e
    public final void i(boolean z3, boolean z7) {
        C0459f c0459f = new C0459f();
        this.f4306y0 = c0459f;
        l lVar = this.f3536E0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new RunnableC0485f(lVar, c0459f, 0));
        }
        Q q10 = this.f2762c;
        q10.getClass();
        boolean z10 = q10.f2702a;
        A a3 = this.f3537F0;
        if (!z10) {
            if (a3.f3506W) {
                a3.f3506W = false;
                a3.d();
                return;
            }
            return;
        }
        a3.getClass();
        A0.b.g(A0.A.f7a >= 21);
        A0.b.g(a3.f3503T);
        if (a3.f3506W) {
            return;
        }
        a3.f3506W = true;
        a3.d();
    }

    @Override // J0.p, F0.AbstractC0458e
    public final void j(long j, boolean z3) throws C0464k {
        super.j(j, z3);
        this.f3537F0.d();
        this.f3541J0 = j;
        this.f3542K0 = true;
        this.f3543L0 = true;
    }

    @Override // F0.AbstractC0458e
    public final void k() {
        A a3 = this.f3537F0;
        try {
            try {
                y();
                Z();
                V6.c cVar = this.f4244B;
                if (cVar != null) {
                    cVar.D(null);
                }
                this.f4244B = null;
            } catch (Throwable th) {
                V6.c cVar2 = this.f4244B;
                if (cVar2 != null) {
                    cVar2.D(null);
                }
                this.f4244B = null;
                throw th;
            }
        } finally {
            if (this.f3544M0) {
                this.f3544M0 = false;
                a3.r();
            }
        }
    }

    public final int k0(J0.n nVar, C4655q c4655q) {
        int i7;
        if (!"OMX.google.raw.decoder".equals(nVar.f4230a) || (i7 = A0.A.f7a) >= 24 || (i7 == 23 && A0.A.u(this.f3535D0))) {
            return c4655q.f39179m;
        }
        return -1;
    }

    @Override // F0.AbstractC0458e
    public final void l() {
        A a3 = this.f3537F0;
        a3.f3502S = true;
        if (a3.n()) {
            r rVar = a3.f3518i.f3656f;
            rVar.getClass();
            rVar.a();
            a3.f3526s.play();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0235 A[Catch: Exception -> 0x0250, TRY_LEAVE, TryCatch #0 {Exception -> 0x0250, blocks: (B:91:0x020c, B:93:0x0235), top: B:168:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l0() {
        /*
            Method dump skipped, instruction units count: 1032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C.l0():void");
    }

    @Override // F0.AbstractC0458e
    public final void m() {
        l0();
        A a3 = this.f3537F0;
        a3.f3502S = false;
        if (a3.n()) {
            s sVar = a3.f3518i;
            sVar.f3660l = 0L;
            sVar.f3671w = 0;
            sVar.f3670v = 0;
            sVar.f3661m = 0L;
            sVar.f3647C = 0L;
            sVar.f3650F = 0L;
            sVar.k = false;
            if (sVar.f3672x == -9223372036854775807L) {
                r rVar = sVar.f3656f;
                rVar.getClass();
                rVar.a();
                a3.f3526s.pause();
            }
        }
    }

    @Override // J0.p
    public final C0460g w(J0.n nVar, C4655q c4655q, C4655q c4655q2) {
        C0460g c0460gB = nVar.b(c4655q, c4655q2);
        int iK0 = k0(nVar, c4655q2);
        int i7 = this.f3538G0;
        int i9 = c0460gB.f2774e;
        if (iK0 > i7) {
            i9 |= 64;
        }
        int i10 = i9;
        return new C0460g(nVar.f4230a, c4655q, c4655q2, i10 != 0 ? 0 : c0460gB.f2773d, i10);
    }
}
