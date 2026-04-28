package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.bytedance2.internal.d;
import com.iab.omid.library.bytedance2.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class i implements com.iab.omid.library.bytedance2.devicevolume.c, d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f20927f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f20928a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.devicevolume.e f20929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.devicevolume.b f20930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.bytedance2.devicevolume.d f20931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f20932e;

    public i(com.iab.omid.library.bytedance2.devicevolume.e eVar, com.iab.omid.library.bytedance2.devicevolume.b bVar) {
        this.f20929b = eVar;
        this.f20930c = bVar;
    }

    private c a() {
        if (this.f20932e == null) {
            this.f20932e = c.c();
        }
        return this.f20932e;
    }

    public static i c() {
        if (f20927f == null) {
            f20927f = new i(new com.iab.omid.library.bytedance2.devicevolume.e(), new com.iab.omid.library.bytedance2.devicevolume.b());
        }
        return f20927f;
    }

    public float b() {
        return this.f20928a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f20931d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f20931d.d();
    }

    @Override // com.iab.omid.library.bytedance2.devicevolume.c
    public void a(float f5) {
        this.f20928a = f5;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f5);
        }
    }

    public void a(Context context) {
        this.f20931d = this.f20929b.a(new Handler(), context, this.f20930c.a(), this);
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean z3) {
        if (z3) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
