package M;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L0 f5498a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0592z f5500c;

    public Q(View view, InterfaceC0592z interfaceC0592z) {
        this.f5499b = view;
        this.f5500c = interfaceC0592z;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        L0 l0H = L0.h(view, windowInsets);
        int i7 = Build.VERSION.SDK_INT;
        InterfaceC0592z interfaceC0592z = this.f5500c;
        if (i7 < 30) {
            S.a(windowInsets, this.f5499b);
            if (l0H.equals(this.f5498a)) {
                return interfaceC0592z.onApplyWindowInsets(view, l0H).g();
            }
        }
        this.f5498a = l0H;
        L0 l0OnApplyWindowInsets = interfaceC0592z.onApplyWindowInsets(view, l0H);
        if (i7 >= 30) {
            return l0OnApplyWindowInsets.g();
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        P.c(view);
        return l0OnApplyWindowInsets.g();
    }
}
