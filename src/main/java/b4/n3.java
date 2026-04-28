package b4;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11448r;

    public n3(View view, FrameLayout frameLayout) {
        super(view, 0, null);
        this.f11448r = frameLayout;
    }

    public static n3 B(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        return (n3) AbstractC3574m.a(view, R.layout.video_collect_ad_item, null);
    }
}
