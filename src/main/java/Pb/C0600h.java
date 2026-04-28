package Pb;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0600h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0600h f6588n = new C0600h(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0600h f6589o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6598i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f6599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f6600m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        long seconds = timeUnit.toSeconds(Integer.MAX_VALUE);
        f6589o = new C0600h(false, false, -1, -1, false, false, false, seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE, -1, true, false, false, null);
    }

    public C0600h(boolean z3, boolean z7, int i7, int i9, boolean z10, boolean z11, boolean z12, int i10, int i11, boolean z13, boolean z14, boolean z15, String str) {
        this.f6590a = z3;
        this.f6591b = z7;
        this.f6592c = i7;
        this.f6593d = i9;
        this.f6594e = z10;
        this.f6595f = z11;
        this.f6596g = z12;
        this.f6597h = i10;
        this.f6598i = i11;
        this.j = z13;
        this.k = z14;
        this.f6599l = z15;
        this.f6600m = str;
    }

    public final String toString() {
        String str = this.f6600m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f6590a) {
            sb2.append("no-cache, ");
        }
        if (this.f6591b) {
            sb2.append("no-store, ");
        }
        int i7 = this.f6592c;
        if (i7 != -1) {
            sb2.append("max-age=");
            sb2.append(i7);
            sb2.append(", ");
        }
        int i9 = this.f6593d;
        if (i9 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i9);
            sb2.append(", ");
        }
        if (this.f6594e) {
            sb2.append("private, ");
        }
        if (this.f6595f) {
            sb2.append("public, ");
        }
        if (this.f6596g) {
            sb2.append("must-revalidate, ");
        }
        int i10 = this.f6597h;
        if (i10 != -1) {
            sb2.append("max-stale=");
            sb2.append(i10);
            sb2.append(", ");
        }
        int i11 = this.f6598i;
        if (i11 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i11);
            sb2.append(", ");
        }
        if (this.j) {
            sb2.append("only-if-cached, ");
        }
        if (this.k) {
            sb2.append("no-transform, ");
        }
        if (this.f6599l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        this.f6600m = string;
        return string;
    }
}
