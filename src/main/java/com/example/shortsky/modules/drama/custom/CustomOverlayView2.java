package com.example.shortsky.modules.drama.custom;

import C4.i;
import E4.C0404b;
import J9.A;
import W9.a;
import W9.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import b4.K1;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.common.language.e;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.custom.CustomOverlayView2;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.litao.slider.NiftySlider;
import com.litao.slider.effect.AnimationEffect;
import com.ss.texturerender.TextureRenderKeys;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import h4.C3598c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import u0.C4480a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0095\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0017¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\n2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010+J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0017¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\"J\u001f\u00107\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010&J\u001f\u0010:\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020(H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\u0013H\u0016¢\u0006\u0004\b?\u0010@R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010CR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010D\u001a\u0004\bE\u0010FR%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\b8\u0006¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bG\u0010FR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010H\u001a\u0004\bI\u0010JR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bK\u0010JR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010H\u001a\u0004\bL\u0010JR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010H\u001a\u0004\bM\u0010JR#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010D\u001a\u0004\bN\u0010FR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010R\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010=\"\u0004\bU\u0010@¨\u0006V"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomOverlayView2;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/sdk/shortplay/api/PSSDK$IControlView;", "Lcom/example/shortsky/modules/drama/custom/CustomOverlayChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/SparseArray;", "customOverlayChangeListenerSparseArray", "Lkotlin/Function1;", "", "LJ9/A;", "onStopTrackingTouch", "Lcom/example/shortsky/model/VideoModel;", "getModel", "Lkotlin/Function0;", "onClickShareView", "onClickInfo", "onClickCtrl", "onClickErrorView", "", "changeImmersiveMode", "<init>", "(Landroid/content/Context;Landroid/util/SparseArray;LW9/l;LW9/l;LW9/a;LW9/a;LW9/a;LW9/a;LW9/l;)V", "Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "getControlViewType", "()Lcom/bytedance/sdk/shortplay/api/PSSDK$ControlViewType;", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", "shortPlayFragment", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "shortPlay", TextureRenderKeys.KEY_IS_INDEX, "bindItemData", "(Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;Lcom/bytedance/sdk/shortplay/api/ShortPlay;I)V", "onDestroyView", "(I)V", NotificationCompat.CATEGORY_PROGRESS, AppLovinMediationProvider.MAX, "onProgressChanged", "(II)V", "updateProgressText", "", "resolutionStr", "onResolutionChanged", "(Ljava/lang/String;)V", "speedStr", "onSpeedChanged", "Lcom/example/shortsky/model/UnlockModel;", "unlockModel", "showLockView", "(Lcom/example/shortsky/model/UnlockModel;)V", "hideLockView", "()V", "playbackState", "onVideoPlayStateChanged", "total", "updateTotalText", "isShow", "errorMsg", "showOrHideErrorView", "(ZLjava/lang/String;)V", "getImmersiveMode", "()Z", "isImmersive", "immersiveMode", "(Z)V", "Landroid/util/SparseArray;", "getCustomOverlayChangeListenerSparseArray", "()Landroid/util/SparseArray;", "LW9/l;", "getOnStopTrackingTouch", "()LW9/l;", "getGetModel", "LW9/a;", "getOnClickShareView", "()LW9/a;", "getOnClickInfo", "getOnClickCtrl", "getOnClickErrorView", "getChangeImmersiveMode", "Lb4/K1;", "binding", "Lb4/K1;", "startDragging", "Z", "getStartDragging", "setStartDragging", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nCustomOverlayView2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomOverlayView2.kt\ncom/example/shortsky/modules/drama/custom/CustomOverlayView2\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,212:1\n470#2:213\n470#2:214\n470#2:215\n13#3,6:216\n13#3,6:222\n13#3,6:228\n13#3,6:234\n13#3,6:240\n13#3,6:246\n13#3,6:252\n13#3,6:258\n256#4,2:264\n296#4:266\n298#4,2:267\n256#4,2:269\n256#4,2:271\n*S KotlinDebug\n*F\n+ 1 CustomOverlayView2.kt\ncom/example/shortsky/modules/drama/custom/CustomOverlayView2\n*L\n55#1:213\n56#1:214\n57#1:215\n60#1:216,6\n61#1:222,6\n62#1:228,6\n63#1:234,6\n68#1:240,6\n69#1:246,6\n70#1:252,6\n71#1:258,6\n200#1:264,2\n205#1:266\n209#1:267,2\n96#1:269,2\n102#1:271,2\n*E\n"})
public final class CustomOverlayView2 extends FrameLayout implements PSSDK.IControlView, CustomOverlayChangeListener {
    private K1 binding;
    private final l changeImmersiveMode;
    private final SparseArray<CustomOverlayChangeListener> customOverlayChangeListenerSparseArray;
    private final l getModel;
    private final a onClickCtrl;
    private final a onClickErrorView;
    private final a onClickInfo;
    private final a onClickShareView;
    private final l onStopTrackingTouch;
    private boolean startDragging;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomOverlayView2(Context context, SparseArray<CustomOverlayChangeListener> customOverlayChangeListenerSparseArray, l onStopTrackingTouch, l getModel, a onClickShareView, a onClickInfo, a onClickCtrl, a onClickErrorView, l changeImmersiveMode) {
        super(context);
        Intrinsics.checkNotNullParameter(customOverlayChangeListenerSparseArray, "customOverlayChangeListenerSparseArray");
        Intrinsics.checkNotNullParameter(onStopTrackingTouch, "onStopTrackingTouch");
        Intrinsics.checkNotNullParameter(getModel, "getModel");
        Intrinsics.checkNotNullParameter(onClickShareView, "onClickShareView");
        Intrinsics.checkNotNullParameter(onClickInfo, "onClickInfo");
        Intrinsics.checkNotNullParameter(onClickCtrl, "onClickCtrl");
        Intrinsics.checkNotNullParameter(onClickErrorView, "onClickErrorView");
        Intrinsics.checkNotNullParameter(changeImmersiveMode, "changeImmersiveMode");
        Intrinsics.checkNotNull(context);
        this.customOverlayChangeListenerSparseArray = customOverlayChangeListenerSparseArray;
        this.onStopTrackingTouch = onStopTrackingTouch;
        this.getModel = getModel;
        this.onClickShareView = onClickShareView;
        this.onClickInfo = onClickInfo;
        this.onClickCtrl = onClickCtrl;
        this.onClickErrorView = onClickErrorView;
        this.changeImmersiveMode = changeImmersiveMode;
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(LayoutInflater.from(context), R.layout.player_overlay_2, this, true);
        Intrinsics.checkNotNullExpressionValue(abstractC3574mC, "inflate(...)");
        this.binding = (K1) abstractC3574mC;
        int color = Color.parseColor("#A7A2A0");
        int color2 = Color.parseColor("#A7A2A0");
        int color3 = Color.parseColor("#4DFFFFFF");
        NiftySlider slider = this.binding.f10838y;
        Intrinsics.checkNotNullExpressionValue(slider, "slider");
        AnimationEffect animationEffect = new AnimationEffect(slider);
        animationEffect.setSrcTrackHeight(AbstractC4667b.p(2));
        float f5 = 4;
        animationEffect.setSrcThumbHeight(AbstractC4667b.p(f5));
        animationEffect.setSrcThumbWidth(AbstractC4667b.p(f5));
        animationEffect.setSrcThumbRadius(AbstractC4667b.p(f5));
        animationEffect.setSrcThumbColor(color);
        animationEffect.setSrcTrackColor(color2);
        animationEffect.setSrcInactiveTrackColor(color3);
        animationEffect.setTargetTrackHeight(AbstractC4667b.p(5));
        float f10 = 8;
        animationEffect.setTargetThumbHeight(AbstractC4667b.p(f10));
        animationEffect.setTargetThumbWidth(AbstractC4667b.p(f10));
        animationEffect.setTargetThumbRadius(AbstractC4667b.p(f10));
        animationEffect.setTargetThumbColor(color);
        animationEffect.setTargetTrackColor(color2);
        animationEffect.setTargetInactiveTrackColor(color3);
        animationEffect.setAnimDuration(300L);
        animationEffect.setAnimationListener(new AnimationEffect.OnAnimationChangeListener() { // from class: com.example.shortsky.modules.drama.custom.CustomOverlayView2$animEffect$1$1
            @Override // com.litao.slider.effect.AnimationEffect.OnAnimationChangeListener
            public void onEnd(NiftySlider slider2) {
                Intrinsics.checkNotNullParameter(slider2, "slider");
            }
        });
        animationEffect.setInterpolator(new C4480a(0));
        NiftySlider niftySlider = this.binding.f10838y;
        niftySlider.setEffect(animationEffect);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(color2);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        niftySlider.setTrackTintList(colorStateListValueOf);
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(color3);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf2, "valueOf(...)");
        niftySlider.setTrackInactiveTintList(colorStateListValueOf2);
        ColorStateList colorStateListValueOf3 = ColorStateList.valueOf(color);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf3, "valueOf(...)");
        niftySlider.setThumbTintList(colorStateListValueOf3);
        final int i7 = 0;
        this.binding.f10838y.addOnSliderTouchStartListener(new l(this) { // from class: h4.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView2 f32634b;

            {
                this.f32634b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        return CustomOverlayView2._init_$lambda$2(this.f32634b, (NiftySlider) obj);
                    case 1:
                        return CustomOverlayView2._init_$lambda$3(this.f32634b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView2._init_$lambda$8(this.f32634b, (View) obj);
                }
            }
        });
        final int i9 = 1;
        this.binding.f10838y.addOnSliderTouchStopListener(new l(this) { // from class: h4.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView2 f32634b;

            {
                this.f32634b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        return CustomOverlayView2._init_$lambda$2(this.f32634b, (NiftySlider) obj);
                    case 1:
                        return CustomOverlayView2._init_$lambda$3(this.f32634b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView2._init_$lambda$8(this.f32634b, (View) obj);
                }
            }
        });
        this.binding.f10838y.addOnIntValueChangeListener(new C3598c(this, i9));
        final int i10 = 0;
        this.binding.f10832s.setOnClickListener(new View.OnClickListener(this) { // from class: h4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView2 f32636b;

            {
                this.f32636b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        CustomOverlayView2._init_$lambda$5(this.f32636b, view);
                        break;
                    default:
                        CustomOverlayView2._init_$lambda$6(this.f32636b, view);
                        break;
                }
            }
        });
        final int i11 = 1;
        this.binding.f10837x.setOnClickListener(new View.OnClickListener(this) { // from class: h4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView2 f32636b;

            {
                this.f32636b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        CustomOverlayView2._init_$lambda$5(this.f32636b, view);
                        break;
                    default:
                        CustomOverlayView2._init_$lambda$6(this.f32636b, view);
                        break;
                }
            }
        });
        K1 k12 = this.binding;
        k12.f10828A.f19217b = k12.f10838y;
        k12.f10834u.setRetryClickListener(new i(this, 8));
        LinearLayout info = this.binding.f10836w;
        Intrinsics.checkNotNullExpressionValue(info, "info");
        final int i12 = 2;
        fc.a.A(info, new l(this) { // from class: h4.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CustomOverlayView2 f32634b;

            {
                this.f32634b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        return CustomOverlayView2._init_$lambda$2(this.f32634b, (NiftySlider) obj);
                    case 1:
                        return CustomOverlayView2._init_$lambda$3(this.f32634b, (NiftySlider) obj);
                    default:
                        return CustomOverlayView2._init_$lambda$8(this.f32634b, (View) obj);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$2(CustomOverlayView2 this$0, NiftySlider it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.startDragging = true;
        ShapeTextView sliderText = this$0.binding.f10839z;
        Intrinsics.checkNotNullExpressionValue(sliderText, "sliderText");
        sliderText.setVisibility(0);
        this$0.changeImmersiveMode.invoke(Boolean.FALSE);
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$3(CustomOverlayView2 this$0, NiftySlider it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.startDragging = false;
        ShapeTextView sliderText = this$0.binding.f10839z;
        Intrinsics.checkNotNullExpressionValue(sliderText, "sliderText");
        sliderText.setVisibility(8);
        this$0.onStopTrackingTouch.invoke(Integer.valueOf((int) it.getValue()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$4(CustomOverlayView2 this$0, NiftySlider slider, int i7, boolean z3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(slider, "slider");
        if (this$0.startDragging) {
            this$0.changeImmersiveMode.invoke(Boolean.FALSE);
        }
        this$0.updateProgressText(i7, (int) this$0.binding.f10838y.getValueTo());
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$5(CustomOverlayView2 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickCtrl.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$6(CustomOverlayView2 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickShareView.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$7(CustomOverlayView2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickErrorView.invoke();
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A _init_$lambda$8(CustomOverlayView2 this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.onClickInfo.invoke();
        return A.f4453a;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.IControlView
    public void bindItemData(ShortPlayFragment shortPlayFragment, ShortPlay shortPlay, int index) {
        Intrinsics.checkNotNullParameter(shortPlayFragment, "shortPlayFragment");
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        VideoModel videoModel = (VideoModel) this.getModel.invoke(Integer.valueOf(index));
        if (videoModel != null) {
            this.binding.f10831r.setModel(videoModel);
            this.binding.f10829B.setText(videoModel.getTitle());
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

    public final l getGetModel() {
        return this.getModel;
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public boolean getImmersiveMode() {
        FrameLayout controlLayout = this.binding.f10833t;
        Intrinsics.checkNotNullExpressionValue(controlLayout, "controlLayout");
        return controlLayout.getVisibility() == 8;
    }

    public final a getOnClickCtrl() {
        return this.onClickCtrl;
    }

    public final a getOnClickErrorView() {
        return this.onClickErrorView;
    }

    public final a getOnClickInfo() {
        return this.onClickInfo;
    }

    public final a getOnClickShareView() {
        return this.onClickShareView;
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
        FrameLayout controlLayout = this.binding.f10833t;
        Intrinsics.checkNotNullExpressionValue(controlLayout, "controlLayout");
        controlLayout.setVisibility(isImmersive ? 8 : 0);
    }

    public final void onDestroyView(int index) {
        this.customOverlayChangeListenerSparseArray.remove(index);
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    @SuppressLint({"SetTextI18n"})
    public void onProgressChanged(int progress, int max) {
        if (((int) this.binding.f10838y.getValueTo()) != max && max != 0) {
            this.binding.f10838y.setValueTo(max);
        }
        if (progress > 0) {
            this.binding.f10838y.setValue(progress, false);
        }
        updateProgressText(progress, max);
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void onResolutionChanged(String resolutionStr) {
        Intrinsics.checkNotNullParameter(resolutionStr, "resolutionStr");
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void onSpeedChanged(String speedStr) {
        Intrinsics.checkNotNullParameter(speedStr, "speedStr");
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
        CustomPSErrorView errorView = this.binding.f10834u;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(isShow ? 0 : 8);
        this.binding.f10834u.setErrorMsg(errorMsg);
    }

    public final void updateProgressText(int progress, int max) {
        this.binding.f10839z.setText(AbstractC3879d.n(C0404b.p(progress, false), "/", C0404b.p(max, false)));
    }

    @Override // com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener
    public void updateTotalText(int index, int total) {
        this.binding.f10835v.setText(e.b("content_ep_total", String.valueOf(index)));
        this.binding.f10830C.setText(e.b("play_page_short", String.valueOf(total)));
    }
}
