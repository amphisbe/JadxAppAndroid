package K8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.drake.brv.PageRefreshLayout;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f4742c;

    public /* synthetic */ a(h hVar, boolean z3, int i7) {
        this.f4740a = i7;
        this.f4742c = hVar;
        this.f4741b = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4740a) {
            case 0:
                if (animator == null || animator.getDuration() != 0) {
                    this.f4742c.setStateDirectLoading(this.f4741b);
                }
                break;
            default:
                if (animator == null || animator.getDuration() != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    h hVar = this.f4742c;
                    hVar.f4777C0 = jCurrentTimeMillis;
                    hVar.v(M8.b.Refreshing);
                    PageRefreshLayout pageRefreshLayout = hVar.f4808b0;
                    if (pageRefreshLayout == null) {
                        hVar.p(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, true, Boolean.FALSE);
                    } else if (this.f4741b) {
                        pageRefreshLayout.E(hVar);
                    }
                    Object obj = hVar.f4843u0;
                    if (obj != null) {
                        float f5 = hVar.f4833p0;
                        if (f5 < 10.0f) {
                            f5 *= hVar.f4823j0;
                        }
                        ((P8.a) obj).g(hVar, hVar.f4823j0, (int) f5);
                    }
                }
                break;
        }
    }
}
