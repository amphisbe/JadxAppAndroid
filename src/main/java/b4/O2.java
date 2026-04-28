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
public abstract class O2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeLinearLayout f10901r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10902s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10903t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SignModel f10904u;

    public O2(View view, ShapeLinearLayout shapeLinearLayout, TextView textView, TextView textView2) {
        super(view, 0, null);
        this.f10901r = shapeLinearLayout;
        this.f10902s = textView;
        this.f10903t = textView2;
    }

    public static O2 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (O2) AbstractC3574m.a(view, R.layout.sign_dialog_rv_item_2, null);
    }
}
