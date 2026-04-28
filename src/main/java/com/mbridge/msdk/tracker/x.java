package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: loaded from: classes3.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f29056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f29057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f29058i;
    public final f j;

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p f29062d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f29066h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f29067i;
        private f j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29059a = 50;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29060b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29061c = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f29063e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f29064f = 50;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f29065g = 604800000;

        public b a(int i7, p pVar) {
            this.f29061c = i7;
            this.f29062d = pVar;
            return this;
        }

        public b b(int i7) {
            if (i7 <= 0) {
                this.f29059a = 50;
            } else {
                this.f29059a = i7;
            }
            return this;
        }

        public b c(int i7) {
            if (i7 < 0) {
                this.f29060b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
            } else {
                this.f29060b = i7;
            }
            return this;
        }

        public b d(int i7) {
            if (i7 < 0) {
                this.f29064f = 50;
            } else {
                this.f29064f = i7;
            }
            return this;
        }

        public b e(int i7) {
            if (i7 <= 0) {
                this.f29063e = 2;
            } else {
                this.f29063e = i7;
            }
            return this;
        }

        public b a(int i7) {
            if (i7 < 0) {
                this.f29065g = 604800000;
            } else {
                this.f29065g = i7;
            }
            return this;
        }

        public b a(d dVar) {
            this.f29066h = dVar;
            return this;
        }

        public b a(w wVar) {
            this.f29067i = wVar;
            return this;
        }

        public b a(f fVar) {
            this.j = fVar;
            return this;
        }

        public x a() {
            if (y.b(this.f29066h) && com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (y.b(this.f29067i) && com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((y.b(this.f29062d) || y.b(this.f29062d.b())) && com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new x(this);
        }
    }

    private x(b bVar) {
        this.f29050a = bVar.f29059a;
        this.f29051b = bVar.f29060b;
        this.f29052c = bVar.f29061c;
        this.f29053d = bVar.f29063e;
        this.f29054e = bVar.f29064f;
        this.f29055f = bVar.f29065g;
        this.f29056g = bVar.f29062d;
        this.f29057h = bVar.f29066h;
        this.f29058i = bVar.f29067i;
        this.j = bVar.j;
    }
}
