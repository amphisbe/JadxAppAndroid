package b4;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.CollectRecommendModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f11532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CollectRecommendModel f11533s;

    public r3(RecyclerView recyclerView, View view) {
        super(view, 1, null);
        this.f11532r = recyclerView;
    }

    public static r3 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (r3) AbstractC3574m.a(view, R.layout.video_collect_recommend, null);
    }
}
