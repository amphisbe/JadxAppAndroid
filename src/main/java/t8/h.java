package t8;

import Za.O;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;
import com.lxj.xpopup.widget.SmartDragLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SmartDragLayout f37491r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s8.g f37492s;

    @Override // t8.f
    public final void e() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return;
        }
        o9.getClass();
        Handler handler = this.j;
        d dVar = this.f37487o;
        handler.removeCallbacks(dVar);
        handler.postDelayed(dVar, 0L);
    }

    @Override // t8.f
    public final void f() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return;
        }
        o9.getClass();
        this.f37475a.getClass();
        this.f37491r.close();
    }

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
        return R.layout._xpopup_bottom_popup_view;
    }

    @Override // t8.f
    public s8.b getPopupAnimator() {
        if (this.f37475a == null) {
            return null;
        }
        if (this.f37492s == null) {
            this.f37492s = new s8.g(getPopupContentView(), getAnimationDuration(), 13);
        }
        this.f37475a.getClass();
        return null;
    }

    @Override // t8.f
    public final void i() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return;
        }
        o9.getClass();
        this.f37475a.getClass();
        this.f37491r.open();
    }

    @Override // t8.f
    public final void k() {
        SmartDragLayout smartDragLayout = this.f37491r;
        if (smartDragLayout.getChildCount() == 0) {
            smartDragLayout.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) smartDragLayout, false));
        }
        smartDragLayout.setDuration(getAnimationDuration());
        this.f37475a.getClass();
        smartDragLayout.enableDrag(true);
        this.f37475a.getClass();
        this.f37475a.getClass();
        View popupImplView = getPopupImplView();
        this.f37475a.getClass();
        float f5 = 0;
        popupImplView.setTranslationX(f5);
        View popupImplView2 = getPopupImplView();
        this.f37475a.getClass();
        popupImplView2.setTranslationY(f5);
        smartDragLayout.dismissOnTouchOutside(((Boolean) this.f37475a.f8950e).booleanValue());
        this.f37475a.getClass();
        smartDragLayout.isThreeDrag(false);
        ViewGroup viewGroup = (ViewGroup) getPopupContentView();
        viewGroup.post(new w8.d(viewGroup, getMaxWidth(), getPopupWidth(), getMaxHeight(), getPopupHeight()));
        smartDragLayout.setOnCloseListener(new g(this));
        smartDragLayout.setOnClickListener(new I5.h(this, 6));
    }

    @Override // t8.f, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        O o9 = this.f37475a;
        if (o9 != null) {
            o9.getClass();
        }
        super.onDetachedFromWindow();
    }
}
