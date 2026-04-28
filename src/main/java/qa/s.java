package qa;

import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4748a;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends AbstractC4287e implements InterfaceC4748a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Enum f36432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Ia.f fVar, Enum value) {
        super(fVar);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f36432b = value;
    }
}
