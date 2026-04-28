package com.example.shortsky.modules.drama.custom;

import E4.C0404b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.formal.shortsky.R;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.C3961e0;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006#"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomLikeView;", "Ln/e0;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$IControlStatusView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "shortPlay", "", TextureRenderKeys.KEY_IS_INDEX, "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;", NotificationCompat.CATEGORY_STATUS, "Lcom/bytedance/sdk/shortplay/api/PSSDK$StatusExtraInfo;", "extraInfo", "LJ9/A;", "setCurrentStatus", "(Lcom/bytedance/sdk/shortplay/api/ShortPlay;ILcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;Lcom/bytedance/sdk/shortplay/api/PSSDK$StatusExtraInfo;)V", "getCurrentStatus", "(Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;", "currentStatus", "onClicked", "(Lcom/bytedance/sdk/shortplay/api/ShortPlay;ILcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;)Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "getControlViewType", "()Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", "shortPlayFragment", "bindItemData", "(Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)V", "Landroid/graphics/drawable/Drawable;", "likeDrawable", "Landroid/graphics/drawable/Drawable;", "likedDrawable", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomLikeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomLikeView.kt\ncom/example/shortsky/modules/drama/custom/CustomLikeView\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n*L\n1#1,87:1\n13#2,6:88\n13#2,6:94\n*S KotlinDebug\n*F\n+ 1 CustomLikeView.kt\ncom/example/shortsky/modules/drama/custom/CustomLikeView\n*L\n33#1:88,6\n34#1:94,6\n*E\n"})
public final class CustomLikeView extends C3961e0 implements PSSDK.IControlStatusView {
    private final Drawable likeDrawable;
    private final Drawable likedDrawable;
    private PSSDK.ControlStatus status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public CustomLikeView(Context context) {
        super(context, null);
        Intrinsics.checkNotNull(context);
        this.status = PSSDK.ControlStatus.Normal;
        setGravity(1);
        Drawable drawable = getResources().getDrawable(R.drawable.video_icon_like_default);
        this.likeDrawable = drawable;
        Drawable drawable2 = getResources().getDrawable(R.drawable.video_icon_like_current);
        this.likedDrawable = drawable2;
        float f5 = 25;
        drawable.setBounds(0, 0, AbstractC4667b.p(f5), AbstractC4667b.p(f5));
        drawable2.setBounds(0, 0, AbstractC4667b.p(f5), AbstractC4667b.p(f5));
        setTextColor(-1);
        setTypeface(null, 1);
        setTextSize(12.0f);
        setCompoundDrawablePadding(5);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public void bindItemData(ShortPlayFragment shortPlayFragment, ShortPlay shortPlay, int index) {
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public PSSDK.ControlViewType getControlViewType() {
        return PSSDK.ControlViewType.Like;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlStatusView
    public PSSDK.ControlStatus getCurrentStatus(ShortPlay shortPlay, int index) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        return this.status;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlStatusView
    public PSSDK.ControlStatus onClicked(ShortPlay shortPlay, int index, PSSDK.ControlStatus currentStatus) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
        PSSDK.ControlStatus controlStatus = PSSDK.ControlStatus.Normal;
        if (currentStatus == controlStatus) {
            C0404b.o(this, 1.3f, 300L, 1, 16);
        }
        return currentStatus == controlStatus ? PSSDK.ControlStatus.Selected : controlStatus;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlStatusView
    @SuppressLint({"SetTextI18n"})
    public void setCurrentStatus(ShortPlay shortPlay, int index, PSSDK.ControlStatus status, PSSDK.StatusExtraInfo extraInfo) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.status = status;
        setCompoundDrawables(null, status == PSSDK.ControlStatus.Normal ? this.likeDrawable : this.likedDrawable, null, null);
        int i7 = extraInfo.totalLikeCount;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i7);
        setText(sb2.toString());
    }
}
