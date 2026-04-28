package com.mbridge.msdk.video.dynview.widget;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.mbridge.msdk.video.dynview.moffer.b;
import com.mbridge.msdk.video.dynview.moffer.d;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f29506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AnimatorSet f29508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f29510e;

    public MBridgeRelativeLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSet animatorSet = this.f29508c;
        if (animatorSet != null) {
            try {
                animatorSet.start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d dVar;
        super.onDetachedFromWindow();
        if (!this.f29507b && (dVar = this.f29506a) != null) {
            this.f29507b = true;
            dVar.a();
        }
        AnimatorSet animatorSet = this.f29508c;
        if (animatorSet != null) {
            try {
                animatorSet.cancel();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i7) {
        b bVar;
        super.onVisibilityChanged(view, i7);
        if (!(view instanceof MBridgeRelativeLayout) || i7 != 0 || (bVar = this.f29510e) == null || this.f29509d) {
            return;
        }
        this.f29509d = true;
        bVar.a();
    }

    public void setAnimatorSet(AnimatorSet animatorSet) {
        this.f29508c = animatorSet;
    }

    public void setMoreOfferCacheReportCallBack(b bVar) {
        this.f29510e = bVar;
    }

    public void setMoreOfferShowFailedCallBack(d dVar) {
        this.f29506a = dVar;
    }

    public MBridgeRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBridgeRelativeLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
