package Za;

import db.InterfaceC3329d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0680t extends e0 implements InterfaceC3329d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f9012c;

    public AbstractC0680t(B lowerBound, B upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        this.f9011b = lowerBound;
        this.f9012c = upperBound;
    }

    @Override // Za.AbstractC0685y
    public final List b0() {
        return x0().b0();
    }

    @Override // Za.AbstractC0685y
    public final K c0() {
        return x0().c0();
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return x0().h0();
    }

    @Override // Za.AbstractC0685y
    public final boolean m0() {
        return x0().m0();
    }

    public String toString() {
        return Ka.f.f4911c.Y(this);
    }

    @Override // Za.AbstractC0685y
    public Sa.o v() {
        return x0().v();
    }

    public abstract B x0();

    public abstract String y0(Ka.i iVar, Ka.i iVar2);
}
