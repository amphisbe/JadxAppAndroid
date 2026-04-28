package p2;

import Pb.D;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import q2.C4249f;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f35895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorSpace f35896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4249f f35897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f35902i;
    public final D j;
    public final p k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f35903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f35904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f35905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f35906o;

    public l(Context context, Bitmap.Config config, ColorSpace colorSpace, C4249f c4249f, int i7, boolean z3, boolean z7, boolean z10, String str, D d9, p pVar, m mVar, int i9, int i10, int i11) {
        this.f35894a = context;
        this.f35895b = config;
        this.f35896c = colorSpace;
        this.f35897d = c4249f;
        this.f35898e = i7;
        this.f35899f = z3;
        this.f35900g = z7;
        this.f35901h = z10;
        this.f35902i = str;
        this.j = d9;
        this.k = pVar;
        this.f35903l = mVar;
        this.f35904m = i9;
        this.f35905n = i10;
        this.f35906o = i11;
    }

    public static l a(l lVar, Bitmap.Config config) {
        Context context = lVar.f35894a;
        ColorSpace colorSpace = lVar.f35896c;
        C4249f c4249f = lVar.f35897d;
        int i7 = lVar.f35898e;
        boolean z3 = lVar.f35899f;
        boolean z7 = lVar.f35900g;
        boolean z10 = lVar.f35901h;
        String str = lVar.f35902i;
        D d9 = lVar.j;
        p pVar = lVar.k;
        m mVar = lVar.f35903l;
        int i9 = lVar.f35904m;
        int i10 = lVar.f35905n;
        int i11 = lVar.f35906o;
        lVar.getClass();
        return new l(context, config, colorSpace, c4249f, i7, z3, z7, z10, str, d9, pVar, mVar, i9, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (Intrinsics.areEqual(this.f35894a, lVar.f35894a) && this.f35895b == lVar.f35895b && Intrinsics.areEqual(this.f35896c, lVar.f35896c) && Intrinsics.areEqual(this.f35897d, lVar.f35897d) && this.f35898e == lVar.f35898e && this.f35899f == lVar.f35899f && this.f35900g == lVar.f35900g && this.f35901h == lVar.f35901h && Intrinsics.areEqual(this.f35902i, lVar.f35902i) && Intrinsics.areEqual(this.j, lVar.j) && Intrinsics.areEqual(this.k, lVar.k) && Intrinsics.areEqual(this.f35903l, lVar.f35903l) && this.f35904m == lVar.f35904m && this.f35905n == lVar.f35905n && this.f35906o == lVar.f35906o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f35895b.hashCode() + (this.f35894a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f35896c;
        int iB = com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b((AbstractC4428f.d(this.f35898e) + ((this.f35897d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f35899f), 31, this.f35900g), 31, this.f35901h);
        String str = this.f35902i;
        return AbstractC4428f.d(this.f35906o) + ((AbstractC4428f.d(this.f35905n) + ((AbstractC4428f.d(this.f35904m) + ((this.f35903l.f35908a.hashCode() + ((this.k.f35917a.hashCode() + ((((iB + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.j.f6404a)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
