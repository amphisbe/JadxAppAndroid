package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1521Fn {
    public final Handler A00;
    public final InterfaceC1522Fo A01;

    public C1521Fn(Handler handler, InterfaceC1522Fo interfaceC1522Fo) {
        this.A00 = interfaceC1522Fo != null ? (Handler) C3M.A01(handler) : null;
        this.A01 = interfaceC1522Fo;
    }

    public final void A00(final int i7, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fj
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A02(i7, j);
                }
            });
        }
    }

    public final void A01(final int i7, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fa
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A03(i7, j);
                }
            });
        }
    }

    public final /* synthetic */ void A02(int i7, long j) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).ACr(i7, j);
    }

    public final /* synthetic */ void A03(int i7, long j) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AD7(i7, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A04(int i7, C2926or c2926or) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC1520Fm(this, i7, c2926or));
        }
    }

    public final void A05(final C2926or c2926or, final C12735j c12735j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fg
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A06(c2926or, c12735j);
                }
            });
        }
    }

    public final /* synthetic */ void A06(C2926or c2926or, C12735j c12735j) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AFk(c2926or);
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AFl(c2926or, c12735j);
    }

    public final void A07(final C2879o4 c2879o4) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fi
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A08(c2879o4);
                }
            });
        }
    }

    public final /* synthetic */ void A08(C2879o4 c2879o4) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AFr(c2879o4);
    }

    public final void A09(final C12705g c12705g) {
        c12705g.A02();
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fk
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0B(c12705g);
                }
            });
        }
    }

    public final void A0A(final C12705g c12705g) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fe
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0C(c12705g);
                }
            });
        }
    }

    public final /* synthetic */ void A0B(C12705g c12705g) {
        c12705g.A02();
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AFe(c12705g);
    }

    public final /* synthetic */ void A0C(C12705g c12705g) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AFf(c12705g);
    }

    public final void A0D(final Object obj) {
        if (this.A00 != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Ff
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0E(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final /* synthetic */ void A0E(Object obj, long j) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AEx(obj, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A0F(final String str) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fh
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0G(final String str, final long j, final long j9) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fd
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0H(str, j, j9);
                }
            });
        }
    }

    public final /* synthetic */ void A0H(String str, long j, long j9) {
        ((InterfaceC1522Fo) AbstractC12384a.A0f(this.A01)).AFd(str, j, j9);
    }
}
