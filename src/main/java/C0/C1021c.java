package c0;

import A0.p;
import J9.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: c0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1021c extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1023e f11923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f11924f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1021c(C1023e c1023e, Ref.ObjectRef objectRef) {
        super(0);
        this.f11923e = c1023e;
        this.f11924f = objectRef;
    }

    @Override // W9.a
    public final Object invoke() {
        C1023e c1023e = this.f11923e;
        c1023e.h().execute(new p(28, c1023e, this.f11924f));
        return A.f4453a;
    }
}
