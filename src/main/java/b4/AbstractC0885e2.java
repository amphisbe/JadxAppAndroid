package b4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0885e2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f11208r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final StateLayout f11209s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TitleBar f11210t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public w4.E f11211u;

    public AbstractC0885e2(View view, RecyclerView recyclerView, StateLayout stateLayout, TitleBar titleBar) {
        super(view, 3, null);
        this.f11208r = recyclerView;
        this.f11209s = stateLayout;
        this.f11210t = titleBar;
    }
}
