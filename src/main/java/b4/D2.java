package b4;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.RewardTaskModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f10631r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10632s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f10633t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RewardTaskModel f10634u;

    public D2(View view, RecyclerView recyclerView, TextView textView, ShapeTextView shapeTextView) {
        super(view, 1, null);
        this.f10631r = recyclerView;
        this.f10632s = textView;
        this.f10633t = shapeTextView;
    }

    public static D2 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (D2) AbstractC3574m.a(view, R.layout.rewards_task_watch_item, null);
    }
}
