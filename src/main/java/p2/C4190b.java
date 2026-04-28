package p2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4167w;
import ob.M;
import ob.r0;
import t.AbstractC4428f;
import t2.C4435b;
import t2.InterfaceC4437d;
import vb.C4545e;
import vb.ExecutorC4544d;

/* JADX INFO: renamed from: p2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4190b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4167w f35827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC4167w f35828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC4167w f35829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC4167w f35830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC4437d f35831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f35833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35835i;
    public final Drawable j;
    public final Drawable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Drawable f35836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f35837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f35838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f35839o;

    public C4190b() {
        C4545e c4545e = M.f35587a;
        r0 r0VarL = tb.r.f37683a.l();
        ExecutorC4544d executorC4544d = ExecutorC4544d.f38378a;
        C4435b c4435b = InterfaceC4437d.f37428a;
        Bitmap.Config config = u2.g.f37763b;
        this.f35827a = r0VarL;
        this.f35828b = executorC4544d;
        this.f35829c = executorC4544d;
        this.f35830d = executorC4544d;
        this.f35831e = c4435b;
        this.f35832f = 3;
        this.f35833g = config;
        this.f35834h = true;
        this.f35835i = false;
        this.j = null;
        this.k = null;
        this.f35836l = null;
        this.f35837m = 1;
        this.f35838n = 1;
        this.f35839o = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4190b) {
            C4190b c4190b = (C4190b) obj;
            if (Intrinsics.areEqual(this.f35827a, c4190b.f35827a) && Intrinsics.areEqual(this.f35828b, c4190b.f35828b) && Intrinsics.areEqual(this.f35829c, c4190b.f35829c) && Intrinsics.areEqual(this.f35830d, c4190b.f35830d) && Intrinsics.areEqual(this.f35831e, c4190b.f35831e) && this.f35832f == c4190b.f35832f && this.f35833g == c4190b.f35833g && this.f35834h == c4190b.f35834h && this.f35835i == c4190b.f35835i && Intrinsics.areEqual(this.j, c4190b.j) && Intrinsics.areEqual(this.k, c4190b.k) && Intrinsics.areEqual(this.f35836l, c4190b.f35836l) && this.f35837m == c4190b.f35837m && this.f35838n == c4190b.f35838n && this.f35839o == c4190b.f35839o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b((this.f35833g.hashCode() + ((AbstractC4428f.d(this.f35832f) + ((this.f35831e.hashCode() + ((this.f35830d.hashCode() + ((this.f35829c.hashCode() + ((this.f35828b.hashCode() + (this.f35827a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f35834h), 31, this.f35835i);
        Drawable drawable = this.j;
        int iHashCode = (iB + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.k;
        int iHashCode2 = (iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f35836l;
        return AbstractC4428f.d(this.f35839o) + ((AbstractC4428f.d(this.f35838n) + ((AbstractC4428f.d(this.f35837m) + ((iHashCode2 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
