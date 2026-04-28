package ob;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ob.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4143e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35616b = AtomicIntegerFieldUpdater.newUpdater(C4143e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F[] f35617a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C4143e(F[] fArr) {
        this.f35617a = fArr;
        this.notCompletedCount$volatile = fArr.length;
    }
}
