package com.example.shortsky.modules.drama.custom;

import E4.C0404b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.common.language.e;
import com.example.shortsky.model.VideoModel;
import com.formal.shortsky.R;
import com.hjq.toast.Toaster;
import com.kuaishou.weapon.p0.bo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import mb.u;
import n.C3961e0;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomCollectView;", "Ln/e0;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$IControlView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/example/shortsky/model/VideoModel;", "model", "LJ9/A;", "setModel", "(Lcom/example/shortsky/model/VideoModel;)V", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "getControlViewType", "()Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", bo.f21131g, "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "p1", "p2", "bindItemData", "(Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)V", "Landroid/graphics/drawable/Drawable;", "collectDrawable", "Landroid/graphics/drawable/Drawable;", "collectedDrawable", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;", NotificationCompat.CATEGORY_STATUS, "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlStatus;", "mModel", "Lcom/example/shortsky/model/VideoModel;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"UseCompatLoadingForDrawables"})
@SourceDebugExtension({"SMAP\nCustomCollectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomCollectView.kt\ncom/example/shortsky/modules/drama/custom/CustomCollectView\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n*L\n1#1,108:1\n13#2,6:109\n13#2,6:115\n*S KotlinDebug\n*F\n+ 1 CustomCollectView.kt\ncom/example/shortsky/modules/drama/custom/CustomCollectView\n*L\n42#1:109,6\n43#1:115,6\n*E\n"})
public final class CustomCollectView extends C3961e0 implements PSSDK.IControlView {
    private final Drawable collectDrawable;
    private final Drawable collectedDrawable;
    private VideoModel mModel;
    private PSSDK.ControlStatus status;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomCollectView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(CustomCollectView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoModel videoModel = this$0.mModel;
        if (videoModel != null) {
            PSSDK.ControlStatus controlStatus = this$0.status;
            PSSDK.ControlStatus controlStatus2 = PSSDK.ControlStatus.Normal;
            if (controlStatus == controlStatus2) {
                videoModel.saveToCollect(true);
                Toaster.show((CharSequence) e.a("list_add_tips"));
                C0404b.o(this$0, 1.3f, 300L, 1, 16);
                controlStatus2 = PSSDK.ControlStatus.Selected;
            } else {
                videoModel.saveToCollect(false);
                Toaster.show((CharSequence) e.a("list_remove_tips"));
            }
            this$0.status = controlStatus2;
            this$0.setModel(videoModel);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public void bindItemData(ShortPlayFragment p02, ShortPlay p12, int p22) {
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public PSSDK.ControlViewType getControlViewType() {
        return PSSDK.ControlViewType.CUSTOM;
    }

    public final void setModel(VideoModel model) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        this.mModel = model;
        ShortPlay shortPlay = model.getShortPlay();
        int i7 = shortPlay != null ? shortPlay.totalCollectCount : 0;
        VideoModel videoModel = this.mModel;
        Intrinsics.checkNotNull(videoModel);
        long collectNum = videoModel.getCollectNum() + ((long) i7);
        boolean zIsCollected = videoModel.isCollected();
        this.status = zIsCollected ? PSSDK.ControlStatus.Selected : PSSDK.ControlStatus.Normal;
        setCompoundDrawables(null, zIsCollected ? this.collectedDrawable : this.collectDrawable, null, null);
        if (collectNum >= 1000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            strValueOf = u.a0(N.m("%.1fk", "format(...)", 1, new Object[]{Double.valueOf(collectNum / 1000.0d)}), ".0k", "k");
        } else {
            strValueOf = String.valueOf(collectNum);
        }
        setText(strValueOf);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomCollectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomCollectView(Context context, AttributeSet attributeSet, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCollectView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        this.status = PSSDK.ControlStatus.Normal;
        setGravity(1);
        Drawable drawable = getResources().getDrawable(R.drawable.video_icon_collect_default);
        this.collectDrawable = drawable;
        Drawable drawable2 = getResources().getDrawable(R.drawable.video_icon_collect_current);
        this.collectedDrawable = drawable2;
        float f5 = 30;
        drawable.setBounds(0, 0, AbstractC4667b.p(f5), AbstractC4667b.p(f5));
        drawable2.setBounds(0, 0, AbstractC4667b.p(f5), AbstractC4667b.p(f5));
        setTextColor(-1);
        setTextSize(14.0f);
        setShadowLayer(3.0f, 0.0f, 1.0f, Color.parseColor("#26000000"));
        setCompoundDrawablePadding(5);
        setOnClickListener(new B4.e(this, 10));
    }
}
