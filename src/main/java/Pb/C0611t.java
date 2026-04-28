package Pb;

import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0611t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f6641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f6642b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f6643c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f6644d = new ArrayDeque();

    public final void a(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        c();
    }

    public final void b(Tb.g call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.f7644b.decrementAndGet();
        a(this.f6643c, call);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Pb.C0611t.c():void");
    }
}
