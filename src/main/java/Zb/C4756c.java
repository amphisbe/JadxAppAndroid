package zb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ob.AbstractC4167w;

/* JADX INFO: renamed from: zb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4756c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f39952a = AtomicReferenceFieldUpdater.newUpdater(C4756c.class, Object.class, "reader$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f39953b = AtomicIntegerFieldUpdater.newUpdater(C4756c.class, "readers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f39954c = AtomicReferenceFieldUpdater.newUpdater(C4756c.class, Object.class, "writer$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f39955d = AtomicReferenceFieldUpdater.newUpdater(C4756c.class, Object.class, "exceptionWhenReading$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f39956e = AtomicReferenceFieldUpdater.newUpdater(C4756c.class, Object.class, "_value$volatile");
    private volatile /* synthetic */ Object _value$volatile;
    private volatile /* synthetic */ Object exceptionWhenReading$volatile;
    private volatile /* synthetic */ Object reader$volatile;
    private volatile /* synthetic */ int readers$volatile;
    private volatile /* synthetic */ Object writer$volatile;

    public C4756c(AbstractC4167w abstractC4167w) {
        this._value$volatile = abstractC4167w;
    }

    public final Object a() {
        f39952a.set(this, new Throwable("reader location"));
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f39953b;
        atomicIntegerFieldUpdater.incrementAndGet(this);
        Throwable th = (Throwable) f39954c.get(this);
        if (th != null) {
            f39955d.set(this, new IllegalStateException("Dispatchers.Main is used concurrently with setting it", th));
        }
        Object obj = f39956e.get(this);
        atomicIntegerFieldUpdater.decrementAndGet(this);
        return obj;
    }
}
