package M;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5469b;

    public /* synthetic */ F(int i7, View view) {
        this.f5468a = i7;
        this.f5469b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5468a) {
            case 0:
                View view = this.f5469b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            default:
                View view2 = this.f5469b;
                ((InputMethodManager) C.h.getSystemService(view2.getContext(), InputMethodManager.class)).showSoftInput(view2, 1);
                break;
        }
    }
}
