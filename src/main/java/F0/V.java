package F0;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.media3.common.Player$Listener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import w1.AbstractC4549a;
import y0.AbstractC4645g;
import y0.C4641c;
import y0.C4648j;
import y0.C4651m;
import y0.h0;

/* JADX INFO: loaded from: classes.dex */
public final class V extends B.L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0458e[] f2709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.e f2710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f2711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0473u f2712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f2713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G0.w f2714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0455b f2715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0457d f2716i;
    public final X j;
    public final B8.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final N6.e f2717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f2718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AudioTrack f2719n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Surface f2720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Surface f2721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2724s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f2725t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List f2727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f2728w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2729x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C4648j f2730y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h0 f2731z;

    public V(C0465l c0465l) throws Throwable {
        V v10;
        Context context;
        C4641c c4641c;
        int i7;
        T t10;
        U u10;
        Handler handler;
        C0473u c0473u;
        int i9;
        super(9);
        A0.e eVar = new A0.e();
        this.f2710c = eVar;
        try {
            context = c0465l.f2810a;
            Context applicationContext = context.getApplicationContext();
            this.f2711d = applicationContext;
            G0.w wVar = c0465l.f2817h;
            this.f2714g = wVar;
            c4641c = c0465l.j;
            i7 = c0465l.k;
            this.f2726u = false;
            this.f2718m = c0465l.f2823p;
            t10 = new T(this);
            u10 = new U();
            this.f2713f = new CopyOnWriteArraySet();
            handler = new Handler(c0465l.f2818i);
            AbstractC0458e[] abstractC0458eArrH0 = c0465l.f2811b.H0(handler, t10, t10, t10, t10);
            this.f2709b = abstractC0458eArrH0;
            this.f2725t = 1.0f;
            if (A0.A.f7a < 21) {
                AudioTrack audioTrack = this.f2719n;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.f2719n.release();
                    this.f2719n = null;
                }
                if (this.f2719n == null) {
                    this.f2719n = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.f2724s = this.f2719n.getAudioSessionId();
            } else {
                UUID uuid = AbstractC4645g.f39107a;
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f2724s = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            }
            this.f2727v = Collections.emptyList();
            this.f2728w = true;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {21, 22, 23, 24, 25, 26, 27, 28};
            int i10 = 0;
            for (int i11 = 8; i10 < i11; i11 = 8) {
                int i12 = iArr[i10];
                A0.b.g(!false);
                sparseBooleanArray.append(i12, true);
                i10++;
            }
            A0.b.g(!false);
            try {
                c0473u = new C0473u(abstractC0458eArrH0, c0465l.f2814e, c0465l.f2813d, c0465l.f2815f, c0465l.f2816g, wVar, c0465l.f2819l, c0465l.f2820m, c0465l.f2821n, c0465l.f2822o, c0465l.f2812c, c0465l.f2818i, this, new y0.L(new C4651m(sparseBooleanArray)));
                v10 = this;
            } catch (Throwable th) {
                th = th;
                v10 = this;
            }
        } catch (Throwable th2) {
            th = th2;
            v10 = this;
        }
        try {
            v10.f2712e = c0473u;
            A0.n nVar = c0473u.f2853h;
            if (!nVar.f50g) {
                nVar.f47d.add(new A0.m(t10));
            }
            c0473u.f2854i.add(t10);
            C0455b c0455b = new C0455b(context, handler, t10);
            v10.f2715h = c0455b;
            c0455b.g();
            C0457d c0457d = new C0457d(context, handler, t10);
            v10.f2716i = c0457d;
            if (A0.A.a(null, null)) {
                i9 = 0;
            } else {
                i9 = 0;
                c0457d.f2758e = 0;
            }
            X x3 = new X(context, handler, t10);
            v10.j = x3;
            x3.b(A0.A.q(c4641c.f39058c));
            int i13 = 6;
            B8.c cVar = new B8.c(i13);
            v10.k = cVar;
            N6.e eVar2 = new N6.e(i13);
            v10.f2717l = eVar2;
            v10.f2730y = E0(x3);
            v10.f2731z = h0.f39116e;
            v10.I0(1, 10, Integer.valueOf(v10.f2724s));
            v10.I0(2, 10, Integer.valueOf(v10.f2724s));
            v10.I0(1, 3, c4641c);
            v10.I0(2, 4, Integer.valueOf(i7));
            v10.I0(2, 5, Integer.valueOf(i9));
            v10.I0(1, 9, Boolean.valueOf(v10.f2726u));
            v10.I0(2, 7, u10);
            v10.I0(6, 8, u10);
            eVar.c();
        } catch (Throwable th3) {
            th = th3;
            v10.f2710c.c();
            throw th;
        }
    }

    public static void D0(V v10) {
        int iG0 = v10.G0();
        N6.e eVar = v10.f2717l;
        B8.c cVar = v10.k;
        if (iG0 != 1) {
            if (iG0 == 2 || iG0 == 3) {
                v10.L0();
                boolean z3 = v10.f2712e.f2869z.f2680p;
                v10.F0();
                cVar.getClass();
                v10.F0();
                eVar.getClass();
                return;
            }
            if (iG0 != 4) {
                throw new IllegalStateException();
            }
        }
        cVar.getClass();
        eVar.getClass();
    }

    public static C4648j E0(X x3) {
        x3.getClass();
        int i7 = A0.A.f7a;
        AudioManager audioManager = x3.f2740d;
        return new C4648j(0, i7 >= 28 ? audioManager.getStreamMinVolume(x3.f2742f) : 0, audioManager.getStreamMaxVolume(x3.f2742f));
    }

    public final boolean F0() {
        L0();
        return this.f2712e.f2869z.f2676l;
    }

    public final int G0() {
        L0();
        return this.f2712e.f2869z.f2671e;
    }

    public final void H0(int i7, int i9) {
        if (i7 == this.f2722q && i9 == this.f2723r) {
            return;
        }
        this.f2722q = i7;
        this.f2723r = i9;
        this.f2714g.onSurfaceSizeChanged(i7, i9);
        Iterator it = this.f2713f.iterator();
        while (it.hasNext()) {
            ((Player$Listener) it.next()).onSurfaceSizeChanged(i7, i9);
        }
    }

    public final void I0(int i7, int i9, Object obj) {
        for (AbstractC0458e abstractC0458e : this.f2709b) {
            if (abstractC0458e.f2760a == i7) {
                C0473u c0473u = this.f2712e;
                y0.X x3 = c0473u.f2869z.f2667a;
                int iH0 = c0473u.h0();
                B b8 = c0473u.f2852g;
                O o9 = new O(b8, abstractC0458e, x3, iH0, c0473u.f2860q, b8.j);
                A0.b.g(!o9.f2690g);
                o9.f2687d = i9;
                A0.b.g(!o9.f2690g);
                o9.f2688e = obj;
                o9.c();
            }
        }
    }

    public final void J0(Surface surface) {
        boolean z3;
        ArrayList arrayList = new ArrayList();
        for (AbstractC0458e abstractC0458e : this.f2709b) {
            if (abstractC0458e.f2760a == 2) {
                C0473u c0473u = this.f2712e;
                y0.X x3 = c0473u.f2869z.f2667a;
                int iH0 = c0473u.h0();
                B b8 = c0473u.f2852g;
                O o9 = new O(b8, abstractC0458e, x3, iH0, c0473u.f2860q, b8.j);
                A0.b.g(!o9.f2690g);
                o9.f2687d = 1;
                A0.b.g(true ^ o9.f2690g);
                o9.f2688e = surface;
                o9.c();
                arrayList.add(o9);
            }
        }
        Surface surface2 = this.f2720o;
        if (surface2 == null || surface2 == surface) {
            z3 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((O) it.next()).a(this.f2718m);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z3 = true;
            }
            z3 = false;
            Surface surface3 = this.f2720o;
            Surface surface4 = this.f2721p;
            if (surface3 == surface4) {
                surface4.release();
                this.f2721p = null;
            }
        }
        this.f2720o = surface;
        if (z3) {
            C0473u c0473u2 = this.f2712e;
            C0464k c0464k = new C0464k(2, 1003, new A0.f("Detaching surface timed out."));
            M m3 = c0473u2.f2869z;
            M mA = m3.a(m3.f2668b);
            mA.f2681q = mA.f2683s;
            mA.f2682r = 0L;
            M mE = mA.f(1).e(c0464k);
            c0473u2.f2861r++;
            A0.w wVar = c0473u2.f2852g.f2594h;
            wVar.getClass();
            A0.v vVarB = A0.w.b();
            vVarB.f71a = wVar.f73a.obtainMessage(6);
            vVarB.b();
            c0473u2.L0(mE, 0, 1, false, mE.f2667a.o() && !c0473u2.f2869z.f2667a.o(), 4, c0473u2.E0(mE), -1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void K0(int i7, int i9, boolean z3) {
        int i10 = 0;
        ?? r14 = (!z3 || i7 == -1) ? 0 : 1;
        if (r14 != 0 && i7 != 1) {
            i10 = 1;
        }
        C0473u c0473u = this.f2712e;
        M m3 = c0473u.f2869z;
        if (m3.f2676l == r14 && m3.f2677m == i10) {
            return;
        }
        c0473u.f2861r++;
        M mD = m3.d(i10, r14);
        A0.w wVar = c0473u.f2852g.f2594h;
        wVar.getClass();
        A0.v vVarB = A0.w.b();
        vVarB.f71a = wVar.f73a.obtainMessage(1, r14, i10);
        vVarB.b();
        c0473u.L0(mD, 0, i9, false, false, 5, -9223372036854775807L, -1);
    }

    public final void L0() {
        A0.e eVar = this.f2710c;
        synchronized (eVar) {
            boolean z3 = false;
            while (!eVar.f27a) {
                try {
                    eVar.wait();
                } catch (InterruptedException unused) {
                    z3 = true;
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.f2712e.f2858o.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.f2712e.f2858o.getThread().getName();
            int i7 = A0.A.f7a;
            Locale locale = Locale.US;
            String strI = AbstractC4549a.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            if (this.f2728w) {
                throw new IllegalStateException(strI);
            }
            A0.b.s("SimpleExoPlayer", strI, this.f2729x ? null : new IllegalStateException());
            this.f2729x = true;
        }
    }

    @Override // y0.P
    public final long getContentPosition() {
        L0();
        return this.f2712e.getContentPosition();
    }

    @Override // y0.P
    public final int getCurrentAdGroupIndex() {
        L0();
        return this.f2712e.getCurrentAdGroupIndex();
    }

    @Override // y0.P
    public final int getCurrentAdIndexInAdGroup() {
        L0();
        return this.f2712e.getCurrentAdIndexInAdGroup();
    }

    @Override // y0.P
    public final int getCurrentPeriodIndex() {
        L0();
        return this.f2712e.getCurrentPeriodIndex();
    }

    @Override // y0.P
    public final long getCurrentPosition() {
        L0();
        return this.f2712e.getCurrentPosition();
    }

    @Override // y0.P
    public final y0.X getCurrentTimeline() {
        L0();
        return this.f2712e.f2869z.f2667a;
    }

    @Override // y0.P
    public final void getRepeatMode() {
        L0();
        this.f2712e.getClass();
    }

    @Override // y0.P
    public final void getShuffleModeEnabled() {
        L0();
        this.f2712e.getClass();
    }

    @Override // y0.P
    public final int h0() {
        L0();
        C0473u c0473u = this.f2712e;
        c0473u.getClass();
        return c0473u.h0();
    }

    @Override // y0.P
    public final boolean isPlayingAd() {
        L0();
        return this.f2712e.isPlayingAd();
    }

    @Override // y0.P
    public final long k() {
        L0();
        return this.f2712e.k();
    }
}
