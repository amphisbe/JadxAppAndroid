package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class r implements O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f9853b = new r(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9854a;

    public /* synthetic */ r(int i7) {
        this.f9854a = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean isSupported(Class cls) {
        switch (this.f9854a) {
            case 0:
                return AbstractC0743u.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final Z messageInfoFor(Class cls) {
        switch (this.f9854a) {
            case 0:
                if (!AbstractC0743u.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (Z) AbstractC0743u.e(cls.asSubclass(AbstractC0743u.class)).d(3);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
