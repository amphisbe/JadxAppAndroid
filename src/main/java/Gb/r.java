package Gb;

import Fb.AbstractC0478b;
import K9.F;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends p {
    public final Fb.w j;
    public final List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3449m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AbstractC0478b json, Fb.w value) {
        super(json, value);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.j = value;
        List listC1 = K9.t.c1(value.f3130a.keySet());
        this.k = listC1;
        this.f3448l = listC1.size() * 2;
        this.f3449m = -1;
    }

    @Override // Gb.p, Gb.AbstractC0479a
    public final Fb.j G(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.f3449m % 2 == 0 ? Yb.d.H(tag) : (Fb.j) F.y(this.j, tag);
    }

    @Override // Gb.p, Gb.AbstractC0479a
    public final String R(Cb.g desc, int i7) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return (String) this.k.get(i7 / 2);
    }

    @Override // Gb.p, Gb.AbstractC0479a
    public final Fb.j U() {
        return this.j;
    }

    @Override // Gb.p
    /* JADX INFO: renamed from: X */
    public final Fb.w U() {
        return this.j;
    }

    @Override // Gb.p, Gb.AbstractC0479a, Db.a
    public final void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Gb.p, Db.a
    public final int j(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i7 = this.f3449m;
        if (i7 >= this.f3448l - 1) {
            return -1;
        }
        int i9 = i7 + 1;
        this.f3449m = i9;
        return i9;
    }
}
