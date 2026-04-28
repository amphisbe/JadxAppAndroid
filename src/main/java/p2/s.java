package p2;

import android.view.View;
import android.widget.ImageView;
import androidx.view.Lifecycle;
import ob.x0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f35924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f35925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f35926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f35927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35928e;

    public s(ImageView imageView) {
        this.f35924a = imageView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        q qVar = this.f35927d;
        if (qVar == null) {
            return;
        }
        this.f35928e = true;
        qVar.f35918a.b(qVar.f35919b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        q qVar = this.f35927d;
        if (qVar != null) {
            qVar.f35922e.a(null);
            Lifecycle lifecycle = qVar.f35921d;
            r2.a aVar = qVar.f35920c;
            if (aVar != null) {
                lifecycle.removeObserver(aVar);
            }
            lifecycle.removeObserver(qVar);
        }
    }
}
