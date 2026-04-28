package f;

import g.AbstractC3493a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3414e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3411b f31682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC3493a f31683b;

    public C3414e(AbstractC3493a contract, InterfaceC3411b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(contract, "contract");
        this.f31682a = callback;
        this.f31683b = contract;
    }
}
