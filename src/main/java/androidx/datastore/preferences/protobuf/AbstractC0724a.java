package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0724a {
    protected int memoizedHashCode;

    public abstract int a();

    public final int b(a0 a0Var) {
        AbstractC0743u abstractC0743u = (AbstractC0743u) this;
        int i7 = abstractC0743u.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iB = a0Var.b(this);
        abstractC0743u.memoizedSerializedSize = iB;
        return iB;
    }

    public abstract void c(C0732i c0732i);
}
