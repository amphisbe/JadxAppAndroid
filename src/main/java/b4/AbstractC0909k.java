package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0909k extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11371r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f11372s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RecyclerView f11373t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11374u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinearLayout f11375v;

    public AbstractC0909k(View view, ImageView imageView, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, LinearLayout linearLayout) {
        super(view, 1, null);
        this.f11371r = imageView;
        this.f11372s = recyclerView;
        this.f11373t = recyclerView2;
        this.f11374u = textView;
        this.f11375v = linearLayout;
    }
}
