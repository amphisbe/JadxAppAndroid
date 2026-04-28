package H0;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import w1.AbstractC4549a;
import y0.C4641c;
import y0.C4642d;
import y0.C4655q;
import y0.K;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f3485A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f3486B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f3487C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f3488D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f3489E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f3490F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f3491G;
    public float H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public InterfaceC0484e[] f3492I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public ByteBuffer[] f3493J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ByteBuffer f3494K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f3495L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ByteBuffer f3496M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public byte[] f3497N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f3498O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f3499P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f3500Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f3501R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f3502S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f3503T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f3504U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C4642d f3505V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f3506W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f3507X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f3508Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f3509Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0481b f3510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.facebook.applinks.a f3511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f3513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f3514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0484e[] f3515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0484e[] f3516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConditionVariable f3517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f3518i;
    public final ArrayDeque j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.facebook.applinks.a f3520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final x f3521n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f3522o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public R1.q f3523p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v f3524q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public v f3525r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AudioTrack f3526s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C4641c f3527t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public w f3528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public w f3529v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public K f3530w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ByteBuffer f3531x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3532y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3533z;

    public A(C0481b c0481b, com.facebook.applinks.a aVar) {
        this.f3510a = c0481b;
        this.f3511b = aVar;
        int i7 = A0.A.f7a;
        this.f3512c = false;
        this.k = false;
        this.f3519l = 0;
        this.f3517h = new ConditionVariable(true);
        this.f3518i = new s(new A4.i(this, 8));
        u uVar = new u();
        this.f3513d = uVar;
        H h9 = new H();
        h9.f3591m = A0.A.f12f;
        this.f3514e = h9;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new D(), uVar, h9);
        Collections.addAll(arrayList, (InterfaceC0484e[]) aVar.f19557b);
        this.f3515f = (InterfaceC0484e[]) arrayList.toArray(new InterfaceC0484e[0]);
        this.f3516g = new InterfaceC0484e[]{new B()};
        this.H = 1.0f;
        this.f3527t = C4641c.f39055f;
        this.f3504U = 0;
        this.f3505V = new C4642d();
        K k = K.f38981d;
        this.f3529v = new w(k, false, 0L, 0L);
        this.f3530w = k;
        this.f3499P = -1;
        this.f3492I = new InterfaceC0484e[0];
        this.f3493J = new ByteBuffer[0];
        this.j = new ArrayDeque();
        this.f3521n = new x();
        this.f3522o = new x();
    }

    public static AudioFormat e(int i7, int i9, int i10) {
        return new AudioFormat.Builder().setSampleRate(i7).setChannelMask(i9).setEncoding(i10).build();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair f(y0.C4655q r12, H0.C0481b r13) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.A.f(y0.q, H0.b):android.util.Pair");
    }

    public static boolean o(AudioTrack audioTrack) {
        return A0.A.f7a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final void a(long j) {
        K k;
        boolean z3;
        l lVar;
        Handler handler;
        boolean zU = u();
        com.facebook.applinks.a aVar = this.f3511b;
        if (zU) {
            k = h().f3692a;
            float f5 = k.f38982a;
            G g10 = (G) aVar.f19559d;
            if (g10.f3577c != f5) {
                g10.f3577c = f5;
                g10.f3583i = true;
            }
            float f10 = g10.f3578d;
            float f11 = k.f38983b;
            if (f10 != f11) {
                g10.f3578d = f11;
                g10.f3583i = true;
            }
        } else {
            k = K.f38981d;
        }
        K k9 = k;
        int i7 = 0;
        if (u()) {
            z3 = h().f3693b;
            ((E) aVar.f19558c).f3548m = z3;
        } else {
            z3 = false;
        }
        this.j.add(new w(k9, z3, Math.max(0L, j), (j() * 1000000) / ((long) this.f3525r.f3686d)));
        InterfaceC0484e[] interfaceC0484eArr = (InterfaceC0484e[]) this.f3525r.f3691i;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0484e interfaceC0484e : interfaceC0484eArr) {
            if (interfaceC0484e.isActive()) {
                arrayList.add(interfaceC0484e);
            } else {
                interfaceC0484e.flush();
            }
        }
        int size = arrayList.size();
        this.f3492I = (InterfaceC0484e[]) arrayList.toArray(new InterfaceC0484e[size]);
        this.f3493J = new ByteBuffer[size];
        while (true) {
            InterfaceC0484e[] interfaceC0484eArr2 = this.f3492I;
            if (i7 >= interfaceC0484eArr2.length) {
                break;
            }
            InterfaceC0484e interfaceC0484e2 = interfaceC0484eArr2[i7];
            interfaceC0484e2.flush();
            this.f3493J[i7] = interfaceC0484e2.getOutput();
            i7++;
        }
        R1.q qVar = this.f3523p;
        if (qVar == null || (handler = (lVar = ((C) qVar.f6940b).f3536E0).f3627a) == null) {
            return;
        }
        handler.post(new k(0, lVar, z3));
    }

    public final void b(C4655q c4655q, int[] iArr) throws m {
        int iIntValue;
        int iIntValue2;
        int i7;
        InterfaceC0484e[] interfaceC0484eArr;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr2;
        boolean zEquals = MimeTypes.AUDIO_RAW.equals(c4655q.f39178l);
        int i15 = c4655q.f39192z;
        int i16 = c4655q.f39191y;
        if (zEquals) {
            int i17 = c4655q.f39163A;
            A0.b.e(A0.A.t(i17));
            int iP = A0.A.p(i17, i16);
            InterfaceC0484e[] interfaceC0484eArr2 = (this.f3512c && (i17 == 536870912 || i17 == 805306368 || i17 == 4)) ? this.f3516g : this.f3515f;
            int i18 = c4655q.f39164B;
            H h9 = this.f3514e;
            h9.f3589i = i18;
            h9.j = c4655q.f39165C;
            if (A0.A.f7a < 21 && i16 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i19 = 0; i19 < 6; i19++) {
                    iArr2[i19] = i19;
                }
            } else {
                iArr2 = iArr;
            }
            this.f3513d.f3682i = iArr2;
            C0482c c0482c = new C0482c(i15, i16, i17);
            for (InterfaceC0484e interfaceC0484e : interfaceC0484eArr2) {
                try {
                    C0482c c0482cA = interfaceC0484e.a(c0482c);
                    if (interfaceC0484e.isActive()) {
                        c0482c = c0482cA;
                    }
                } catch (C0483d e2) {
                    throw new m(e2, c4655q);
                }
            }
            int i20 = c0482c.f3602c;
            int i21 = c0482c.f3601b;
            int iM = A0.A.m(i21);
            int iP2 = A0.A.p(i20, i21);
            i9 = i20;
            interfaceC0484eArr = interfaceC0484eArr2;
            i11 = c0482c.f3600a;
            i13 = iM;
            i14 = 0;
            i10 = iP2;
            i12 = iP;
        } else {
            InterfaceC0484e[] interfaceC0484eArr3 = new InterfaceC0484e[0];
            if (v(c4655q, this.f3527t)) {
                String str = c4655q.f39178l;
                str.getClass();
                iIntValue = y0.G.a(str, c4655q.f39177i);
                iIntValue2 = A0.A.m(i16);
                i7 = 1;
            } else {
                Pair pairF = f(c4655q, this.f3510a);
                if (pairF == null) {
                    String strValueOf = String.valueOf(c4655q);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                    sb2.append("Unable to configure passthrough for: ");
                    sb2.append(strValueOf);
                    throw new m(sb2.toString(), c4655q);
                }
                iIntValue = ((Integer) pairF.first).intValue();
                iIntValue2 = ((Integer) pairF.second).intValue();
                i7 = 2;
            }
            interfaceC0484eArr = interfaceC0484eArr3;
            i9 = iIntValue;
            i10 = -1;
            i11 = i15;
            i12 = -1;
            int i22 = i7;
            i13 = iIntValue2;
            i14 = i22;
        }
        if (i9 == 0) {
            String strValueOf2 = String.valueOf(c4655q);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 48);
            sb3.append("Invalid output encoding (mode=");
            sb3.append(i14);
            sb3.append(") for: ");
            sb3.append(strValueOf2);
            throw new m(sb3.toString(), c4655q);
        }
        if (i13 != 0) {
            this.f3508Y = false;
            v vVar = new v(c4655q, i12, i14, i10, i11, i13, i9, this.k, interfaceC0484eArr);
            if (n()) {
                this.f3524q = vVar;
                return;
            } else {
                this.f3525r = vVar;
                return;
            }
        }
        String strValueOf3 = String.valueOf(c4655q);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 54);
        sb4.append("Invalid output channel config (mode=");
        sb4.append(i14);
        sb4.append(") for: ");
        sb4.append(strValueOf3);
        throw new m(sb4.toString(), c4655q);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() throws H0.p {
        /*
            r9 = this;
            int r0 = r9.f3499P
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f3499P = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.f3499P
            H0.e[] r5 = r9.f3492I
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.queueEndOfStream()
        L1f:
            r9.q(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.f3499P
            int r0 = r0 + r1
            r9.f3499P = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f3496M
            if (r0 == 0) goto L3b
            r9.w(r0, r7)
            java.nio.ByteBuffer r0 = r9.f3496M
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.f3499P = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.A.c():boolean");
    }

    public final void d() {
        if (n()) {
            this.f3533z = 0L;
            this.f3485A = 0L;
            this.f3486B = 0L;
            this.f3487C = 0L;
            this.f3509Z = false;
            this.f3488D = 0;
            this.f3529v = new w(h().f3692a, h().f3693b, 0L, 0L);
            this.f3491G = 0L;
            this.f3528u = null;
            this.j.clear();
            this.f3494K = null;
            this.f3495L = 0;
            this.f3496M = null;
            this.f3501R = false;
            this.f3500Q = false;
            this.f3499P = -1;
            this.f3531x = null;
            this.f3532y = 0;
            this.f3514e.f3593o = 0L;
            int i7 = 0;
            while (true) {
                InterfaceC0484e[] interfaceC0484eArr = this.f3492I;
                if (i7 >= interfaceC0484eArr.length) {
                    break;
                }
                InterfaceC0484e interfaceC0484e = interfaceC0484eArr[i7];
                interfaceC0484e.flush();
                this.f3493J[i7] = interfaceC0484e.getOutput();
                i7++;
            }
            s sVar = this.f3518i;
            AudioTrack audioTrack = sVar.f3653c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f3526s.pause();
            }
            if (o(this.f3526s)) {
                com.facebook.applinks.a aVar = this.f3520m;
                aVar.getClass();
                this.f3526s.unregisterStreamEventCallback((z) aVar.f19558c);
                ((Handler) aVar.f19557b).removeCallbacksAndMessages(null);
            }
            AudioTrack audioTrack2 = this.f3526s;
            this.f3526s = null;
            if (A0.A.f7a < 21 && !this.f3503T) {
                this.f3504U = 0;
            }
            v vVar = this.f3524q;
            if (vVar != null) {
                this.f3525r = vVar;
                this.f3524q = null;
            }
            sVar.f3660l = 0L;
            sVar.f3671w = 0;
            sVar.f3670v = 0;
            sVar.f3661m = 0L;
            sVar.f3647C = 0L;
            sVar.f3650F = 0L;
            sVar.k = false;
            sVar.f3653c = null;
            sVar.f3656f = null;
            this.f3517h.close();
            new D0.t(this, audioTrack2).start();
        }
        this.f3522o.f3697b = null;
        this.f3521n.f3697b = null;
    }

    public final int g(C4655q c4655q) {
        if (!MimeTypes.AUDIO_RAW.equals(c4655q.f39178l)) {
            return ((this.f3508Y || !v(c4655q, this.f3527t)) && f(c4655q, this.f3510a) == null) ? 0 : 2;
        }
        int i7 = c4655q.f39163A;
        if (A0.A.t(i7)) {
            return (i7 == 2 || (this.f3512c && i7 == 4)) ? 2 : 1;
        }
        AbstractC4549a.m(33, i7, "Invalid PCM encoding: ", "DefaultAudioSink");
        return 0;
    }

    public final w h() {
        w wVar = this.f3528u;
        if (wVar != null) {
            return wVar;
        }
        ArrayDeque arrayDeque = this.j;
        return !arrayDeque.isEmpty() ? (w) arrayDeque.getLast() : this.f3529v;
    }

    public final long i() {
        v vVar = this.f3525r;
        return vVar.f3684b == 0 ? this.f3533z / ((long) vVar.f3683a) : this.f3485A;
    }

    public final long j() {
        v vVar = this.f3525r;
        return vVar.f3684b == 0 ? this.f3486B / ((long) vVar.f3685c) : this.f3487C;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f7, code lost:
    
        if (r10.a() == 0) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(java.nio.ByteBuffer r25, long r26, int r28) throws H0.n, H0.p {
        /*
            Method dump skipped, instruction units count: 974
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.A.k(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean l() {
        return n() && this.f3518i.b(j());
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [H0.y] */
    public final void m() throws n {
        this.f3517h.block();
        try {
            v vVar = this.f3525r;
            vVar.getClass();
            AudioTrack audioTrackA = vVar.a(this.f3506W, this.f3527t, this.f3504U);
            this.f3526s = audioTrackA;
            if (o(audioTrackA)) {
                AudioTrack audioTrack = this.f3526s;
                if (this.f3520m == null) {
                    this.f3520m = new com.facebook.applinks.a(this);
                }
                com.facebook.applinks.a aVar = this.f3520m;
                final Handler handler = (Handler) aVar.f19557b;
                Objects.requireNonNull(handler);
                audioTrack.registerStreamEventCallback(new Executor() { // from class: H0.y
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handler.post(runnable);
                    }
                }, (z) aVar.f19558c);
                if (this.f3519l != 3) {
                    AudioTrack audioTrack2 = this.f3526s;
                    C4655q c4655q = (C4655q) this.f3525r.f3690h;
                    audioTrack2.setOffloadDelayPadding(c4655q.f39164B, c4655q.f39165C);
                }
            }
            this.f3504U = this.f3526s.getAudioSessionId();
            AudioTrack audioTrack3 = this.f3526s;
            v vVar2 = this.f3525r;
            boolean z3 = vVar2.f3684b == 2;
            s sVar = this.f3518i;
            sVar.f3653c = audioTrack3;
            int i7 = vVar2.f3685c;
            sVar.f3654d = i7;
            int i9 = vVar2.f3689g;
            sVar.f3655e = i9;
            sVar.f3656f = new r(audioTrack3);
            sVar.f3657g = audioTrack3.getSampleRate();
            int i10 = vVar2.f3688f;
            sVar.f3658h = z3 && A0.A.f7a < 23 && (i10 == 5 || i10 == 6);
            boolean zT = A0.A.t(i10);
            sVar.f3665q = zT;
            sVar.f3659i = zT ? (((long) (i9 / i7)) * 1000000) / ((long) sVar.f3657g) : -9223372036854775807L;
            sVar.f3667s = 0L;
            sVar.f3668t = 0L;
            sVar.f3669u = 0L;
            sVar.f3664p = false;
            sVar.f3672x = -9223372036854775807L;
            sVar.f3673y = -9223372036854775807L;
            sVar.f3666r = 0L;
            sVar.f3663o = 0L;
            sVar.j = 1.0f;
            if (n()) {
                if (A0.A.f7a >= 21) {
                    this.f3526s.setVolume(this.H);
                } else {
                    AudioTrack audioTrack4 = this.f3526s;
                    float f5 = this.H;
                    audioTrack4.setStereoVolume(f5, f5);
                }
            }
            this.f3505V.getClass();
            this.f3490F = true;
        } catch (n e2) {
            if (this.f3525r.f3684b == 1) {
                this.f3508Y = true;
            }
            R1.q qVar = this.f3523p;
            if (qVar != null) {
                qVar.E(e2);
            }
            throw e2;
        }
    }

    public final boolean n() {
        return this.f3526s != null;
    }

    public final void p() {
        if (this.f3501R) {
            return;
        }
        this.f3501R = true;
        long j = j();
        s sVar = this.f3518i;
        sVar.f3674z = sVar.a();
        sVar.f3672x = SystemClock.elapsedRealtime() * 1000;
        sVar.f3645A = j;
        this.f3526s.stop();
        this.f3532y = 0;
    }

    public final void q(long j) throws p {
        ByteBuffer byteBuffer;
        int length = this.f3492I.length;
        int i7 = length;
        while (i7 >= 0) {
            if (i7 > 0) {
                byteBuffer = this.f3493J[i7 - 1];
            } else {
                byteBuffer = this.f3494K;
                if (byteBuffer == null) {
                    byteBuffer = InterfaceC0484e.f3604a;
                }
            }
            if (i7 == length) {
                w(byteBuffer, j);
            } else {
                InterfaceC0484e interfaceC0484e = this.f3492I[i7];
                if (i7 > this.f3499P) {
                    interfaceC0484e.queueInput(byteBuffer);
                }
                ByteBuffer output = interfaceC0484e.getOutput();
                this.f3493J[i7] = output;
                if (output.hasRemaining()) {
                    i7++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i7--;
            }
        }
    }

    public final void r() {
        d();
        for (InterfaceC0484e interfaceC0484e : this.f3515f) {
            interfaceC0484e.reset();
        }
        for (InterfaceC0484e interfaceC0484e2 : this.f3516g) {
            interfaceC0484e2.reset();
        }
        this.f3502S = false;
        this.f3508Y = false;
    }

    public final void s(K k, boolean z3) {
        w wVarH = h();
        if (k.equals(wVarH.f3692a) && z3 == wVarH.f3693b) {
            return;
        }
        w wVar = new w(k, z3, -9223372036854775807L, -9223372036854775807L);
        if (n()) {
            this.f3528u = wVar;
        } else {
            this.f3529v = wVar;
        }
    }

    public final void t(K k) {
        if (n()) {
            try {
                this.f3526s.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(k.f38982a).setPitch(k.f38983b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e2) {
                A0.b.s("DefaultAudioSink", "Failed to set playback params", e2);
            }
            k = new K(this.f3526s.getPlaybackParams().getSpeed(), this.f3526s.getPlaybackParams().getPitch());
            float f5 = k.f38982a;
            s sVar = this.f3518i;
            sVar.j = f5;
            r rVar = sVar.f3656f;
            if (rVar != null) {
                rVar.a();
            }
        }
        this.f3530w = k;
    }

    public final boolean u() {
        if (!this.f3506W && MimeTypes.AUDIO_RAW.equals(((C4655q) this.f3525r.f3690h).f39178l)) {
            int i7 = ((C4655q) this.f3525r.f3690h).f39163A;
            if (this.f3512c) {
                int i9 = A0.A.f7a;
                if (i7 == 536870912 || i7 == 805306368 || i7 == 4) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean v(C4655q c4655q, C4641c c4641c) {
        int i7;
        int iM;
        int i9 = A0.A.f7a;
        if (i9 < 29 || (i7 = this.f3519l) == 0) {
            return false;
        }
        String str = c4655q.f39178l;
        str.getClass();
        int iA = y0.G.a(str, c4655q.f39177i);
        if (iA == 0 || (iM = A0.A.m(c4655q.f39191y)) == 0) {
            return false;
        }
        AudioFormat audioFormatE = e(c4655q.f39192z, iM, iA);
        AudioAttributes audioAttributesA = c4641c.a();
        int playbackOffloadSupport = i9 >= 31 ? AudioManager.getPlaybackOffloadSupport(audioFormatE, audioAttributesA) : !AudioManager.isOffloadedPlaybackSupported(audioFormatE, audioAttributesA) ? 0 : (i9 == 30 && A0.A.f10d.startsWith("Pixel")) ? 2 : 1;
        if (playbackOffloadSupport == 0) {
            return false;
        }
        if (playbackOffloadSupport == 1) {
            return ((c4655q.f39164B != 0 || c4655q.f39165C != 0) && (i7 == 1)) ? false : true;
        }
        if (playbackOffloadSupport == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(java.nio.ByteBuffer r13, long r14) throws H0.p {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.A.w(java.nio.ByteBuffer, long):void");
    }
}
