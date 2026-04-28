package t8;

import Za.O;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FrameLayout f37493r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f37494s;

    @Override // t8.f
    public final void g() {
        super.g();
        ViewGroup viewGroup = (ViewGroup) getPopupContentView();
        viewGroup.post(new w8.d(viewGroup, getMaxWidth(), getPopupWidth(), getMaxHeight(), getPopupHeight()));
    }

    @Override // t8.f
    public int getImplLayoutId() {
        return 0;
    }

    @Override // t8.f
    public final int getInnerLayoutId() {
        return R.layout._xpopup_center_popup_view;
    }

    @Override // t8.f
    public int getMaxWidth() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return 0;
        }
        int i7 = o9.f8946a;
        return i7 == 0 ? (int) (w8.a.c(getContext()) * 0.85f) : i7;
    }

    @Override // t8.f
    public s8.b getPopupAnimator() {
        return new s8.d(getPopupContentView(), getAnimationDuration(), 1);
    }

    @Override // t8.f
    public final void k() {
        FrameLayout frameLayout = this.f37493r;
        if (frameLayout.getChildCount() == 0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) frameLayout, false);
            this.f37494s = viewInflate;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewInflate.getLayoutParams();
            layoutParams.gravity = 17;
            frameLayout.addView(this.f37494s, layoutParams);
        }
        View popupContentView = getPopupContentView();
        this.f37475a.getClass();
        float f5 = 0;
        popupContentView.setTranslationX(f5);
        View popupContentView2 = getPopupContentView();
        this.f37475a.getClass();
        popupContentView2.setTranslationY(f5);
        ViewGroup viewGroup = (ViewGroup) getPopupContentView();
        viewGroup.post(new w8.d(viewGroup, getMaxWidth(), getPopupWidth(), getMaxHeight(), getPopupHeight()));
    }
}
