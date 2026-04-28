package a0;

import A0.p;
import J9.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: a0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0690c extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0692e f9046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9047f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0690c(C0692e c0692e, Ref.ObjectRef objectRef) {
        super(0);
        this.f9046e = c0692e;
        this.f9047f = objectRef;
    }

    @Override // W9.a
    public final Object invoke() {
        C0692e c0692e = this.f9046e;
        c0692e.g().execute(new p(24, c0692e, this.f9047f));
        return A.f4453a;
    }
}
