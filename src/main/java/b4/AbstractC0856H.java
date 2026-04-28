package b4;

import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: renamed from: b4.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0856H extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MagicIndicator f10759r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final StateLayout f10760s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TitleBar f10761t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f10762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10763v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ViewPager2 f10764w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public P3.e f10765x;

    public AbstractC0856H(View view, MagicIndicator magicIndicator, StateLayout stateLayout, TitleBar titleBar, TextView textView, TextView textView2, ViewPager2 viewPager2) {
        super(view, 1, null);
        this.f10759r = magicIndicator;
        this.f10760s = stateLayout;
        this.f10761t = titleBar;
        this.f10762u = textView;
        this.f10763v = textView2;
        this.f10764w = viewPager2;
    }
}
