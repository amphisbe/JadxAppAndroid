package b4;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.FeedbackDetailsModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0906j0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f11328r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FeedbackDetailsModel f11329s;

    public AbstractC0906j0(RecyclerView recyclerView, View view) {
        super(view, 0, null);
        this.f11328r = recyclerView;
    }

    public static AbstractC0906j0 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (AbstractC0906j0) AbstractC3574m.a(view, R.layout.feedback_details_item, null);
    }
}
