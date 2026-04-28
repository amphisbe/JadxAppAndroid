package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.WithdrawModel;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f10605r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f10606s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10607t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RecyclerView f10608u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinearLayout f10609v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public WithdrawModel f10610w;

    public B3(View view, ImageView imageView, ShapeTextView shapeTextView, TextView textView, RecyclerView recyclerView, LinearLayout linearLayout) {
        super(view, 8, null);
        this.f10605r = imageView;
        this.f10606s = shapeTextView;
        this.f10607t = textView;
        this.f10608u = recyclerView;
        this.f10609v = linearLayout;
    }

    public abstract void B(WithdrawModel withdrawModel);
}
