package c4;

import b4.C0863a0;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1065m extends S3.d {
    @Override // S3.d
    public int getLayoutId() {
        return R.layout.dy_loading_dialog;
    }

    @Override // t8.f
    public final void o() {
        PSPlayLoadingView loadingView = ((C0863a0) getBinding()).f11103r;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        loadingView.setVisibility(0);
    }

    @Override // S3.d
    public final void t() {
        s(new W3.a(4));
    }
}
