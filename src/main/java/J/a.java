package J;

import R1.q;
import android.animation.ValueAnimator;
import androidx.work.impl.foreground.SystemForegroundService;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.modules.hd.HdActivity;
import com.google.android.material.datepicker.l;
import java.util.ArrayList;
import java.util.List;
import m.AbstractC3879d;
import n4.C4019d;
import p0.AbstractC4177f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4162c;

    public /* synthetic */ a(int i7, int i9, Object obj) {
        this.f4160a = i9;
        this.f4162c = obj;
        this.f4161b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R8.a aVarE;
        ValueAnimator valueAnimatorH;
        int i7 = 0;
        Object obj = this.f4162c;
        switch (this.f4160a) {
            case 0:
                D.b bVar = (D.b) ((q) obj).f6940b;
                if (bVar != null) {
                    bVar.g(this.f4161b);
                }
                break;
            case 1:
                K8.c cVar = (K8.c) obj;
                PageRefreshLayout pageRefreshLayout = cVar.f4752e;
                if (!pageRefreshLayout.f4795N || this.f4161b >= 0) {
                    aVarE = null;
                } else {
                    aVarE = pageRefreshLayout.f4847w0.e(pageRefreshLayout.f4807b);
                    if (aVarE != null) {
                        aVarE.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                G5.a aVar = new G5.a(this, 3);
                PageRefreshLayout pageRefreshLayout2 = cVar.f4752e;
                int i9 = pageRefreshLayout2.f4807b;
                if (i9 > 0) {
                    valueAnimatorH = pageRefreshLayout2.f4853z0.h(0);
                } else {
                    if (aVarE != null || i9 == 0) {
                        ValueAnimator valueAnimator = pageRefreshLayout2.f4792K0;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            pageRefreshLayout2.f4792K0.cancel();
                            pageRefreshLayout2.f4792K0 = null;
                        }
                        pageRefreshLayout2.f4853z0.C(0, false);
                        pageRefreshLayout2.f4853z0.G(M8.b.None);
                    } else if (cVar.f4750c && pageRefreshLayout2.H) {
                        int i10 = -pageRefreshLayout2.l0;
                        if (i9 >= i10) {
                            pageRefreshLayout2.v(M8.b.None);
                        } else {
                            valueAnimatorH = pageRefreshLayout2.f4853z0.h(i10);
                        }
                    } else {
                        valueAnimatorH = pageRefreshLayout2.f4853z0.h(0);
                    }
                    valueAnimatorH = null;
                }
                if (valueAnimatorH == null) {
                    aVar.onAnimationEnd(null);
                } else {
                    valueAnimatorH.addListener(aVar);
                }
                break;
            case 2:
                ((SystemForegroundService) obj).f10410d.cancel(this.f4161b);
                break;
            case 3:
                ((l) obj).f20226L.smoothScrollToPosition(this.f4161b);
                break;
            case 4:
                int i11 = this.f4161b;
                C4019d c4019d = HdActivity.f19303w;
                HdActivity hdActivity = (HdActivity) obj;
                if (i11 < hdActivity.u() || hdActivity.f19313n < hdActivity.t()) {
                    int i12 = this.f4161b;
                    int i13 = hdActivity.f19317r;
                    if (i12 >= i13) {
                        int i14 = hdActivity.f19315p;
                        if (hdActivity.f19313n > i12 / i14) {
                            int i15 = i13 + i14;
                            hdActivity.f19317r = i15;
                            if (i15 >= hdActivity.u() - hdActivity.f19316q) {
                                hdActivity.f19317r = hdActivity.u();
                            }
                            int i16 = this.f4161b + 1;
                            this.f4161b = i16;
                            hdActivity.f19312m = i16;
                        }
                    } else {
                        int i17 = i12 + 1;
                        this.f4161b = i17;
                        hdActivity.f19312m = i17;
                    }
                } else {
                    hdActivity.j = true;
                    this.f4161b = 0;
                    hdActivity.x();
                }
                y2.g.a(AbstractC3879d.k(this.f4161b, "hdActivity CountTime "));
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                if (this.f4161b == 1) {
                    while (i7 < size) {
                        ((AbstractC4177f) arrayList.get(i7)).a();
                        i7++;
                    }
                } else {
                    while (i7 < size) {
                        ((AbstractC4177f) arrayList.get(i7)).getClass();
                        i7++;
                    }
                }
                break;
        }
    }

    public a(HdActivity hdActivity) {
        this.f4160a = 4;
        this.f4162c = hdActivity;
    }

    public a(List list, int i7, Throwable th) {
        this.f4160a = 5;
        L.f.d(list, "initCallbacks cannot be null");
        this.f4162c = new ArrayList(list);
        this.f4161b = i7;
    }
}
