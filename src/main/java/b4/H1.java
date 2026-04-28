package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f10769r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f10770s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10771t;

    public H1(View view, ImageView imageView, RecyclerView recyclerView, TextView textView) {
        super(view, 0, null);
        this.f10769r = imageView;
        this.f10770s = recyclerView;
        this.f10771t = textView;
    }
}
