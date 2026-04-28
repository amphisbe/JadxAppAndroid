package com.example.shortsky.modules.drama.custom;

import C4.i;
import E4.C0404b;
import E4.b0;
import J9.A;
import T3.B;
import W9.a;
import W9.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.view.Observer;
import b4.M1;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.Config;
import com.example.shortsky.common.language.e;
import com.example.shortsky.data.UserData;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.custom.CustomOverlayView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.litao.slider.NiftySlider;
import com.litao.slider.effect.AnimationEffect;
import com.ss.texturerender.TextureRenderKeys;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import h4.C3596a;
import h4.C3598c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import u0.C4480a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u00ad\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\b\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\b\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0013\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010)\u001a\u00020\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\t2\u0006\u0010(\u001a\u00020\f¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\t2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\fH\u0017¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\t2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f¢\u0006\u0004\b1\u00100J\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\t2\u0006\u00106\u001a\u000202H\u0016¢\u0006\u0004\b7\u00105J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\u000eH\u0017¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010,J\u0017\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010BJ\u001f\u0010D\u001a\u00020\t2\u0006\u0010(\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u00100J\u001f\u0010G\u001a\u00020\t2\u0006\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u000202H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\tH\u0014¢\u0006\u0004\bI\u0010<J\u000f\u0010J\u001a\u00020\tH\u0014¢\u0006\u0004\bJ\u0010<J\u000f\u0010K\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010<R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010L\u001a\u0004\bM\u0010NR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010O\u001a\u0004\bP\u0010QR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010O\u001a\u0004\bR\u0010QR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\r\u0010O\u001a\u0004\bS\u0010QR%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010O\u001a\u0004\bT\u0010QR%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\bU\u0010QR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010O\u001a\u0004\bV\u0010QR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010W\u001a\u0004\bX\u0010YR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010W\u001a\u0004\bZ\u0010YR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010W\u001a\u0004\b[\u0010YR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u0017\u0010W\u001a\u0004\b\\\u0010YR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010W\u001a\u0004\b]\u0010YR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010W\u001a\u0004\b^\u0010YR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u001a\u0010W\u001a\u0004\b_\u0010YR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u0010W\u001a\u0004\b`\u0010YR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00138\u0006¢\u0006\f\n\u0004\b\u001d\u0010W\u001a\u0004\ba\u0010YR#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010O\u001a\u0004\bb\u0010QR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\"\u0010f\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010B\"\u0004\bi\u0010AR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020k0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006n"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomOverlayView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$IControlView;", "Lcom/example/shortsky/modules/drama/custom/CustomOverlayChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/SparseArray;", "customOverlayChangeListenerSparseArray", "Lkotlin/Function1;", "LJ9/A;", "onClickSpeed", "onClickResolution", "", "onStopTrackingTouch", "Lcom/example/shortsky/model/UnlockModel;", "getUnlockModel", "Lcom/example/shortsky/model/VideoModel;", "getModel", "onClickUnlock", "Lkotlin/Function0;", "onClickUnlockNow", "onClickOldLockView", "onClickPlay", "onClickPause", "onClickVip", "onClickErrorView", "onClickAnthologyView", "onClickShareView", "", "getImmersiveMode", "changeImmersiveMode", "<init>", "(Landroid/content/Context;Landroid/util/SparseArray;LW9/l;LW9/l;LW9/l;LW9/l;LW9/l;LW9/l;LW9/a;LW9/a;LW9/a;LW9/a;LW9/a;LW9/a;LW9/a;LW9/a;LW9/a;LW9/l;)V", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "getControlViewType", "()Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", "shortPlayFragment", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "shortPlay", TextureRenderKeys.KEY_IS_INDEX, "bindItemData", "(Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)V", "onDestroyView", "(I)V", NotificationCompat.CATEGORY_PROGRESS, AppLovinMediationProvider.MAX, "onProgressChanged", "(II)V", "updateProgressText", "", "resolutionStr", "onResolutionChanged", "(Ljava/lang/String;)V", "speedStr", "onSpeedChanged", "unlockModel", "showLockView", "(Lcom/example/shortsky/model/UnlockModel;)V", "hideLockView", "()V", "playbackState", "onVideoPlayStateChanged", "isImmersive", "immersiveMode", "(Z)V", "()Z", "total", "updateTotalText", "isShow", "errorMsg", "showOrHideErrorView", "(ZLjava/lang/String;)V", "onAttachedToWindow", "onDetachedFromWindow", "updateVipState", "Landroid/util/SparseArray;", "getCustomOverlayChangeListenerSparseArray", "()Landroid/util/SparseArray;", "LW9/l;", "getOnClickSpeed", "()LW9/l;", "getOnClickResolution", "getOnStopTrackingTouch", "getGetUnlockModel", "getGetModel", "getOnClickUnlock", "LW9/a;", "getOnClickUnlockNow", "()LW9/a;", "getOnClickOldLockView", "getOnClickPlay", "getOnClickPause", "getOnClickVip", "getOnClickErrorView", "getOnClickAnthologyView", "getOnClickShareView", "getGetImmersiveMode", "getChangeImmersiveMode", "Lb4/M1;", "binding", "Lb4/M1;", "startDragging", "Z", "getStartDragging", "setStartDragging", "Landroidx/lifecycle/Observer;", "Lcom/example/shortsky/data/UserData;", "observer", "Landroidx/lifecycle/Observer;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nCustomOverlayView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomOverlayView.kt\ncom/example/shortsky/modules/drama/custom/CustomOverlayView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,296:1\n470#2:297\n13#3,6:298\n13#3,6:304\n13#3,6:310\n13#3,6:316\n13#3,6:322\n13#3,6:328\n13#3,6:334\n13#3,6:340\n13#3,6:346\n256#4,2:352\n298#4,2:354\n296#4:356\n256#4,2:357\n277#4,2:359\n256#4,2:361\n256#4,2:363\n254#4:365\n256#4,2:366\n*S KotlinDebug\n*F\n+ 1 CustomOverlayView.kt\ncom/example/shortsky/modules/drama/custom/CustomOverlayView\n*L\n108#1:297\n111#1:298,6\n112#1:304,6\n113#1:310,6\n114#1:316,6\n119#1:322,6\n120#1:328,6\n121#1:334,6\n122#1:340,6\n180#1:346,6\n240#1:352,2\n261#1:354,2\n265#1:356\n273#1:357,2\n282#1:359,2\n147#1:361,2\n153#1:363,2\n166#1:365\n171#1:366,2\n*E\n"})
public final class CustomOverlayView extends FrameLayout implements PSSDK.IControlView, CustomOverlayChangeListener {
    private M1 binding;
    private final l changeImmersiveMode;
    private final SparseArray<CustomOverlayChangeListener> customOverlayChangeListenerSparseArray;
    private final a getImmersiveMode;
    private final l getModel;
    private final l getUnlockModel;
    private final Observer<UserData> observer;
    private final a onClickAnthologyView;
    private final a onClickErrorView;
    private final a onClickOldLockView;
    private final a onClickPause;
    private final a onClickPlay;
    private final l onClickResolution;
    private final a onClickShareView;
    private final l onClickSpeed;
    private final l onClickUnlock;
    private final a onClickUnlockNow;
    private final a onClickVip;
    private final l onStopTrackingTouch;
    private boolean startDragging;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomOverlayView(Context context, SparseArray<CustomOverlayChangeListener> customOverlayChangeListenerSparseArray, l onClickSpeed, l onClickResolution, l onStopTrackingTouch, l getUnlockModel, l getModel, l onClickUnlock, a onClickUnlockNow, a onClickOldLockView, a onClickPlay, a onClickPause, a onClickVip, a onClickErrorView, a onClickAnthologyView, a onClickShareView, a getImmersiveMode, l changeImmersiveMode) {
        super(context);
        Intrinsics.checkNotNullParameter(customOverlayChangeListenerSparseArray, "customOverlayChangeListenerSparseArray");
        Intrinsics.checkNotNullParameter(onClickSpeed, "onClickSpeed");
        Intrinsics.checkNotNullParameter(onClickResolution, "onClickResolution");
        Intrinsics.checkNotNullParameter(onStopTrackingTouch, "onStopTrackingTouch");
        Intrinsics.checkNotNullParameter(getUnlockModel, "getUnlockModel");
        Intrinsics.checkNotNullParameter(getModel, "getModel");
        Intrinsics.checkNotNullParameter(onClickUnlock, "onClickUnlock");
        Intrinsics.checkNotNullParameter(onClickUnlockNow, "onClickUnlockNow");
        Intrinsics.checkNotNullParameter(onClickOldLockView, "onClickOldLockView");
        Intrinsics.checkNotNullParameter(onClickPlay, "onClickPlay");
        Intrinsics.checkNotNullParameter(onClickPause, "onClickPause");
        Intrinsics.checkNotNullParameter(onClickVip, "onClickVip");
        Intrinsics.checkNotNullParameter(onClickErrorView, "onClickErrorView");
        Intrinsics.checkNotNullParameter(onClickAnthologyView, "onClickAnthologyView");
        Intrinsics.checkNotNullParameter(onClickShareView, "onClickShareView");
        Intrinsics.checkNotNullParameter(getImmersiveMode, "getImmersiveMode");
        Intrinsics.checkNotNullParameter(changeImmersiveMode, "changeImmersiveMode");
        Intrinsics.checkNotNull(context);
        this.customOverlayChangeListenerSparseArray = customOverlayChangeListenerSparseArray;
        this.onClickSpeed = onClickSpeed;
        this.onClickResolution = onClickResolution;
        this.onStopTrackingTouch = onStopTrackingTouch;
        this.getUnlockModel = getUnlockModel;
        this.getModel = getModel;
        this.onClickUnlock = onClickUnlock;
        this.onClickUnlockNow = onClickUnlockNow;
        this.onClickOldLockView = onClickOldLockView;
        this.onClickPlay = onClickPlay;
        this.onClickPause = onClickPause;
        this.onClickVip = onClickVip;
        this.onClickErrorView = onClickErrorView;
        this.onClickAnthologyView = onClickAnthologyView;
        this.onClickShareView = onClickShareView;
        this.getImmersiveMode = getImmersiveMode;
        this.changeImmersiveMode = changeImmersiveMode;
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(LayoutInflater.from(context), R.layout.player_overlay, this, true);
        Intrinsics.checkNotNullExpressionValue(abstractC3574mC, "inflate(...)");
        M1 m12 = (M1) abstractC3574mC;
        this.binding = m12;
        this.observer = new C3596a(this, 0);
        ShapeTextView speed = m12.f10868D;
        Intrinsics.checkNotNullExpressionValue(speed, "speed");
        final int i7 = 2;
        fc.a.A(speed, new l(this) { // from class: h4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32628b;

            {
                this.f32628b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        return CustomOverlayView._init_$lambda$11(this.f32628b, (View) obj);
                    case 1:
                        return CustomOverlayView._init_$lambda$12(this.f32628b, (View) obj);
                    case 2:
                        return CustomOverlayView._init_$lambda$1(this.f32628b, (View) obj);
                    case 3:
                        return CustomOverlayView._init_$lambda$2(this.f32628b, (View) obj);
                    case 4:
                        return CustomOverlayView._init_$lambda$5(this.f32628b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView._init_$lambda$6(this.f32628b, (NiftySlider) obj);
                }
            }
        });
        ShapeTextView resolution = this.binding.f10878y;
        Intrinsics.checkNotNullExpressionValue(resolution, "resolution");
        final int i9 = 3;
        fc.a.A(resolution, new l(this) { // from class: h4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32628b;

            {
                this.f32628b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        return CustomOverlayView._init_$lambda$11(this.f32628b, (View) obj);
                    case 1:
                        return CustomOverlayView._init_$lambda$12(this.f32628b, (View) obj);
                    case 2:
                        return CustomOverlayView._init_$lambda$1(this.f32628b, (View) obj);
                    case 3:
                        return CustomOverlayView._init_$lambda$2(this.f32628b, (View) obj);
                    case 4:
                        return CustomOverlayView._init_$lambda$5(this.f32628b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView._init_$lambda$6(this.f32628b, (NiftySlider) obj);
                }
            }
        });
        int color = Color.parseColor("#24FFFFFF");
        NiftySlider slider = this.binding.f10865A;
        Intrinsics.checkNotNullExpressionValue(slider, "slider");
        AnimationEffect animationEffect = new AnimationEffect(slider);
        animationEffect.setSrcTrackHeight(AbstractC4667b.p(4));
        float f5 = 9;
        animationEffect.setSrcThumbHeight(AbstractC4667b.p(f5));
        animationEffect.setSrcThumbWidth(AbstractC4667b.p(f5));
        animationEffect.setSrcThumbRadius(AbstractC4667b.p(f5));
        animationEffect.setSrcThumbColor(-1);
        animationEffect.setSrcTrackColor(-1);
        animationEffect.setSrcInactiveTrackColor(color);
        animationEffect.setTargetTrackHeight(AbstractC4667b.p(7));
        float f10 = 13;
        animationEffect.setTargetThumbHeight(AbstractC4667b.p(f10));
        animationEffect.setTargetThumbWidth(AbstractC4667b.p(f10));
        animationEffect.setTargetThumbRadius(AbstractC4667b.p(f10));
        animationEffect.setTargetThumbColor(-1);
        animationEffect.setTargetTrackColor(-1);
        animationEffect.setTargetInactiveTrackColor(color);
        animationEffect.setAnimDuration(300L);
        animationEffect.setAnimationListener(new AnimationEffect.OnAnimationChangeListener() { // from class: com.example.shortsky.modules.drama.custom.CustomOverlayView$animEffect$1$1
            @Override // com.litao.slider.effect.AnimationEffect.OnAnimationChangeListener
            public void onEnd(NiftySlider slider2) {
                Intrinsics.checkNotNullParameter(slider2, "slider");
            }
        });
        animationEffect.setInterpolator(new C4480a(0));
        NiftySlider niftySlider = this.binding.f10865A;
        niftySlider.setEffect(animationEffect);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-1);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        niftySlider.setTrackTintList(colorStateListValueOf);
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(color);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf2, "valueOf(...)");
        niftySlider.setTrackInactiveTintList(colorStateListValueOf2);
        ColorStateList colorStateListValueOf3 = ColorStateList.valueOf(-1);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf3, "valueOf(...)");
        niftySlider.setThumbTintList(colorStateListValueOf3);
        final int i10 = 4;
        this.binding.f10865A.addOnSliderTouchStartListener(new l(this) { // from class: h4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32628b;

            {
                this.f32628b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        return CustomOverlayView._init_$lambda$11(this.f32628b, (View) obj);
                    case 1:
                        return CustomOverlayView._init_$lambda$12(this.f32628b, (View) obj);
                    case 2:
                        return CustomOverlayView._init_$lambda$1(this.f32628b, (View) obj);
                    case 3:
                        return CustomOverlayView._init_$lambda$2(this.f32628b, (View) obj);
                    case 4:
                        return CustomOverlayView._init_$lambda$5(this.f32628b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView._init_$lambda$6(this.f32628b, (NiftySlider) obj);
                }
            }
        });
        final int i11 = 5;
        this.binding.f10865A.addOnSliderTouchStopListener(new l(this) { // from class: h4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32628b;

            {
                this.f32628b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return CustomOverlayView._init_$lambda$11(this.f32628b, (View) obj);
                    case 1:
                        return CustomOverlayView._init_$lambda$12(this.f32628b, (View) obj);
                    case 2:
                        return CustomOverlayView._init_$lambda$1(this.f32628b, (View) obj);
                    case 3:
                        return CustomOverlayView._init_$lambda$2(this.f32628b, (View) obj);
                    case 4:
                        return CustomOverlayView._init_$lambda$5(this.f32628b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView._init_$lambda$6(this.f32628b, (NiftySlider) obj);
                }
            }
        });
        final int i12 = 0;
        this.binding.f10865A.addOnIntValueChangeListener(new C3598c(this, i12));
        this.binding.f10875v.setOnClickListener(new View.OnClickListener(this) { // from class: h4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32632b;

            {
                this.f32632b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i12) {
                    case 0:
                        CustomOverlayView._init_$lambda$8(this.f32632b, view);
                        break;
                    default:
                        CustomOverlayView._init_$lambda$10(this.f32632b, view);
                        break;
                }
            }
        });
        this.binding.f10877x.setRetryClickListener(new i(this, 7));
        final int i13 = 1;
        this.binding.f10872s.setOnClickListener(new View.OnClickListener(this) { // from class: h4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32632b;

            {
                this.f32632b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i13) {
                    case 0:
                        CustomOverlayView._init_$lambda$8(this.f32632b, view);
                        break;
                    default:
                        CustomOverlayView._init_$lambda$10(this.f32632b, view);
                        break;
                }
            }
        });
        M1 m13 = this.binding;
        m13.f10867C.f19217b = m13.f10865A;
        View bottomAngle = m13.f10873t;
        Intrinsics.checkNotNullExpressionValue(bottomAngle, "bottomAngle");
        float f11 = 10;
        float fP = AbstractC4667b.p(f11);
        float fP2 = AbstractC4667b.p(f11);
        Intrinsics.checkNotNullParameter(bottomAngle, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            bottomAngle.setClipToOutline(true);
            bottomAngle.setOutlineProvider(new B(0.0f, 0.0f, fP, fP2, 0));
        }
        LinearLayout vip = this.binding.f10870F;
        Intrinsics.checkNotNullExpressionValue(vip, "vip");
        final int i14 = 0;
        fc.a.A(vip, new l(this) { // from class: h4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32628b;

            {
                this.f32628b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i14) {
                    case 0:
                        return CustomOverlayView._init_$lambda$11(this.f32628b, (View) obj);
                    case 1:
                        return CustomOverlayView._init_$lambda$12(this.f32628b, (View) obj);
                    case 2:
                        return CustomOverlayView._init_$lambda$1(this.f32628b, (View) obj);
                    case 3:
                        return CustomOverlayView._init_$lambda$2(this.f32628b, (View) obj);
                    case 4:
                        return CustomOverlayView._init_$lambda$5(this.f32628b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView._init_$lambda$6(this.f32628b, (NiftySlider) obj);
                }
            }
        });
        LinearLayout share = this.binding.f10879z;
        Intrinsics.checkNotNullExpressionValue(share, "share");
        final int i15 = 1;
        fc.a.A(share, new l(this) { // from class: h4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView f32628b;

            {
                this.f32628b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i15) {
                    case 0:
                        return CustomOverlayView._init_$lambda$11(this.f32628b, (View) obj);
                    case 1:
                        return CustomOverlayView._init_$lambda$12(this.f32628b, (View) obj);
                    case 2:
                        return CustomOverlayView._init_$lambda$1(this.f32628b, (View) obj);
                    case 3:
                        return CustomOverlayView._init_$lambda$2(this.f32628b, (View) obj);
                    case 4:
                        return CustomOverlayView._init_$lambda$5(this.f32628b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView._init_$lambda$6(this.f32628b, (NiftySlider) obj);
                }
            }
        });
        updateVipState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$1(CustomOverlayView this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.onClickSpeed.invoke(this$0);
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$10(CustomOverlayView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickAnthologyView.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$11(CustomOverlayView this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.onClickVip.invoke();
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$12(CustomOverlayView this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.onClickShareView.invoke();
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$2(CustomOverlayView this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.onClickResolution.invoke(this$0);
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$5(CustomOverlayView this$0, NiftySlider it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.startDragging = true;
        ShapeTextView sliderText = this$0.binding.f10866B;
        Intrinsics.checkNotNullExpressionValue(sliderText, "sliderText");
        sliderText.setVisibility(0);
        this$0.changeImmersiveMode.invoke(Boolean.FALSE);
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$6(CustomOverlayView this$0, NiftySlider it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.startDragging = false;
        ShapeTextView sliderText = this$0.binding.f10866B;
        Intrinsics.checkNotNullExpressionValue(sliderText, "sliderText");
        sliderText.setVisibility(8);
        this$0.onStopTrackingTouch.invoke(Integer.valueOf((int) it.getValue()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$7(CustomOverlayView this$0, NiftySlider slider, int i7, boolean z3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(slider, "slider");
        if (this$0.startDragging) {
            this$0.changeImmersiveMode.invoke(Boolean.FALSE);
        }
        this$0.updateProgressText(i7, (int) this$0.binding.f10865A.getValueTo());
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$8(CustomOverlayView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.changeImmersiveMode;
        FrameLayout controlLayout = this$0.binding.f10876w;
        Intrinsics.checkNotNullExpressionValue(controlLayout, "controlLayout");
        lVar.invoke(Boolean.valueOf(controlLayout.getVisibility() == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$9(CustomOverlayView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickErrorView.invoke();
        CustomPSErrorView errorView = this$0.binding.f10877x;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(8);
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(CustomOverlayView this$0, UserData newData) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(newData, "newData");
        this$0.updateVipState();
    }

    private final void updateVipState() {
        b0 b0Var = b0.f2232a;
        boolean z3 = b0.n() || !Config.INSTANCE.isOpenVip();
        LinearLayout vip = this.binding.f10870F;
        Intrinsics.checkNotNullExpressionValue(vip, "vip");
        vip.setVisibility(z3 ? 4 : 0);
        this.binding.f10870F.setEnabled(!z3);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public void bindItemData(ShortPlayFragment shortPlayFragment, ShortPlay shortPlay, int index) {
        Intrinsics.checkNotNullParameter(shortPlayFragment, "shortPlayFragment");
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        UnlockModel unlockModel = (UnlockModel) this.getUnlockModel.invoke(Integer.valueOf(index));
        if (unlockModel != null) {
            showLockView(unlockModel);
        }
        VideoModel videoModel = (VideoModel) this.getModel.invoke(Integer.valueOf(index));
        if (videoModel != null) {
            this.binding.f10874u.setModel(videoModel);
            updateTotalText(index, videoModel.getTotal());
        }
        this.customOverlayChangeListenerSparseArray.put(index, this);
    }

    public final l getChangeImmersiveMode() {
        return this.changeImmersiveMode;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public PSSDK.ControlViewType getControlViewType() {
        return PSSDK.ControlViewType.CUSTOM;
    }

    public final SparseArray<CustomOverlayChangeListener> getCustomOverlayChangeListenerSparseArray() {
        return this.customOverlayChangeListenerSparseArray;
    }

    public final a getGetImmersiveMode() {
        return this.getImmersiveMode;
    }

    public final l getGetModel() {
        return this.getModel;
    }

    public final l getGetUnlockModel() {
        return this.getUnlockModel;
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public boolean getImmersiveMode() {
        FrameLayout controlLayout = this.binding.f10876w;
        Intrinsics.checkNotNullExpressionValue(controlLayout, "controlLayout");
        return controlLayout.getVisibility() == 8;
    }

    public final a getOnClickAnthologyView() {
        return this.onClickAnthologyView;
    }

    public final a getOnClickErrorView() {
        return this.onClickErrorView;
    }

    public final a getOnClickOldLockView() {
        return this.onClickOldLockView;
    }

    public final a getOnClickPause() {
        return this.onClickPause;
    }

    public final a getOnClickPlay() {
        return this.onClickPlay;
    }

    public final l getOnClickResolution() {
        return this.onClickResolution;
    }

    public final a getOnClickShareView() {
        return this.onClickShareView;
    }

    public final l getOnClickSpeed() {
        return this.onClickSpeed;
    }

    public final l getOnClickUnlock() {
        return this.onClickUnlock;
    }

    public final a getOnClickUnlockNow() {
        return this.onClickUnlockNow;
    }

    public final a getOnClickVip() {
        return this.onClickVip;
    }

    public final l getOnStopTrackingTouch() {
        return this.onStopTrackingTouch;
    }

    public final boolean getStartDragging() {
        return this.startDragging;
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void hideLockView() {
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void immersiveMode(boolean isImmersive) {
        FrameLayout controlLayout = this.binding.f10876w;
        Intrinsics.checkNotNullExpressionValue(controlLayout, "controlLayout");
        controlLayout.setVisibility(isImmersive ? 8 : 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.f2235d.observeForever(this.observer);
    }

    public final void onDestroyView(int index) {
        this.customOverlayChangeListenerSparseArray.remove(index);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0.f2235d.removeObserver(this.observer);
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    @SuppressLint({"SetTextI18n"})
    public void onProgressChanged(int progress, int max) {
        if (((int) this.binding.f10865A.getValueTo()) != max && max != 0) {
            this.binding.f10865A.setValueTo(max);
        }
        if (progress > 0) {
            this.binding.f10865A.setValue(progress, false);
        }
        updateProgressText(progress, max);
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void onResolutionChanged(String resolutionStr) {
        Intrinsics.checkNotNullParameter(resolutionStr, "resolutionStr");
        if (resolutionStr.length() > 0) {
            this.binding.f10878y.setText(resolutionStr);
            ShapeTextView resolution = this.binding.f10878y;
            Intrinsics.checkNotNullExpressionValue(resolution, "resolution");
            resolution.setVisibility(0);
        }
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void onSpeedChanged(String speedStr) {
        Intrinsics.checkNotNullParameter(speedStr, "speedStr");
        this.binding.f10868D.setText(speedStr);
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void onVideoPlayStateChanged(int playbackState) {
    }

    public final void setStartDragging(boolean z3) {
        this.startDragging = z3;
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    @SuppressLint({"SetTextI18n"})
    public void showLockView(UnlockModel unlockModel) {
        Intrinsics.checkNotNullParameter(unlockModel, "unlockModel");
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void showOrHideErrorView(boolean isShow, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CustomPSErrorView errorView = this.binding.f10877x;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(isShow ? 0 : 8);
        this.binding.f10877x.setErrorMsg(errorMsg);
    }

    public final void updateProgressText(int progress, int max) {
        String strN = AbstractC3879d.n(C0404b.p(progress, false), "/", C0404b.p(max, false));
        this.binding.f10869E.setText(strN);
        this.binding.f10866B.setText(strN);
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void updateTotalText(int index, int total) {
        this.binding.f10871r.setText(e.b("play_page_works", String.valueOf(total)));
    }
}
