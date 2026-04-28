package net.lucode.hackware.magicindicator;

import Jb.a;
import Lb.b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public class MagicIndicator extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f35220a;

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public a getNavigator() {
        return this.f35220a;
    }

    public void setNavigator(a aVar) {
        a aVar2 = this.f35220a;
        if (aVar2 == aVar) {
            return;
        }
        if (aVar2 != null) {
            aVar2.getClass();
        }
        this.f35220a = aVar;
        removeAllViews();
        if (this.f35220a instanceof View) {
            addView((View) this.f35220a, new FrameLayout.LayoutParams(-1, -1));
            ((b) this.f35220a).a();
        }
    }
}
