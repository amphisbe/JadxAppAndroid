package b4;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.RewardTaskTypeModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f10602r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10603s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RewardTaskTypeModel f10604t;

    public B2(View view, RecyclerView recyclerView, TextView textView) {
        super(view, 0, null);
        this.f10602r = recyclerView;
        this.f10603s = textView;
    }

    public static B2 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (B2) AbstractC3574m.a(view, R.layout.rewards_task_type_item, null);
    }
}
