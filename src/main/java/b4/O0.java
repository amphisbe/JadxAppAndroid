package b4;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.HelpTitleModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f10894r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeLinearLayout f10895s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public HelpTitleModel f10896t;

    public O0(View view, RecyclerView recyclerView, ShapeLinearLayout shapeLinearLayout) {
        super(view, 1, null);
        this.f10894r = recyclerView;
        this.f10895s = shapeLinearLayout;
    }

    public static O0 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (O0) AbstractC3574m.a(view, R.layout.help_title_item, null);
    }
}
