package Eb;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class V implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2468a;

    public V() {
        J9.A objectInstance = J9.A.f4453a;
        Intrinsics.checkNotNullParameter("kotlin.Unit", "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.f2468a = C8.a.k(J9.h.f4468b, new Ab.f(this, 3));
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Cb.g descriptor = getDescriptor();
        Db.a aVarB = decoder.b(descriptor);
        int iJ = aVarB.j(getDescriptor());
        if (iJ != -1) {
            throw new Ab.i(AbstractC3879d.k(iJ, "Unexpected index "));
        }
        aVarB.c(descriptor);
        return J9.A.f4453a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return (Cb.g) this.f2468a.getValue();
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.b(getDescriptor()).c(getDescriptor());
    }
}
