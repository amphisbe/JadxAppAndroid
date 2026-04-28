package androidx.work;

import android.content.Context;
import b2.ExecutorC0844i;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.C4154j0;
import ob.C4155k;
import ob.M;
import tb.C4465c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010%\u001a\u00020$8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010\u0019\u001a\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", MetricsSQLiteCacheKt.METRICS_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lj6/c;", "Landroidx/work/q;", "startWork", "()Lj6/c;", "Landroidx/work/k;", "getForegroundInfo", "(LN9/d;)Ljava/lang/Object;", "Landroidx/work/i;", "data", "LJ9/A;", "setProgress", "(Landroidx/work/i;LN9/d;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Landroidx/work/k;LN9/d;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Lob/r;", "job", "Lob/r;", "getJob$work_runtime_ktx_release", "()Lob/r;", "Lc2/k;", "future", "Lc2/k;", "getFuture$work_runtime_ktx_release", "()Lc2/k;", "Lob/w;", "coroutineContext", "Lob/w;", "getCoroutineContext", "()Lob/w;", "getCoroutineContext$annotations", "work-runtime-ktx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class CoroutineWorker extends ListenableWorker {
    private final AbstractC4167w coroutineContext;
    private final c2.k future;
    private final ob.r job;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.job = AbstractC4133C.c();
        c2.k kVar = new c2.k();
        Intrinsics.checkNotNullExpressionValue(kVar, "create()");
        this.future = kVar;
        kVar.addListener(new y(this, 1), (ExecutorC0844i) ((a2.f) getTaskExecutor()).f9076b);
        this.coroutineContext = M.f35587a;
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, N9.d dVar) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(N9.d dVar);

    public AbstractC4167w getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(N9.d dVar) {
        return getForegroundInfo$suspendImpl(this, dVar);
    }

    @Override // androidx.work.ListenableWorker
    public final j6.c getForegroundInfoAsync() {
        C4154j0 c4154j0C = AbstractC4133C.c();
        C4465c c4465cB = AbstractC4133C.b(getCoroutineContext().plus(c4154j0C));
        m mVar = new m(c4154j0C);
        AbstractC4133C.w(c4465cB, null, null, new f(mVar, this, null), 3);
        return mVar;
    }

    /* JADX INFO: renamed from: getFuture$work_runtime_ktx_release, reason: from getter */
    public final c2.k getFuture() {
        return this.future;
    }

    /* JADX INFO: renamed from: getJob$work_runtime_ktx_release, reason: from getter */
    public final ob.r getJob() {
        return this.job;
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(k kVar, N9.d frame) throws Throwable {
        Object objR;
        j6.c foregroundAsync = setForegroundAsync(kVar);
        Intrinsics.checkNotNullExpressionValue(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                objR = foregroundAsync.get();
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                if (cause == null) {
                    throw e2;
                }
                throw cause;
            }
        } else {
            C4155k c4155k = new C4155k(1, fc.a.t(frame));
            c4155k.s();
            foregroundAsync.addListener(new j6.b(9, c4155k, foregroundAsync, false), j.f10419a);
            objR = c4155k.r();
            if (objR == O9.a.f6161a) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
        }
        return objR == O9.a.f6161a ? objR : J9.A.f4453a;
    }

    public final Object setProgress(i iVar, N9.d frame) throws Throwable {
        Object objR;
        j6.c progressAsync = setProgressAsync(iVar);
        Intrinsics.checkNotNullExpressionValue(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                objR = progressAsync.get();
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                if (cause == null) {
                    throw e2;
                }
                throw cause;
            }
        } else {
            C4155k c4155k = new C4155k(1, fc.a.t(frame));
            c4155k.s();
            progressAsync.addListener(new j6.b(9, c4155k, progressAsync, false), j.f10419a);
            objR = c4155k.r();
            if (objR == O9.a.f6161a) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
        }
        return objR == O9.a.f6161a ? objR : J9.A.f4453a;
    }

    @Override // androidx.work.ListenableWorker
    public final j6.c startWork() {
        AbstractC4133C.w(AbstractC4133C.b(getCoroutineContext().plus(this.job)), null, null, new g(this, null), 3);
        return this.future;
    }
}
