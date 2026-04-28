package n;

import M.AbstractC0561e0;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class W extends D.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f34658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f34659i;
    public final /* synthetic */ WeakReference j;
    public final /* synthetic */ C3955b0 k;

    public W(C3955b0 c3955b0, int i7, int i9, WeakReference weakReference) {
        this.k = c3955b0;
        this.f34658h = i7;
        this.f34659i = i9;
        this.j = weakReference;
    }

    @Override // D.b
    public final void g(int i7) {
    }

    @Override // D.b
    public final void h(Typeface typeface) {
        int i7;
        if (Build.VERSION.SDK_INT >= 28 && (i7 = this.f34658h) != -1) {
            typeface = AbstractC3953a0.a(typeface, i7, (this.f34659i & 2) != 0);
        }
        C3955b0 c3955b0 = this.k;
        if (c3955b0.f34682m) {
            c3955b0.f34681l = typeface;
            TextView textView = (TextView) this.j.get();
            if (textView != null) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                if (textView.isAttachedToWindow()) {
                    textView.post(new I5.a(textView, c3955b0.j, 3, typeface));
                } else {
                    textView.setTypeface(typeface, c3955b0.j);
                }
            }
        }
    }
}
