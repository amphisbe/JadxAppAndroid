package Fb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3109i;
    public final String j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3110l;

    public h(boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, String prettyPrintIndent, boolean z14, boolean z15, String classDiscriminator, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        this.f3101a = z3;
        this.f3102b = z7;
        this.f3103c = z10;
        this.f3104d = z11;
        this.f3105e = z12;
        this.f3106f = z13;
        this.f3107g = prettyPrintIndent;
        this.f3108h = z14;
        this.f3109i = z15;
        this.j = classDiscriminator;
        this.k = z16;
        this.f3110l = z17;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb2.append(this.f3101a);
        sb2.append(", ignoreUnknownKeys=");
        sb2.append(this.f3102b);
        sb2.append(", isLenient=");
        sb2.append(this.f3103c);
        sb2.append(", allowStructuredMapKeys=");
        sb2.append(this.f3104d);
        sb2.append(", prettyPrint=");
        sb2.append(this.f3105e);
        sb2.append(", explicitNulls=");
        sb2.append(this.f3106f);
        sb2.append(", prettyPrintIndent='");
        sb2.append(this.f3107g);
        sb2.append("', coerceInputValues=");
        sb2.append(this.f3108h);
        sb2.append(", useArrayPolymorphism=");
        sb2.append(this.f3109i);
        sb2.append(", classDiscriminator='");
        sb2.append(this.j);
        sb2.append("', allowSpecialFloatingPointValues=");
        return Z1.a.o(sb2, this.k, ')');
    }
}
