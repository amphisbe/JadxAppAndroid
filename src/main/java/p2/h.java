package p2;

import Pb.D;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.view.Lifecycle;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4167w;
import q2.InterfaceC4250g;
import t.AbstractC4428f;
import t2.InterfaceC4437d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f35865A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f35866B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f35867C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r2.b f35870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B8.c f35871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap.Config f35872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f35873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC4437d f35874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f35875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f35876i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f35877l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f35878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AbstractC4167w f35879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AbstractC4167w f35880o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AbstractC4167w f35881p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC4167w f35882q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lifecycle f35883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC4250g f35884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final m f35885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Integer f35886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f35887v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C4191c f35888w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C4190b f35889x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f35890y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f35891z;

    public h(Context context, Object obj, r2.b bVar, B8.c cVar, Bitmap.Config config, int i7, List list, InterfaceC4437d interfaceC4437d, D d9, p pVar, boolean z3, boolean z7, boolean z10, boolean z11, int i9, int i10, int i11, AbstractC4167w abstractC4167w, AbstractC4167w abstractC4167w2, AbstractC4167w abstractC4167w3, AbstractC4167w abstractC4167w4, Lifecycle lifecycle, InterfaceC4250g interfaceC4250g, int i12, m mVar, Integer num, Integer num2, C4191c c4191c, C4190b c4190b) {
        this.f35868a = context;
        this.f35869b = obj;
        this.f35870c = bVar;
        this.f35871d = cVar;
        this.f35872e = config;
        this.f35890y = i7;
        this.f35873f = list;
        this.f35874g = interfaceC4437d;
        this.f35875h = d9;
        this.f35876i = pVar;
        this.j = z3;
        this.k = z7;
        this.f35877l = z10;
        this.f35878m = z11;
        this.f35891z = i9;
        this.f35865A = i10;
        this.f35866B = i11;
        this.f35879n = abstractC4167w;
        this.f35880o = abstractC4167w2;
        this.f35881p = abstractC4167w3;
        this.f35882q = abstractC4167w4;
        this.f35883r = lifecycle;
        this.f35884s = interfaceC4250g;
        this.f35867C = i12;
        this.f35885t = mVar;
        this.f35886u = num;
        this.f35887v = num2;
        this.f35888w = c4191c;
        this.f35889x = c4190b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Intrinsics.areEqual(this.f35868a, hVar.f35868a) && Intrinsics.areEqual(this.f35869b, hVar.f35869b) && Intrinsics.areEqual(this.f35870c, hVar.f35870c) && Intrinsics.areEqual(this.f35871d, hVar.f35871d) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && this.f35872e == hVar.f35872e && Intrinsics.areEqual((Object) null, (Object) null) && this.f35890y == hVar.f35890y && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f35873f, hVar.f35873f) && Intrinsics.areEqual(this.f35874g, hVar.f35874g) && Intrinsics.areEqual(this.f35875h, hVar.f35875h) && Intrinsics.areEqual(this.f35876i, hVar.f35876i) && this.j == hVar.j && this.k == hVar.k && this.f35877l == hVar.f35877l && this.f35878m == hVar.f35878m && this.f35891z == hVar.f35891z && this.f35865A == hVar.f35865A && this.f35866B == hVar.f35866B && Intrinsics.areEqual(this.f35879n, hVar.f35879n) && Intrinsics.areEqual(this.f35880o, hVar.f35880o) && Intrinsics.areEqual(this.f35881p, hVar.f35881p) && Intrinsics.areEqual(this.f35882q, hVar.f35882q) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f35886u, hVar.f35886u) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f35887v, hVar.f35887v) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f35883r, hVar.f35883r) && Intrinsics.areEqual(this.f35884s, hVar.f35884s) && this.f35867C == hVar.f35867C && Intrinsics.areEqual(this.f35885t, hVar.f35885t) && Intrinsics.areEqual(this.f35888w, hVar.f35888w) && Intrinsics.areEqual(this.f35889x, hVar.f35889x)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f35869b.hashCode() + (this.f35868a.hashCode() * 31)) * 31;
        r2.b bVar = this.f35870c;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        B8.c cVar = this.f35871d;
        int iHashCode3 = (this.f35885t.f35908a.hashCode() + ((AbstractC4428f.d(this.f35867C) + ((this.f35884s.hashCode() + ((this.f35883r.hashCode() + ((this.f35882q.hashCode() + ((this.f35881p.hashCode() + ((this.f35880o.hashCode() + ((this.f35879n.hashCode() + ((AbstractC4428f.d(this.f35866B) + ((AbstractC4428f.d(this.f35865A) + ((AbstractC4428f.d(this.f35891z) + com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b((this.f35876i.f35917a.hashCode() + ((((this.f35874g.hashCode() + AbstractC4549a.d(this.f35873f, (AbstractC4428f.d(this.f35890y) + ((this.f35872e.hashCode() + ((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 29791)) * 961)) * 29791, 31)) * 31) + Arrays.hashCode(this.f35875h.f6404a)) * 31)) * 31, 31, this.j), 31, this.k), 31, this.f35877l), 31, this.f35878m)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961;
        Integer num = this.f35886u;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 961;
        Integer num2 = this.f35887v;
        return this.f35889x.hashCode() + ((this.f35888w.hashCode() + ((iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 923521)) * 31);
    }
}
