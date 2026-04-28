package Eb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class U implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.c f2466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f2467b;

    public U(Ab.c serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f2466a = serializer;
        this.f2467b = new g0(serializer.getDescriptor());
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (decoder.B()) {
            return decoder.g(this.f2466a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(U.class), Reflection.getOrCreateKotlinClass(obj.getClass())) && Intrinsics.areEqual(this.f2466a, ((U) obj).f2466a);
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return this.f2467b;
    }

    public final int hashCode() {
        return this.f2466a.hashCode();
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (obj != null) {
            encoder.v(this.f2466a, obj);
        } else {
            encoder.s();
        }
    }
}
