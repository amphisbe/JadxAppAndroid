package com.iab.omid.library.applovin.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.applovin.internal.d;
import com.iab.omid.library.applovin.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class i implements d.a, com.iab.omid.library.applovin.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f20798f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f20799a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.applovin.devicevolume.e f20800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.applovin.devicevolume.b f20801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.applovin.devicevolume.d f20802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f20803e;

    public i(com.iab.omid.library.applovin.devicevolume.e eVar, com.iab.omid.library.applovin.devicevolume.b bVar) {
        this.f20800b = eVar;
        this.f20801c = bVar;
    }

    private c a() {
        if (this.f20803e == null) {
            this.f20803e = c.c();
        }
        return this.f20803e;
    }

    public static i c() {
        if (f20798f == null) {
            f20798f = new i(new com.iab.omid.library.applovin.devicevolume.e(), new com.iab.omid.library.applovin.devicevolume.b());
        }
        return f20798f;
    }

    public float b() {
        return this.f20799a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f20802d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f20802d.d();
    }

    @Override // com.iab.omid.library.applovin.devicevolume.c
    public void a(float f5) {
        this.f20799a = f5;
        Iterator<com.iab.omid.library.applovin.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(f5);
        }
    }

    public void a(Context context) {
        this.f20802d = this.f20800b.a(new Handler(), context, this.f20801c.a(), this);
    }

    @Override // com.iab.omid.library.applovin.internal.d.a
    public void a(boolean z3) {
        if (z3) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
