package b4;

import android.view.View;
import android.widget.FrameLayout;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f10615r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final StateLayout f10616s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TitleBar f10617t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public P3.e f10618u;

    public C0(View view, FrameLayout frameLayout, StateLayout stateLayout, TitleBar titleBar) {
        super(view, 1, null);
        this.f10615r = frameLayout;
        this.f10616s = stateLayout;
        this.f10617t = titleBar;
    }
}
