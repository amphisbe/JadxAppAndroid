package I5;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import g0.AbstractC3497d;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import z.AbstractC4735c;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC3497d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC4735c f4036b;

    public /* synthetic */ c(AbstractC4735c abstractC4735c, int i7) {
        this.f4035a = i7;
        this.f4036b = abstractC4735c;
    }

    @Override // g0.AbstractC3497d
    public final int clampViewPositionHorizontal(View view, int i7, int i9) {
        switch (this.f4035a) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4036b;
                return android.support.v4.media.session.a.j(i7, sideSheetBehavior.f20296a.z(), sideSheetBehavior.f20296a.y());
        }
    }

    @Override // g0.AbstractC3497d
    public final int clampViewPositionVertical(View view, int i7, int i9) {
        switch (this.f4035a) {
            case 0:
                return android.support.v4.media.session.a.j(i7, ((BottomSheetBehavior) this.f4036b).D(), getViewVerticalDragRange(view));
            default:
                return view.getTop();
        }
    }

    @Override // g0.AbstractC3497d
    public int getViewHorizontalDragRange(View view) {
        switch (this.f4035a) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4036b;
                return sideSheetBehavior.f20305l + sideSheetBehavior.f20308o;
            default:
                return super.getViewHorizontalDragRange(view);
        }
    }

    @Override // g0.AbstractC3497d
    public int getViewVerticalDragRange(View view) {
        switch (this.f4035a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f4036b;
                return bottomSheetBehavior.f20102I ? bottomSheetBehavior.f20113T : bottomSheetBehavior.f20101G;
            default:
                return super.getViewVerticalDragRange(view);
        }
    }

    @Override // g0.AbstractC3497d
    public final void onViewDragStateChanged(int i7) {
        switch (this.f4035a) {
            case 0:
                if (i7 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f4036b;
                    if (bottomSheetBehavior.f20104K) {
                        bottomSheetBehavior.J(1);
                    }
                }
                break;
            default:
                if (i7 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4036b;
                    if (sideSheetBehavior.f20302g) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
        }
    }

    @Override // g0.AbstractC3497d
    public final void onViewPositionChanged(View view, int i7, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f4035a) {
            case 0:
                ((BottomSheetBehavior) this.f4036b).z(i9);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4036b;
                WeakReference weakReference = sideSheetBehavior.f20310q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f20296a.S(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f20315v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f20296a.h(i7);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw com.mbridge.msdk.video.bt.component.e.e(it);
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    @Override // g0.AbstractC3497d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewReleased(android.view.View r6, float r7, float r8) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I5.c.onViewReleased(android.view.View, float, float):void");
    }

    @Override // g0.AbstractC3497d
    public final boolean tryCaptureView(View view, int i7) {
        WeakReference weakReference;
        switch (this.f4035a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f4036b;
                int i9 = bottomSheetBehavior.f20105L;
                if (i9 != 1 && !bottomSheetBehavior.f20123b0) {
                    if (i9 == 3 && bottomSheetBehavior.f20119Z == i7) {
                        WeakReference weakReference2 = bottomSheetBehavior.f20115V;
                        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
                        if (view2 != null && view2.canScrollVertically(-1)) {
                        }
                    }
                    System.currentTimeMillis();
                    WeakReference weakReference3 = bottomSheetBehavior.f20114U;
                    if (weakReference3 != null && weakReference3.get() == view) {
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4036b;
                if (sideSheetBehavior.f20303h != 1 && (weakReference = sideSheetBehavior.f20309p) != null && weakReference.get() == view) {
                }
                break;
        }
        return true;
    }
}
