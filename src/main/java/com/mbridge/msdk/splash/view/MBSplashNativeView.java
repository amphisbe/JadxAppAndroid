package com.mbridge.msdk.splash.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.splash.common.c;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashNativeView extends BaseMBSplashNativeView {

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBSplashNativeView.this.a(0);
        }
    }

    public class b extends com.mbridge.msdk.shake.b {
        public b(int i7, int i9) {
            super(i7, i9);
        }

        @Override // com.mbridge.msdk.shake.b
        public void a() {
            MBSplashNativeView mBSplashNativeView = MBSplashNativeView.this;
            if (mBSplashNativeView.f27903J || mBSplashNativeView.f27902I) {
                return;
            }
            mBSplashNativeView.a(4);
            com.mbridge.msdk.shake.a.a().b(this);
        }
    }

    public MBSplashNativeView(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.splash.view.BaseMBSplashNativeView
    public void b() {
        if (this.f27934x == 1) {
            MBShakeView mBShakeView = new MBShakeView(getContext());
            this.f27908O = mBShakeView;
            mBShakeView.initView(this.f27907N.getAdCall());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f27908O.setLayoutParams(layoutParams);
            addView(this.f27908O);
            this.f27928r.setVisibility(4);
            this.f27928r.setEnabled(false);
            a1.a(this.f27908O, this.f27907N.getLocalRequestId(), this.f27907N.getLocalAllowTrackClick());
            this.f27908O.setOnClickListener(new a());
            this.f27912S = new b(this.f27935y, this.f27936z * 1000);
        }
    }

    @Override // com.mbridge.msdk.splash.view.BaseMBSplashNativeView
    public void e() {
        this.f27923m.setVisibility(8);
    }

    public MBSplashNativeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBSplashNativeView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }

    public MBSplashNativeView(Context context, MBSplashView mBSplashView, c cVar) {
        super(context, mBSplashView, cVar);
    }
}
