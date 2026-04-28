package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.example.shortsky.model.SignModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0971z2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11730r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11731s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11732t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SignModel f11733u;

    public AbstractC0971z2(View view, ImageView imageView, TextView textView, TextView textView2) {
        super(view, 0, null);
        this.f11730r = imageView;
        this.f11731s = textView;
        this.f11732t = textView2;
    }

    public static AbstractC0971z2 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (AbstractC0971z2) AbstractC3574m.a(view, R.layout.rewards_sign_item, null);
    }
}
