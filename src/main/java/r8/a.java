package R8;

import F0.C0455b;
import K8.h;
import M.InterfaceC0586t;
import M.InterfaceC0590x;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.formal.shortsky.R;
import com.google.android.material.appbar.AppBarLayout;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f7067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f7068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f7069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f7070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f7071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7072f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7073g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7074h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0455b f7075i = new C0455b(2);

    public a(View view) {
        this.f7069c = view;
        this.f7068b = view;
        this.f7067a = view;
    }

    public static View c(View view, PointF pointF, View view2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (Q8.b.f(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && Q8.b.d(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewC = c(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewC;
                }
            }
        }
        return view2;
    }

    public final boolean a() {
        return this.f7074h && this.f7075i.b(this.f7067a);
    }

    public final boolean b() {
        return this.f7073g && this.f7075i.c(this.f7067a);
    }

    public final void d(int i7, int i9, int i10) {
        boolean z3;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z7 = true;
        View view = this.f7068b;
        if (i9 == -1 || (viewFindViewById2 = view.findViewById(i9)) == null) {
            z3 = false;
        } else if (i7 > 0) {
            viewFindViewById2.setTranslationY(i7);
            z3 = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z3 = false;
        }
        if (i10 == -1 || (viewFindViewById = view.findViewById(i10)) == null) {
            z7 = z3;
        } else if (i7 < 0) {
            viewFindViewById.setTranslationY(i7);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z7 = z3;
        }
        if (z7) {
            view.setTranslationY(0.0f);
        } else {
            view.setTranslationY(i7);
        }
        View view2 = this.f7070d;
        if (view2 != null) {
            view2.setTranslationY(Math.max(0, i7));
        }
        View view3 = this.f7071e;
        if (view3 != null) {
            view3.setTranslationY(Math.min(0, i7));
        }
    }

    public final a e(int i7) {
        View view = this.f7069c;
        if (view == null || i7 == 0) {
            return null;
        }
        if ((i7 >= 0 || !view.canScrollVertically(1)) && (i7 <= 0 || !this.f7069c.canScrollVertically(-1))) {
            return null;
        }
        this.f7072f = i7;
        return this;
    }

    public final void f(V6.c cVar, View view, View view2) {
        View view3 = this.f7067a;
        boolean zIsInEditMode = view3.isInEditMode();
        View view4 = null;
        while (true) {
            if (view4 != null && (!(view4 instanceof InterfaceC0590x) || (view4 instanceof InterfaceC0586t))) {
                break;
            }
            boolean z3 = view4 == null;
            LinkedList linkedList = new LinkedList();
            linkedList.add(view3);
            View view5 = null;
            while (linkedList.size() > 0 && view5 == null) {
                View view6 = (View) linkedList.poll();
                if (view6 != null) {
                    if ((z3 || view6 != view3) && Q8.b.d(view6)) {
                        view5 = view6;
                    } else if (view6 instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view6;
                        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                            linkedList.add(viewGroup.getChildAt(i7));
                        }
                    }
                }
            }
            if (view5 != null) {
                view3 = view5;
            }
            if (view3 == view4) {
                break;
            }
            if (!zIsInEditMode) {
                try {
                    if (view3 instanceof CoordinatorLayout) {
                        ((h) cVar.f7952b).setNestedScrollingEnabled(false);
                        ViewGroup viewGroup2 = (ViewGroup) view3;
                        for (int childCount = viewGroup2.getChildCount() - 1; childCount >= 0; childCount--) {
                            View childAt = viewGroup2.getChildAt(childCount);
                            if (childAt instanceof AppBarLayout) {
                                ((AppBarLayout) childAt).a(new Q8.a(this));
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            view4 = view3;
        }
        if (view4 != null) {
            this.f7069c = view4;
        }
        if (view == null && view2 == null) {
            return;
        }
        this.f7070d = view;
        this.f7071e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f7067a.getContext());
        int iIndexOfChild = ((h) cVar.f7952b).getLayout().indexOfChild(this.f7067a);
        h hVar = (h) cVar.f7952b;
        hVar.getLayout().removeView(this.f7067a);
        frameLayout.addView(this.f7067a, 0, new ViewGroup.LayoutParams(-1, -1));
        hVar.getLayout().addView(frameLayout, iIndexOfChild, this.f7067a.getLayoutParams());
        this.f7067a = frameLayout;
        if (view != null) {
            view.setTag(R.id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup3 = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup3.indexOfChild(view);
            viewGroup3.removeView(view);
            layoutParams.height = Q8.b.g(view);
            viewGroup3.addView(new Space(this.f7067a.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(R.id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup4.indexOfChild(view2);
            viewGroup4.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = Q8.b.g(view2);
            viewGroup4.addView(new Space(this.f7067a.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f7072f) * this.f7069c.getScaleY();
            View view = this.f7069c;
            if (view instanceof AbsListView) {
                float f5 = Q8.b.f6751a;
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f7072f = iIntValue;
    }
}
