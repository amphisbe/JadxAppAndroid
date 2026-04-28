package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f23597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f23598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f23599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f23602i;
    public final hb j;
    public final BitmapFactory.Options k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f23603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f23604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f23605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ac f23606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ac f23607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final sb f23608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f23609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f23610s;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23611a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23612b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23613c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f23614d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Drawable f23615e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Drawable f23616f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f23617g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23618h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f23619i = false;
        public hb j = hb.IN_SAMPLE_POWER_OF_2;
        public BitmapFactory.Options k = new BitmapFactory.Options();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f23620l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f23621m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Object f23622n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public ac f23623o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public ac f23624p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public sb f23625q = u8.a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Handler f23626r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f23627s = false;

        public a a(Bitmap.Config config) {
            if (config == null) {
                throw new IllegalArgumentException("bitmapConfig can't be null");
            }
            this.k.inPreferredConfig = config;
            return this;
        }
    }

    public wa(a aVar) {
        this.f23594a = aVar.f23611a;
        this.f23595b = aVar.f23612b;
        this.f23596c = aVar.f23613c;
        this.f23597d = aVar.f23614d;
        this.f23598e = aVar.f23615e;
        this.f23599f = aVar.f23616f;
        this.f23600g = aVar.f23617g;
        this.f23601h = aVar.f23618h;
        this.f23602i = aVar.f23619i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.f23603l = aVar.f23620l;
        this.f23604m = aVar.f23621m;
        this.f23605n = aVar.f23622n;
        this.f23606o = aVar.f23623o;
        this.f23607p = aVar.f23624p;
        this.f23608q = aVar.f23625q;
        this.f23609r = aVar.f23626r;
        this.f23610s = aVar.f23627s;
    }

    public BitmapFactory.Options a() {
        return this.k;
    }

    public sb b() {
        return this.f23608q;
    }

    public Object c() {
        return this.f23605n;
    }

    public hb d() {
        return this.j;
    }

    public boolean e() {
        return this.f23604m;
    }

    public boolean f() {
        return this.f23610s;
    }
}
