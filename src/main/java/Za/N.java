package Za;

import ab.InterfaceC0712b;
import db.InterfaceC3329d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class N extends AbstractC0664c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N f8942b = new N(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N f8943c = new N(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N f8944d = new N(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8945a;

    public /* synthetic */ N(int i7) {
        this.f8945a = i7;
    }

    @Override // Za.AbstractC0664c
    public final db.e E(O state, InterfaceC3329d type) {
        switch (this.f8945a) {
            case 0:
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return ((InterfaceC0712b) state.f8949d).v0(type);
            case 1:
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            default:
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return ((InterfaceC0712b) state.f8949d).e(type);
        }
    }
}
