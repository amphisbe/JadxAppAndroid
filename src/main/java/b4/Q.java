package b4;

import android.view.View;
import android.widget.FrameLayout;
import androidx.view.MutableLiveData;
import com.example.shortsky.model.VideoRewardModel;
import com.hjq.shape.view.ShapeTextView;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import com.yy.mobile.rollingtextview.RollingTextView;
import h0.AbstractC3574m;
import kotlin.jvm.internal.Intrinsics;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes2.dex */
public final class Q extends P {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FrameLayout f10923w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f10924x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10925y;

    /* JADX WARN: Illegal instructions before constructor call */
    public Q(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, null);
        super(view, (PAGView) objArrF[4], (CircularProgressBar) objArrF[2], (ShapeTextView) objArrF[5], (RollingTextView) objArrF[3]);
        this.f10925y = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10923w = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrF[1];
        this.f10924x = frameLayout2;
        frameLayout2.setTag(null);
        this.f10905r.setTag(null);
        this.f10906s.setTag(null);
        this.f10907t.setTag(null);
        this.f10908u.setTag(null);
        v(view);
        synchronized (this) {
            this.f10925y = 4L;
        }
        i();
    }

    @Override // b4.P
    public final void B(VideoRewardModel videoRewardModel) {
        A(0, videoRewardModel);
        this.f10909v = videoRewardModel;
        synchronized (this) {
            this.f10925y |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        boolean zR;
        boolean showReceiveBtn;
        boolean zIsShow;
        String coinsStr;
        synchronized (this) {
            j = this.f10925y;
            this.f10925y = 0L;
        }
        VideoRewardModel videoRewardModel = this.f10909v;
        long j9 = 7 & j;
        String text = null;
        float progress = 0.0f;
        if (j9 != 0) {
            if ((j & 5) == 0 || videoRewardModel == null) {
                coinsStr = null;
                showReceiveBtn = false;
                zIsShow = false;
            } else {
                progress = videoRewardModel.getProgress();
                showReceiveBtn = videoRewardModel.getShowReceiveBtn();
                zIsShow = videoRewardModel.isShow();
                coinsStr = videoRewardModel.getCoinsStr();
            }
            MutableLiveData<Boolean> playAnimation = videoRewardModel != null ? videoRewardModel.getPlayAnimation() : null;
            z(1, playAnimation);
            zR = AbstractC3574m.r(playAnimation != null ? playAnimation.getValue() : null);
            text = coinsStr;
        } else {
            zR = false;
            showReceiveBtn = false;
            zIsShow = false;
        }
        if ((5 & j) != 0) {
            com.facebook.appevents.i.z(this.f10924x, zIsShow);
            CircularProgressBar progressBar = this.f10906s;
            Intrinsics.checkNotNullParameter(progressBar, "progressBar");
            progressBar.setProgress(progress);
            com.facebook.appevents.i.z(this.f10907t, showReceiveBtn);
            RollingTextView textView = this.f10908u;
            Intrinsics.checkNotNullParameter(textView, "textView");
            Intrinsics.checkNotNullParameter(text, "text");
            if (fc.a.u(textView, 450L)) {
                textView.setText(text);
            }
        }
        if (j9 != 0) {
            PAGView pagView = this.f10905r;
            Intrinsics.checkNotNullParameter(pagView, "pagView");
            if (!pagView.isPlaying() && zR) {
                pagView.play();
            }
        }
        if ((j & 4) != 0) {
            android.support.v4.media.session.a.L(this.f10905r, "pag/coins_rewards_78x58.pag", false, 2);
            com.bumptech.glide.e.H(this.f10907t);
            com.bumptech.glide.e.I(this.f10907t, "button_claim");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10925y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 == 0) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10925y |= 1;
            }
            return true;
        }
        if (i7 != 1) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10925y |= 2;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        B((VideoRewardModel) obj);
        return true;
    }
}
