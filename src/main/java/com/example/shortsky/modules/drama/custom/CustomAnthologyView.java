package com.example.shortsky.modules.drama.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.common.language.e;
import com.formal.shortsky.R;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.C3961e0;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomAnthologyView;", "Ln/e0;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$IControlView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "getControlViewType", "()Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", "shortPlayFragment", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "shortPlay", TextureRenderKeys.KEY_IS_INDEX, "LJ9/A;", "bindItemData", "(Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"UseCompatLoadingForDrawables"})
@SourceDebugExtension({"SMAP\nCustomAnthologyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAnthologyView.kt\ncom/example/shortsky/modules/drama/custom/CustomAnthologyView\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n*L\n1#1,55:1\n13#2,6:56\n13#2,6:62\n*S KotlinDebug\n*F\n+ 1 CustomAnthologyView.kt\ncom/example/shortsky/modules/drama/custom/CustomAnthologyView\n*L\n32#1:56,6\n41#1:62,6\n*E\n"})
public final class CustomAnthologyView extends C3961e0 implements PSSDK.IControlView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomAnthologyView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public void bindItemData(ShortPlayFragment shortPlayFragment, ShortPlay shortPlay, int index) {
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public PSSDK.ControlViewType getControlViewType() {
        return PSSDK.ControlViewType.Share;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomAnthologyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomAnthologyView(Context context, AttributeSet attributeSet, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomAnthologyView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(1);
        Drawable drawable = getResources().getDrawable(R.drawable.video_icon_list);
        float f5 = 30;
        drawable.setBounds(0, 0, AbstractC4667b.p(f5), AbstractC4667b.p(f5));
        setTextColor(-1);
        setTypeface(null, 1);
        setTextSize(11.0f);
        setCompoundDrawablePadding(5);
        setCompoundDrawables(null, drawable, null, null);
        setText(e.a("content_episodes"));
        setGravity(17);
        setMaxWidth(AbstractC4667b.p(48));
    }
}
