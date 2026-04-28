package T3;

import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.x0;

/* JADX INFO: renamed from: T3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0626b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4131A f7507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f7509c;

    public C0626b(InterfaceC4131A coroutineScope, int i7) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f7507a = coroutineScope;
        this.f7508b = i7;
    }

    public final void a(W9.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        x0 x0Var = this.f7509c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f7509c = AbstractC4133C.w(this.f7507a, null, null, new C0625a(this, block, null), 3);
    }
}
