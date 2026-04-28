package Gb;

import Fb.AbstractC0478b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends AbstractC0479a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fb.c f3445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AbstractC0478b json, Fb.c value) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3445e = value;
        this.f3446f = value.f3084a.size();
        this.f3447g = -1;
    }

    @Override // Gb.AbstractC0479a
    public final Fb.j G(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (Fb.j) this.f3445e.f3084a.get(Integer.parseInt(tag));
    }

    @Override // Gb.AbstractC0479a
    public final String R(Cb.g desc, int i7) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return String.valueOf(i7);
    }

    @Override // Gb.AbstractC0479a
    public final Fb.j U() {
        return this.f3445e;
    }

    @Override // Db.a
    public final int j(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i7 = this.f3447g;
        if (i7 >= this.f3446f - 1) {
            return -1;
        }
        int i9 = i7 + 1;
        this.f3447g = i9;
        return i9;
    }
}
