package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.example.shortsky.model.WDReward;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0947t2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11570r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f11571s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f11572t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11573u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public WDReward f11574v;

    public AbstractC0947t2(View view, ImageView imageView, FrameLayout frameLayout, ShapeTextView shapeTextView, TextView textView) {
        super(view, 0, null);
        this.f11570r = imageView;
        this.f11571s = frameLayout;
        this.f11572t = shapeTextView;
        this.f11573u = textView;
    }

    public static AbstractC0947t2 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (AbstractC0947t2) AbstractC3574m.a(view, R.layout.reward_task_watch_item_sub_get, null);
    }
}
