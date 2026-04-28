package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class A0 implements Ab.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A0 f2430b = new A0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f2431a = new V();

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.f2431a.deserialize(decoder);
        return J9.A.f4453a;
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return this.f2431a.getDescriptor();
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        J9.A value = (J9.A) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f2431a.serialize(encoder, value);
    }
}
