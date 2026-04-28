package b4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final StateLayout f10897r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f10898s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TitleBar f10899t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f10900u;

    public O1(View view, StateLayout stateLayout, RecyclerView recyclerView, TitleBar titleBar, TextView textView) {
        super(view, 0, null);
        this.f10897r = stateLayout;
        this.f10898s = recyclerView;
        this.f10899t = titleBar;
        this.f10900u = textView;
    }
}
