package T3;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f7543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7544c;

    public /* synthetic */ m(ViewPager2 viewPager2, int i7, int i9) {
        this.f7542a = i9;
        this.f7543b = viewPager2;
        this.f7544c = i7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f7542a) {
            case 0:
                ViewPager2 vp = this.f7543b;
                Intrinsics.checkNotNullParameter(vp, "$vp");
                vp.setCurrentItem(this.f7544c, false);
                break;
            case 1:
                ViewPager2 vp2 = this.f7543b;
                Intrinsics.checkNotNullParameter(vp2, "$vp");
                vp2.setCurrentItem(this.f7544c);
                break;
            default:
                ViewPager2 vp3 = this.f7543b;
                Intrinsics.checkNotNullParameter(vp3, "$vp");
                vp3.setCurrentItem(this.f7544c);
                break;
        }
    }
}
