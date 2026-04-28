package Za;

import java.util.ArrayList;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class H extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8934c;

    public H(ArrayList arrayList) {
        this.f8934c = arrayList;
    }

    @Override // Za.S
    public final U h(P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f8934c.contains(key)) {
            return null;
        }
        InterfaceC3814i interfaceC3814iD = key.d();
        Intrinsics.checkNotNull(interfaceC3814iD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return c0.j((ka.W) interfaceC3814iD);
    }
}
