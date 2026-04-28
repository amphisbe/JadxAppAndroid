package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class I implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ab.c f2445a;

    public I(Ab.c cVar) {
        this.f2445a = cVar;
    }

    @Override // Eb.E
    public final Ab.c[] childSerializers() {
        return new Ab.c[]{this.f2445a};
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // Eb.E
    public final Ab.c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
