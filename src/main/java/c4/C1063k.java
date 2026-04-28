package c4;

import android.app.Activity;

/* JADX INFO: renamed from: c4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1063k implements y2.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1064l f12101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12102b;

    public C1063k(C1064l c1064l, long j) {
        this.f12101a = c1064l;
        this.f12102b = j;
    }

    @Override // y2.s
    public final void a(Activity activity) {
        y2.t.f39290g.f39293b.remove(this);
        C1064l c1064l = this.f12101a;
        c1064l.setIng(false);
        if (System.currentTimeMillis() >= this.f12102b) {
            c1064l.getOnComplete().invoke(c1064l);
        }
    }
}
