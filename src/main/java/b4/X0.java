package b4;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.HomeStyle1Model;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f11051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HomeStyle1Model f11052s;

    public X0(RecyclerView recyclerView, View view) {
        super(view, 0, null);
        this.f11051r = recyclerView;
    }

    public static X0 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (X0) AbstractC3574m.a(view, R.layout.home_style1_module, null);
    }
}
