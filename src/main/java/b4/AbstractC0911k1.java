package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.drake.statelayout.StateLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0911k1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f11382s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final StateLayout f11383t;

    public AbstractC0911k1(View view, FrameLayout frameLayout, LinearLayout linearLayout, StateLayout stateLayout) {
        super(view, 0, null);
        this.f11381r = frameLayout;
        this.f11382s = linearLayout;
        this.f11383t = stateLayout;
    }
}
