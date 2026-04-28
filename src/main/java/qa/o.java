package qa;

import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4748a;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends AbstractC4287e implements InterfaceC4748a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f36428b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Ia.f fVar, Class klass) {
        super(fVar);
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f36428b = klass;
    }
}
