package k0;

import kotlin.jvm.internal.Intrinsics;
import ob.C4162q;

/* JADX INFO: loaded from: classes.dex */
public final class q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P9.j f33639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4162q f33640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L f33641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N9.i f33642d;

    /* JADX WARN: Multi-variable type inference failed */
    public q(W9.p transform, C4162q ack, L l9, N9.i callerContext) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(ack, "ack");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        this.f33639a = (P9.j) transform;
        this.f33640b = ack;
        this.f33641c = l9;
        this.f33642d = callerContext;
    }
}
