package Tb;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7646a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j referent, Object obj) {
        super(referent);
        Intrinsics.checkNotNullParameter(referent, "referent");
        this.f7646a = obj;
    }
}
