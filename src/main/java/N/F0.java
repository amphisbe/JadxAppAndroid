package n;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class F0 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f34572a;

    public F0(H0 h02) {
        this.f34572a = h02;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i7, int i9, int i10) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i7) {
        if (i7 == 1) {
            H0 h02 = this.f34572a;
            if (h02.f34606z.getInputMethodMode() == 2 || h02.f34606z.getContentView() == null) {
                return;
            }
            Handler handler = h02.f34602v;
            E0 e02 = h02.f34598r;
            handler.removeCallbacks(e02);
            e02.run();
        }
    }
}
