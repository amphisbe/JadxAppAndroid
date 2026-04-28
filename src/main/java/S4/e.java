package S4;

import B.RunnableC0324a;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f7297d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f7299b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f7300c = new AtomicBoolean(false);

    public e(Activity activity) {
        this.f7298a = new WeakReference(activity);
    }

    public final void a() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            RunnableC0324a runnableC0324a = new RunnableC0324a(this, 8);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnableC0324a.run();
            } else {
                this.f7299b.post(runnableC0324a);
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            a();
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
