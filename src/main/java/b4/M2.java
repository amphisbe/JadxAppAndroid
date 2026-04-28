package b4;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.example.shortsky.model.SignModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class M2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeLinearLayout f10880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SignModel f10883u;

    public M2(View view, ShapeLinearLayout shapeLinearLayout, TextView textView, TextView textView2) {
        super(view, 0, null);
        this.f10880r = shapeLinearLayout;
        this.f10881s = textView;
        this.f10882t = textView2;
    }

    public static M2 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (M2) AbstractC3574m.a(view, R.layout.sign_dialog_rv_item_1, null);
    }
}
