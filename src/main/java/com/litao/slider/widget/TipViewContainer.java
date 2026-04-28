package com.litao.slider.widget;

import M.AbstractC0561e0;
import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.session.a;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.transition.B;
import androidx.transition.C0803g;
import androidx.transition.x;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.BaseSlider;
import com.litao.slider.Utils;
import com.litao.slider.anim.ITipTransition;
import com.litao.slider.anim.TipViewAnimator;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 k2\u00020\u0001:\u0001kB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001dJ%\u0010#\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010'\u001a\u00020\u000e2\b\b\u0001\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000e2\b\b\u0001\u0010&\u001a\u00020\u0006¢\u0006\u0004\b)\u0010(J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b.\u0010\u001bJ\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010\u001dJ\u001b\u00101\u001a\u0004\u0018\u0001002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u0010\u001dJ#\u00104\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001fH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001fH\u0002¢\u0006\u0004\b8\u00107R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010:R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010:R$\u0010@\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010\u001bR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010I\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bS\u0010U\"\u0004\bV\u0010WR\"\u0010X\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010T\u001a\u0004\bX\u0010U\"\u0004\bY\u0010WR\"\u0010Z\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010:\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010(R\"\u0010^\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010T\u001a\u0004\b^\u0010U\"\u0004\b_\u0010WR\"\u0010`\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010:\u001a\u0004\ba\u0010\\\"\u0004\bb\u0010(R\"\u0010c\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010:\u001a\u0004\bd\u0010\\\"\u0004\be\u0010(R\u0017\u0010g\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j¨\u0006l"}, d2 = {"Lcom/litao/slider/widget/TipViewContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", SRStrategy.MEDIAINFO_KEY_WIDTH, "h", "oldw", "oldh", "LJ9/A;", "onSizeChanged", "(IIII)V", "width", "height", "setSize", "(II)V", "Lcom/litao/slider/BaseSlider;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "attachTipView", "(Lcom/litao/slider/BaseSlider;)V", "Landroid/view/View;", "detachTipView", "(Landroid/view/View;)V", "show", "()V", "hide", "", "cx", "cy", AppMeasurementSdk.ConditionalUserProperty.VALUE, "onLocationChanged", "(FFF)V", "addTipViewIfNeed", TtmlNode.ATTR_TTS_COLOR, "setTipBackground", "(I)V", "setTipTextColor", "", MimeTypes.BASE_TYPE_TEXT, "setTipText", "(Ljava/lang/CharSequence;)V", "updateLocationOnScreen", "updateParams", "Landroid/view/ViewGroup;", "getContentView", "(Landroid/view/View;)Landroid/view/ViewGroup;", "executeTransition", "updateLocation", "(FF)V", "getRelativeCX", "()F", "getRelativeCY", "TIP_VIEW_ID", "I", "slider", "Lcom/litao/slider/BaseSlider;", "defaultSpace", "locationOnScreenX", "locationOnScreenY", "customTipView", "Landroid/view/View;", "getCustomTipView", "()Landroid/view/View;", "setCustomTipView", "Lcom/litao/slider/widget/DefaultTipView;", "defaultTipView", "Lcom/litao/slider/widget/DefaultTipView;", "Lcom/litao/slider/anim/TipViewAnimator;", "animator", "Lcom/litao/slider/anim/TipViewAnimator;", "getAnimator", "()Lcom/litao/slider/anim/TipViewAnimator;", "setAnimator", "(Lcom/litao/slider/anim/TipViewAnimator;)V", "Landroidx/transition/g;", "defaultTransition", "Landroidx/transition/g;", "", "isTipTextAutoChange", "Z", "()Z", "setTipTextAutoChange", "(Z)V", "isClippingEnabled", "setClippingEnabled", "verticalOffset", "getVerticalOffset", "()I", "setVerticalOffset", "isAttached", "setAttached", "windowWidth", "getWindowWidth", "setWindowWidth", "currentViewId", "getCurrentViewId", "setCurrentViewId", "Ljava/lang/Runnable;", "showRunnable", "Ljava/lang/Runnable;", "getShowRunnable", "()Ljava/lang/Runnable;", "Companion", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TipViewContainer extends FrameLayout {
    public static final String TAG = "TipViewContainer";
    private final int TIP_VIEW_ID;
    private TipViewAnimator animator;
    private int currentViewId;
    private View customTipView;
    private final int defaultSpace;
    private DefaultTipView defaultTipView;
    private C0803g defaultTransition;
    private boolean isAttached;
    private boolean isClippingEnabled;
    private boolean isTipTextAutoChange;
    private int locationOnScreenX;
    private int locationOnScreenY;
    private final Runnable showRunnable;
    private BaseSlider slider;
    private int verticalOffset;
    private int windowWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TipViewContainer(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void executeTransition() {
        TipViewAnimator tipViewAnimator = this.animator;
        x xVarCreateTransition = tipViewAnimator != null ? tipViewAnimator.createTransition() : null;
        if (xVarCreateTransition == null) {
            xVarCreateTransition = this.defaultTransition;
        } else if (xVarCreateTransition instanceof ITipTransition) {
            ((ITipTransition) xVarCreateTransition).updateLocation(this.locationOnScreenY, this.locationOnScreenY + getRelativeCY() + this.verticalOffset);
        }
        B.a(this, xVarCreateTransition);
    }

    private final ViewGroup getContentView(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    private final float getRelativeCX() {
        BaseSlider baseSlider = this.slider;
        if (baseSlider != null) {
            return baseSlider.getThumbCenterX();
        }
        return 0.0f;
    }

    private final float getRelativeCY() {
        BaseSlider baseSlider = this.slider;
        if (baseSlider != null) {
            return baseSlider.getThumbCenterY();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRunnable$lambda$0(TipViewContainer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.addTipViewIfNeed();
        this$0.updateLocationOnScreen(this$0.slider);
        updateLocation$default(this$0, 0.0f, 0.0f, 3, null);
        this$0.updateParams();
        this$0.executeTransition();
        this$0.setVisibility(0);
    }

    private final void updateLocation(float cx, float cy) {
        float width = (this.locationOnScreenX + cx) - (getWidth() / 2);
        if (this.isClippingEnabled) {
            width = a.i(width, 0.0f, this.windowWidth - getWidth());
        }
        setX(width);
        setY(((this.locationOnScreenY + cy) - getHeight()) + this.verticalOffset);
    }

    public static /* synthetic */ void updateLocation$default(TipViewContainer tipViewContainer, float f5, float f10, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f5 = tipViewContainer.getRelativeCX();
        }
        if ((i7 & 2) != 0) {
            f10 = tipViewContainer.getRelativeCY();
        }
        tipViewContainer.updateLocation(f5, f10);
    }

    private final void updateLocationOnScreen(View view) {
        if (view != null) {
            int[] iArr = new int[2];
            Rect rect = new Rect();
            ViewGroup contentView = getContentView(view);
            if (contentView != null) {
                contentView.getGlobalVisibleRect(rect);
            }
            view.getLocationOnScreen(iArr);
            this.locationOnScreenX = iArr[0];
            this.locationOnScreenY = iArr[1] - rect.top;
        }
    }

    private final void updateParams() {
        if (this.verticalOffset == 0) {
            BaseSlider baseSlider = this.slider;
            this.verticalOffset = (-(baseSlider != null ? baseSlider.getThumbRadius() : 0)) + this.defaultSpace;
        }
    }

    public final void addTipViewIfNeed() {
        if (this.customTipView == null) {
            if (getChildCount() == 0) {
                addView(this.defaultTipView, new FrameLayout.LayoutParams(-2, -2));
            }
        } else if (getChildCount() == 0) {
            addView(this.customTipView, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public final void attachTipView(BaseSlider view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup contentView = getContentView(view);
        this.slider = view;
        if (contentView != null) {
            if (((TipViewContainer) contentView.findViewById(this.currentViewId)) == null) {
                contentView.addView(this);
            }
            this.isAttached = true;
            Utils utils = Utils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.windowWidth = utils.getWindowWidth(context);
        }
    }

    public final void detachTipView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final ViewGroup contentView = getContentView(view);
        if (contentView != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (!contentView.isLaidOut() || contentView.isLayoutRequested()) {
                contentView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.litao.slider.widget.TipViewContainer$detachTipView$$inlined$doOnLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        view2.removeOnLayoutChangeListener(this);
                        contentView.removeView(this);
                    }
                });
            } else {
                contentView.removeView(this);
            }
        }
    }

    public final TipViewAnimator getAnimator() {
        return this.animator;
    }

    public final int getCurrentViewId() {
        return this.currentViewId;
    }

    public final View getCustomTipView() {
        return this.customTipView;
    }

    public final Runnable getShowRunnable() {
        return this.showRunnable;
    }

    public final int getVerticalOffset() {
        return this.verticalOffset;
    }

    public final int getWindowWidth() {
        return this.windowWidth;
    }

    public final void hide() {
        removeCallbacks(this.showRunnable);
        if (this.isAttached) {
            updateLocationOnScreen(this.slider);
            executeTransition();
            setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: isAttached, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    /* JADX INFO: renamed from: isClippingEnabled, reason: from getter */
    public final boolean getIsClippingEnabled() {
        return this.isClippingEnabled;
    }

    /* JADX INFO: renamed from: isTipTextAutoChange, reason: from getter */
    public final boolean getIsTipTextAutoChange() {
        return this.isTipTextAutoChange;
    }

    public final void onLocationChanged(float cx, float cy, float value) {
        if (this.isAttached) {
            updateLocation(cx, cy);
            if (this.isTipTextAutoChange) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(value)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                setTipText(str);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w9, int h9, int oldw, int oldh) {
        super.onSizeChanged(w9, h9, oldw, oldh);
        updateLocation$default(this, 0.0f, 0.0f, 3, null);
    }

    public final void setAnimator(TipViewAnimator tipViewAnimator) {
        this.animator = tipViewAnimator;
    }

    public final void setAttached(boolean z3) {
        this.isAttached = z3;
    }

    public final void setClippingEnabled(boolean z3) {
        this.isClippingEnabled = z3;
    }

    public final void setCurrentViewId(int i7) {
        this.currentViewId = i7;
    }

    public final void setCustomTipView(View view) {
        this.customTipView = view;
    }

    public final void setSize(int width, int height) {
        setLayoutParams(new FrameLayout.LayoutParams(width, height));
    }

    public final void setTipBackground(int color) {
        this.defaultTipView.setTipBackground(color);
    }

    public final void setTipText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.defaultTipView.setTipText(text);
    }

    public final void setTipTextAutoChange(boolean z3) {
        this.isTipTextAutoChange = z3;
    }

    public final void setTipTextColor(int color) {
        this.defaultTipView.setTipTextColor(color);
    }

    public final void setVerticalOffset(int i7) {
        this.verticalOffset = i7;
    }

    public final void setWindowWidth(int i7) {
        this.windowWidth = i7;
    }

    public final void show() {
        removeCallbacks(this.showRunnable);
        if (this.isAttached) {
            postDelayed(this.showRunnable, 200L);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TipViewContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TipViewContainer(Context context, AttributeSet attributeSet, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipViewContainer(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        int i9 = com.litao.slider.R.id.nifty_slider_tip_view;
        this.TIP_VIEW_ID = i9;
        this.defaultSpace = Utils.INSTANCE.dpToPx(-8);
        this.defaultTipView = new DefaultTipView(context, null, 0, 6, null);
        this.defaultTransition = new C0803g();
        this.isTipTextAutoChange = true;
        int iHashCode = hashCode() + i9;
        this.currentViewId = iHashCode;
        this.showRunnable = new com.kwai.network.a.B(this, 7);
        setId(iHashCode);
        setVisibility(4);
        setSize(-2, -2);
    }
}
