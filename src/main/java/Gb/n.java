package Gb;

import Fb.AbstractC0478b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends AbstractC0479a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fb.z f3433e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AbstractC0478b json, Fb.z value) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3433e = value;
        this.f3409a.add("primitive");
    }

    @Override // Gb.AbstractC0479a
    public final Fb.j G(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag == "primitive") {
            return this.f3433e;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // Gb.AbstractC0479a
    public final Fb.j U() {
        return this.f3433e;
    }

    @Override // Db.a
    public final int j(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return 0;
    }
}
