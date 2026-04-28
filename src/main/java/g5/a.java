package G5;

import K8.d;
import K8.h;
import L1.f;
import T5.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.transition.x;
import com.drake.brv.PageRefreshLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import d6.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3251b;

    public /* synthetic */ a(Object obj, int i7) {
        this.f3250a = i7;
        this.f3251b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f3250a) {
            case 10:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f3251b;
                actionBarOverlayLayout.f9282w = null;
                actionBarOverlayLayout.k = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        M8.b bVar;
        M8.b bVar2;
        switch (this.f3250a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f3251b).f20086h = null;
                break;
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3251b;
                bottomSheetBehavior.J(5);
                WeakReference weakReference = bottomSheetBehavior.f20114U;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.f20114U.get()).requestLayout();
                    break;
                }
                break;
            case 2:
                if (animator == null || animator.getDuration() != 0) {
                    h hVar = (h) this.f3251b;
                    hVar.f4792K0 = null;
                    if (hVar.f4807b != 0 || (bVar = hVar.f4773A0) == (bVar2 = M8.b.None) || bVar.f5805e || bVar.f5804d) {
                        M8.b bVar3 = hVar.f4773A0;
                        if (bVar3 != hVar.f4775B0) {
                            hVar.setViceState(bVar3);
                        }
                    } else {
                        hVar.v(bVar2);
                    }
                }
                break;
            case 3:
                if (animator == null || animator.getDuration() != 0) {
                    J.a aVar = (J.a) this.f3251b;
                    K8.c cVar = (K8.c) aVar.f4162c;
                    PageRefreshLayout pageRefreshLayout = cVar.f4752e;
                    pageRefreshLayout.f4785G0 = false;
                    if (cVar.f4750c) {
                        pageRefreshLayout.H(true);
                    }
                    PageRefreshLayout pageRefreshLayout2 = ((K8.c) aVar.f4162c).f4752e;
                    if (pageRefreshLayout2.f4773A0 == M8.b.LoadFinish) {
                        pageRefreshLayout2.v(M8.b.None);
                    }
                }
                break;
            case 4:
                if (animator == null || animator.getDuration() != 0) {
                    d dVar = (d) this.f3251b;
                    PageRefreshLayout pageRefreshLayout3 = dVar.f4755c;
                    pageRefreshLayout3.f4792K0 = null;
                    if (pageRefreshLayout3.f4843u0 != null) {
                        M8.b bVar4 = pageRefreshLayout3.f4773A0;
                        M8.b bVar5 = M8.b.ReleaseToRefresh;
                        if (bVar4 != bVar5) {
                            pageRefreshLayout3.f4853z0.G(bVar5);
                        }
                        dVar.f4755c.setStateRefreshing(true);
                    } else {
                        pageRefreshLayout3.f4853z0.G(M8.b.None);
                    }
                }
                break;
            case 5:
                f fVar = (f) this.f3251b;
                ArrayList arrayList = new ArrayList(fVar.f5249f);
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((U5.c) arrayList.get(i7)).a(fVar);
                }
                break;
            case 6:
                g gVar = (g) this.f3251b;
                gVar.f7582b.setTranslationY(0.0f);
                gVar.b(0.0f);
                break;
            case 7:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3251b;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.f20309p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.f20309p.get()).requestLayout();
                    break;
                }
                break;
            case 8:
                ((x) this.f3251b).end();
                animator.removeListener(this);
                break;
            case 9:
                i iVar = (i) this.f3251b;
                iVar.q();
                iVar.f31073r.start();
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f3251b;
                actionBarOverlayLayout.f9282w = null;
                actionBarOverlayLayout.k = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f3250a) {
            case 5:
                f fVar = (f) this.f3251b;
                ArrayList arrayList = new ArrayList(fVar.f5249f);
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((U5.c) arrayList.get(i7)).b(fVar);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
