package d;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.kwai.network.a.B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC3292m implements InterfaceExecutorC3291l, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30910a = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f30911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f30913d;

    public ViewTreeObserverOnDrawListenerC3292m(AbstractActivityC3295p abstractActivityC3295p) {
        this.f30913d = abstractActivityC3295p;
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.f30912c) {
            return;
        }
        this.f30912c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f30911b = runnable;
        View decorView = this.f30913d.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        if (!this.f30912c) {
            decorView.postOnAnimation(new B(this, 26));
        } else if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f30911b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f30910a) {
                this.f30912c = false;
                this.f30913d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f30911b = null;
        r fullyDrawnReporter = this.f30913d.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.f30920a) {
            z3 = fullyDrawnReporter.f30921b;
        }
        if (z3) {
            this.f30912c = false;
            this.f30913d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30913d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
