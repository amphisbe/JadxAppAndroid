package b4;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11060r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final EditText f11061s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11062t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RecyclerView f11063u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ShapeTextView f11064v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TitleBar f11065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o4.q f11066x;

    public X2(View view, ImageView imageView, EditText editText, TextView textView, RecyclerView recyclerView, ShapeTextView shapeTextView, TitleBar titleBar) {
        super(view, 1, null);
        this.f11060r = imageView;
        this.f11061s = editText;
        this.f11062t = textView;
        this.f11063u = recyclerView;
        this.f11064v = shapeTextView;
        this.f11065w = titleBar;
    }
}
