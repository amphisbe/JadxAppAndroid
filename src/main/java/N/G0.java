package n;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class G0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f34574a;

    public G0(H0 h02) {
        this.f34574a = h02;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C3934B c3934b;
        int action = motionEvent.getAction();
        int x3 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        H0 h02 = this.f34574a;
        if (action == 0 && (c3934b = h02.f34606z) != null && c3934b.isShowing() && x3 >= 0 && x3 < h02.f34606z.getWidth() && y10 >= 0 && y10 < h02.f34606z.getHeight()) {
            h02.f34602v.postDelayed(h02.f34598r, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        h02.f34602v.removeCallbacks(h02.f34598r);
        return false;
    }
}
