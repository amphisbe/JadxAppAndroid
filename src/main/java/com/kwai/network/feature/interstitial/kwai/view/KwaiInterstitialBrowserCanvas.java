package com.kwai.network.feature.interstitial.kwai.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.xm;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/kwai/network/feature/interstitial/kwai/view/KwaiInterstitialBrowserCanvas;", "Landroid/widget/RelativeLayout;", "Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getCanvas", "()Landroid/widget/RelativeLayout;", "", "getCanvasWidth", "()I", "getCanvasHeight", "interstitial_release"}, k = 1, mv = {1, 4, 1})
public final class KwaiInterstitialBrowserCanvas extends RelativeLayout implements xm {
    public KwaiInterstitialBrowserCanvas(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.kwai.network.a.xm
    public RelativeLayout getCanvas() {
        return this;
    }

    @Override // com.kwai.network.a.xm
    public int getCanvasHeight() {
        return C3139f.c(getContext());
    }

    @Override // com.kwai.network.a.xm
    public int getCanvasWidth() {
        return C3139f.d(getContext());
    }
}
