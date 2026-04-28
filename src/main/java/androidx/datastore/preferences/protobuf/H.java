package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class H implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O[] f9742a;

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean isSupported(Class cls) {
        for (O o9 : this.f9742a) {
            if (o9.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final Z messageInfoFor(Class cls) {
        for (O o9 : this.f9742a) {
            if (o9.isSupported(cls)) {
                return o9.messageInfoFor(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
