package rb;

import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: loaded from: classes4.dex */
public final class T implements ob.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f37028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4155k f37031d;

    public T(V v10, long j, Object obj, C4155k c4155k) {
        this.f37028a = v10;
        this.f37029b = j;
        this.f37030c = obj;
        this.f37031d = c4155k;
    }

    @Override // ob.O
    public final void dispose() {
        V v10 = this.f37028a;
        synchronized (v10) {
            if (this.f37029b < v10.m()) {
                return;
            }
            Object[] objArr = v10.f37042g;
            Intrinsics.checkNotNull(objArr);
            if (W.d(objArr, this.f37029b) != this) {
                return;
            }
            W.e(objArr, this.f37029b, W.f37045a);
            v10.g();
        }
    }
}
