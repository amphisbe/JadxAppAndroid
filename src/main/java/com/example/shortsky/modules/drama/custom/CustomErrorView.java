package com.example.shortsky.modules.drama.custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import b4.V2;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.common.language.e;
import com.formal.shortsky.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ss.texturerender.TextureRenderKeys;
import h0.AbstractC3565d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomErrorView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$IControlView;", "Landroid/content/Context;", "context", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Landroid/view/View$OnClickListener;)V", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "getControlViewType", "()Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", "shortPlayFragment", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "shortPlay", "", TextureRenderKeys.KEY_IS_INDEX, "LJ9/A;", "bindItemData", "(Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomErrorView extends FrameLayout implements PSSDK.IControlView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomErrorView(Context context, View.OnClickListener onClickListener) {
        super(context);
        Intrinsics.checkNotNull(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i7 = V2.f11021u;
        V2 v22 = (V2) AbstractC3565d.c(layoutInflaterFrom, R.layout.state_page_error, null, false);
        Intrinsics.checkNotNullExpressionValue(v22, "inflate(...)");
        v22.f11023s.setOnClickListener(onClickListener);
        v22.f11022r.setText(e.a("default_network"));
        v22.f11023s.setText(e.a("default_refresh"));
        addView(v22.f11024t);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public void bindItemData(ShortPlayFragment shortPlayFragment, ShortPlay shortPlay, int index) {
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public PSSDK.ControlViewType getControlViewType() {
        return PSSDK.ControlViewType.ERROR_PAGE;
    }
}
