package b4;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.SectionPageModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0921n extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RecyclerView f11423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public SectionPageModel f11424s;

    public AbstractC0921n(RecyclerView recyclerView, View view) {
        super(view, 0, null);
        this.f11423r = recyclerView;
    }

    public static AbstractC0921n B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (AbstractC0921n) AbstractC3574m.a(view, R.layout.anthology_page, null);
    }
}
