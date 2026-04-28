package f8;

import A0.A;
import A0.m;
import A0.n;
import A0.s;
import C0.p;
import C0.t;
import D0.u;
import F0.B;
import F0.C0457d;
import F0.C0465l;
import F0.C0473u;
import F0.C0474v;
import F0.M;
import F0.V;
import F0.r;
import F0.y;
import G0.w;
import L0.C0549v;
import L0.N;
import R0.l;
import R1.q;
import Z5.e;
import android.content.Context;
import android.media.AudioTrack;
import android.net.Uri;
import android.util.Log;
import android.view.Surface;
import androidx.media3.common.Player$Listener;
import com.facebook.internal.C2997d;
import com.kwai.network.a.gc;
import com.kwai.network.a.ip;
import com.kwai.network.a.w7;
import com.kwai.network.library.video.ExoMediaPlayer$ExoPlayerListener;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import ka.C3829x;
import m.AbstractC3879d;
import y0.AbstractC4638A;
import y0.AbstractC4645g;
import y0.AbstractC4653o;
import y0.C4663z;
import y0.W;
import y0.X;

/* JADX INFO: renamed from: f8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3473b extends ip {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f31916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final V f31917q;

    public C3473b(Context context) {
        V v10;
        super(context);
        Object obj = new Object();
        this.f31916p = obj;
        synchronized (obj) {
            C0465l c0465l = new C0465l(context);
            A0.b.g(!c0465l.f2824q);
            c0465l.f2824q = true;
            v10 = new V(c0465l);
            this.f31917q = v10;
        }
        ExoMediaPlayer$ExoPlayerListener exoMediaPlayer$ExoPlayerListener = new ExoMediaPlayer$ExoPlayerListener(this);
        v10.f2713f.add(exoMediaPlayer$ExoPlayerListener);
        n nVar = v10.f2712e.f2853h;
        if (nVar.f50g) {
            return;
        }
        nVar.f47d.add(new m(exoMediaPlayer$ExoPlayerListener));
    }

    @Override // com.kwai.network.a.b0.a
    public final boolean a() {
        if (!this.f22375d) {
            return false;
        }
        V v10 = this.f31917q;
        v10.getClass();
        if (v10.G0() != 3 || !v10.F0()) {
            return false;
        }
        v10.L0();
        return v10.f2712e.f2869z.f2677m == 0;
    }

    public final N b(String str) {
        try {
            gc.a("ExoMediaPlayerCache", "buildMediaSource " + str);
            C4663z c4663zA = C4663z.a(Uri.parse(str));
            p pVar = new p();
            pVar.f710d = true;
            C0.n nVar = new C0.n(this.f22372a, pVar);
            s sVar = new s();
            sVar.f61c = new t();
            u uVarA = w7.a(this.f22372a);
            Objects.requireNonNull(uVarA);
            sVar.f60b = uVarA;
            sVar.f62d = nVar;
            sVar.f59a = 2;
            r rVar = new r(new l(), 4);
            q qVar = new q(17);
            e eVar = new e(10);
            c4663zA.f39223b.getClass();
            return new N(c4663zA, sVar, rVar, qVar.D(c4663zA), eVar, 1048576);
        } catch (Exception e2) {
            gc.d("ExoMediaPlayer", e2.getMessage());
            return null;
        }
    }

    @Override // com.kwai.network.a.b0.a
    public final int c() {
        if (this.f22375d) {
            return this.f31917q.f2731z.f39118b;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    @Override // com.kwai.network.a.ip, com.kwai.network.a.b0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r7 = this;
            java.lang.String r0 = "mediaSource == null url "
            java.lang.String r1 = "play video url "
            super.d()
            java.lang.String r2 = "ks_ad_video_log"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52
            r3.<init>(r1)     // Catch: java.lang.Exception -> L52
            java.lang.String r1 = r7.f22374c     // Catch: java.lang.Exception -> L52
            r3.append(r1)     // Catch: java.lang.Exception -> L52
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L52
            com.kwai.network.a.gc.d(r2, r1)     // Catch: java.lang.Exception -> L52
            boolean r1 = com.kwai.network.a.kp.a()     // Catch: java.lang.Exception -> L52
            F0.V r3 = r7.f31917q
            if (r1 == 0) goto L54
            java.lang.String r1 = r7.f22374c     // Catch: java.lang.Exception -> L52
            L0.N r1 = r7.b(r1)     // Catch: java.lang.Exception -> L52
            if (r1 == 0) goto L3a
            r3.L0()     // Catch: java.lang.Exception -> L52
            F0.u r0 = r3.f2712e     // Catch: java.lang.Exception -> L52
            r0.getClass()     // Catch: java.lang.Exception -> L52
            java.util.List r1 = java.util.Collections.singletonList(r1)     // Catch: java.lang.Exception -> L52
            r0.K0(r1)     // Catch: java.lang.Exception -> L52
            goto L87
        L3a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52
            r1.<init>(r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = r7.f22374c     // Catch: java.lang.Exception -> L52
            r1.append(r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L52
            com.kwai.network.a.gc.d(r2, r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = r7.f22374c     // Catch: java.lang.Exception -> L52
        L4d:
            y0.z r0 = y0.C4663z.b(r0)     // Catch: java.lang.Exception -> L52
            goto L57
        L52:
            r0 = move-exception
            goto La5
        L54:
            java.lang.String r0 = r7.f22374c     // Catch: java.lang.Exception -> L52
            goto L4d
        L57:
            r3.getClass()     // Catch: java.lang.Exception -> L52
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch: java.lang.Exception -> L52
            r3.L0()     // Catch: java.lang.Exception -> L52
            F0.u r1 = r3.f2712e     // Catch: java.lang.Exception -> L52
            r1.getClass()     // Catch: java.lang.Exception -> L52
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L52
            r2.<init>()     // Catch: java.lang.Exception -> L52
            r4 = 0
        L6c:
            int r5 = r0.size()     // Catch: java.lang.Exception -> L52
            if (r4 >= r5) goto L84
            java.lang.Object r5 = r0.get(r4)     // Catch: java.lang.Exception -> L52
            y0.z r5 = (y0.C4663z) r5     // Catch: java.lang.Exception -> L52
            L0.k r6 = r1.f2856m     // Catch: java.lang.Exception -> L52
            L0.a r5 = r6.a(r5)     // Catch: java.lang.Exception -> L52
            r2.add(r5)     // Catch: java.lang.Exception -> L52
            int r4 = r4 + 1
            goto L6c
        L84:
            r1.K0(r2)     // Catch: java.lang.Exception -> L52
        L87:
            r3.L0()     // Catch: java.lang.Exception -> L52
            boolean r0 = r3.F0()     // Catch: java.lang.Exception -> L52
            F0.d r1 = r3.f2716i     // Catch: java.lang.Exception -> L52
            r2 = 2
            int r1 = r1.c(r2, r0)     // Catch: java.lang.Exception -> L52
            r4 = 1
            if (r0 == 0) goto L9b
            if (r1 == r4) goto L9b
            goto L9c
        L9b:
            r2 = r4
        L9c:
            r3.K0(r1, r2, r0)     // Catch: java.lang.Exception -> L52
            F0.u r0 = r3.f2712e     // Catch: java.lang.Exception -> L52
            r0.J0()     // Catch: java.lang.Exception -> L52
            goto Lba
        La5:
            r0.printStackTrace()
            com.kwai.network.a.jp r1 = com.kwai.network.a.jp.f22460b
            int r1 = r1.f22463a
            java.lang.String r0 = r0.getMessage()
            com.kwai.network.a.kp.a(r1, r0)
            com.kwai.network.a.jp r0 = com.kwai.network.a.jp.f22460b
            int r0 = r0.f22463a
            r7.a(r0, r0)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.C3473b.d():void");
    }

    @Override // com.kwai.network.a.b0.a
    public final long e() {
        if (!this.f22375d) {
            return 0L;
        }
        V v10 = this.f31917q;
        v10.L0();
        C0473u c0473u = v10.f2712e;
        if (!c0473u.isPlayingAd()) {
            X x3 = c0473u.f2869z.f2667a;
            if (x3.o()) {
                return -9223372036854775807L;
            }
            return AbstractC4645g.c(x3.m(c0473u.h0(), (W) c0473u.f369a, 0L).f39021m);
        }
        M m3 = c0473u.f2869z;
        C0549v c0549v = m3.f2668b;
        Object obj = c0549v.f38968a;
        X x7 = m3.f2667a;
        y0.V v11 = c0473u.j;
        x7.g(obj, v11);
        return AbstractC4645g.c(v11.a(c0549v.f38969b, c0549v.f38970c));
    }

    @Override // com.kwai.network.a.b0.a
    public final int f() {
        if (this.f22375d) {
            return this.f31917q.f2731z.f39117a;
        }
        return 0;
    }

    @Override // com.kwai.network.a.b0.a
    public final long g() {
        if (this.f22375d) {
            return this.f31917q.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.kwai.network.a.b0.a
    public final void release() {
        String str;
        boolean z3;
        AudioTrack audioTrack;
        V v10 = this.f31917q;
        v10.L0();
        if (A.f7a < 21 && (audioTrack = v10.f2719n) != null) {
            audioTrack.release();
            v10.f2719n = null;
        }
        v10.f2715h.g();
        F0.X x3 = v10.j;
        C2997d c2997d = x3.f2741e;
        if (c2997d != null) {
            try {
                x3.f2737a.unregisterReceiver(c2997d);
            } catch (RuntimeException e2) {
                A0.b.s("StreamVolumeManager", "Error unregistering stream volume receiver", e2);
            }
            x3.f2741e = null;
        }
        v10.k.getClass();
        v10.f2717l.getClass();
        C0457d c0457d = v10.f2716i;
        c0457d.f2756c = null;
        c0457d.a();
        C0473u c0473u = v10.f2712e;
        c0473u.getClass();
        String hexString = Integer.toHexString(System.identityHashCode(c0473u));
        String str2 = A.f11e;
        HashSet hashSet = AbstractC4638A.f38906a;
        synchronized (AbstractC4638A.class) {
            str = AbstractC4638A.f38907b;
        }
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(AbstractC3879d.g(42, hexString), str2), str), "Release ", hexString, " [AndroidXMedia/1.0.0-alpha] [", str2);
        sbB.append("] [");
        sbB.append(str);
        sbB.append("]");
        Log.i("ExoPlayerImpl", sbB.toString());
        B b8 = c0473u.f2852g;
        synchronized (b8) {
            if (b8.f2609y || !b8.f2595i.isAlive()) {
                z3 = true;
            } else {
                b8.f2594h.c(7);
                b8.g0(new C0474v(b8, 0), b8.f2605u);
                z3 = b8.f2609y;
            }
        }
        if (!z3) {
            n nVar = c0473u.f2853h;
            nVar.b(10, new B4.b(5));
            nVar.a();
        }
        n nVar2 = c0473u.f2853h;
        CopyOnWriteArraySet<m> copyOnWriteArraySet = nVar2.f47d;
        for (m mVar : copyOnWriteArraySet) {
            mVar.f43d = true;
            if (mVar.f42c) {
                nVar2.f46c.c(mVar.f40a, mVar.f41b.d());
            }
        }
        copyOnWriteArraySet.clear();
        nVar2.f50g = true;
        c0473u.f2850e.f73a.removeCallbacksAndMessages(null);
        w wVar = c0473u.f2857n;
        if (wVar != null) {
            CopyOnWriteArrayList<O0.b> copyOnWriteArrayList = (CopyOnWriteArrayList) c0473u.f2859p.f6018b.f7952b;
            for (O0.b bVar : copyOnWriteArrayList) {
                if (bVar.f5999b == wVar) {
                    bVar.f6000c = true;
                    copyOnWriteArrayList.remove(bVar);
                }
            }
        }
        M mF = c0473u.f2869z.f(1);
        c0473u.f2869z = mF;
        M mA = mF.a(mF.f2668b);
        c0473u.f2869z = mA;
        mA.f2681q = mA.f2683s;
        c0473u.f2869z.f2682r = 0L;
        v10.f2714g.release();
        Surface surface = v10.f2721p;
        if (surface != null) {
            surface.release();
            v10.f2721p = null;
        }
        v10.f2727v = Collections.emptyList();
        j();
    }

    @Override // com.kwai.network.a.b0.a
    public final void start() {
        this.f22376e = true;
        if (this.f22375d) {
            V v10 = this.f31917q;
            v10.getClass();
            if (v10.G0() == 3 && v10.F0()) {
                v10.L0();
                if (v10.f2712e.f2869z.f2677m == 0) {
                    return;
                }
            }
            v10.L0();
            int iC = v10.f2716i.c(v10.G0(), true);
            v10.K0(iC, iC != 1 ? 2 : 1, true);
        }
    }

    @Override // com.kwai.network.a.b0.a
    public final void a(Surface surface) {
        synchronized (this.f31916p) {
            V v10 = this.f31917q;
            v10.L0();
            v10.J0(surface);
            int i7 = surface == null ? 0 : -1;
            v10.H0(i7, i7);
        }
    }

    @Override // com.kwai.network.a.b0.a
    public final void a(float f5, float f10) {
        if (this.f22375d) {
            V v10 = this.f31917q;
            v10.L0();
            float fI = A.i(f5, 0.0f, 1.0f);
            if (v10.f2725t == fI) {
                return;
            }
            v10.f2725t = fI;
            v10.I0(1, 2, Float.valueOf(v10.f2716i.f2759f * fI));
            v10.f2714g.onVolumeChanged(fI);
            Iterator it = v10.f2713f.iterator();
            while (it.hasNext()) {
                ((Player$Listener) it.next()).onVolumeChanged(fI);
            }
        }
    }

    @Override // com.kwai.network.a.b0.a
    public final void a(long j) {
        long jC;
        if (this.f22375d) {
            V v10 = this.f31917q;
            v10.L0();
            C0473u c0473u = v10.f2712e;
            if (c0473u.isPlayingAd()) {
                M m3 = c0473u.f2869z;
                C0549v c0549v = m3.f2668b;
                Object obj = c0549v.f38968a;
                X x3 = m3.f2667a;
                y0.V v11 = c0473u.j;
                x3.g(obj, v11);
                jC = AbstractC4645g.c(v11.a(c0549v.f38969b, c0549v.f38970c));
            } else {
                X x7 = c0473u.f2869z.f2667a;
                jC = x7.o() ? -9223372036854775807L : AbstractC4645g.c(x7.m(c0473u.h0(), (W) c0473u.f369a, 0L).f39021m);
            }
            long jMin = jC != 0 ? Math.min(Math.max(0L, j), e()) : 0L;
            int iH0 = v10.h0();
            v10.L0();
            v10.f2714g.notifySeekStarted();
            X x10 = c0473u.f2869z.f2667a;
            if (iH0 >= 0 && (x10.o() || iH0 < x10.n())) {
                c0473u.f2861r++;
                if (c0473u.isPlayingAd()) {
                    Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    y yVar = new y(c0473u.f2869z);
                    yVar.a(1);
                    C0473u c0473u2 = c0473u.f2851f.f2826b;
                    c0473u2.f2850e.f73a.post(new A0.p(4, c0473u2, yVar));
                    return;
                }
                int i7 = c0473u.f2869z.f2671e != 1 ? 2 : 1;
                int iH02 = c0473u.h0();
                M mI0 = c0473u.I0(c0473u.f2869z.f(i7), x10, c0473u.F0(x10, iH0, jMin));
                UUID uuid = AbstractC4645g.f39107a;
                c0473u.f2852g.f2594h.a(3, new F0.A(x10, iH0, A.v(jMin))).b();
                c0473u.L0(mI0, 0, 1, true, true, 1, c0473u.E0(mI0), iH02);
                return;
            }
            throw new C3829x();
        }
    }

    @Override // com.kwai.network.a.b0.a
    public final void b() {
        if (this.f22375d) {
            V v10 = this.f31917q;
            v10.L0();
            v10.K0(v10.f2716i.c(v10.G0(), false), 1, false);
        }
    }
}
