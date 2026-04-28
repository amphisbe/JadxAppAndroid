package n;

import M.AbstractC0561e0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class E0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0 f34571b;

    public /* synthetic */ E0(H0 h02, int i7) {
        this.f34570a = i7;
        this.f34571b = h02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H0 h02 = this.f34571b;
        switch (this.f34570a) {
            case 0:
                C3997w0 c3997w0 = h02.f34585c;
                if (c3997w0 != null) {
                    c3997w0.setListSelectionHidden(true);
                    c3997w0.requestLayout();
                }
                break;
            default:
                C3997w0 c3997w02 = h02.f34585c;
                if (c3997w02 != null) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (c3997w02.isAttachedToWindow() && h02.f34585c.getCount() > h02.f34585c.getChildCount() && h02.f34585c.getChildCount() <= h02.f34593m) {
                        h02.f34606z.setInputMethodMode(2);
                        h02.show();
                        break;
                    }
                }
                break;
        }
    }
}
