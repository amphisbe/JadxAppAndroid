package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Y extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11067r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f11068s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f11069t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CustomCoinsRewardsView f11070u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StateLayout f11071v;

    public Y(View view, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, CustomCoinsRewardsView customCoinsRewardsView, StateLayout stateLayout) {
        super(view, 0, null);
        this.f11067r = frameLayout;
        this.f11068s = imageView;
        this.f11069t = frameLayout2;
        this.f11070u = customCoinsRewardsView;
        this.f11071v = stateLayout;
    }
}
