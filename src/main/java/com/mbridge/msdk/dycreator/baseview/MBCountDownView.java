package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.util.timer.a;
import com.mbridge.msdk.util.timer.b;

/* JADX INFO: loaded from: classes3.dex */
public class MBCountDownView extends MBTextView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f24592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MBCountDownView f24593g;

    public MBCountDownView(Context context) {
        super(context);
        this.f24593g = this;
    }

    public void initView(final String str, final String str2, int i7) {
        this.f24592f = new b().b(i7 * 1000).a(1000L).a(new a() { // from class: com.mbridge.msdk.dycreator.baseview.MBCountDownView.1
            @Override // com.mbridge.msdk.util.timer.a
            public void onFinish() {
                MBCountDownView.this.f24592f.a();
                SplashResData splashResData = new SplashResData();
                splashResData.seteAction(EAction.CLOSE);
                EventBus.getDefault().post(splashResData);
            }

            @Override // com.mbridge.msdk.util.timer.a
            public void onTick(long j) {
                if (str2.startsWith("zh")) {
                    MBCountDownView.this.f24593g.setText((j / 1000) + t.f21490g + str);
                    return;
                }
                MBCountDownView.this.f24593g.setText(MBCountDownView.this.f24593g + " " + (j / 1000) + t.f21490g);
            }
        });
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f24592f;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f24592f;
        if (bVar != null) {
            bVar.a();
        }
    }

    public MBCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24593g = this;
    }

    public MBCountDownView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24593g = this;
    }
}
