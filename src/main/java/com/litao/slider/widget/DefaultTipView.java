package com.litao.slider.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.litao.slider.R;
import com.litao.slider.Utils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/litao/slider/widget/DefaultTipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LJ9/A;", "initView", "()V", TtmlNode.ATTR_TTS_COLOR, "setTipBackground", "(I)V", "setTipTextColor", "", MimeTypes.BASE_TYPE_TEXT, "setTipText", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "tipTextView", "Landroid/widget/TextView;", "Lcom/litao/slider/widget/ArrowView;", "arrowView", "Lcom/litao/slider/widget/ArrowView;", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultTipView extends ConstraintLayout {
    private ArrowView arrowView;
    private TextView tipTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultTipView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.tip_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.tip_text)");
        this.tipTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.arrow_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.arrow_view)");
        this.arrowView = (ArrowView) viewFindViewById2;
        TextView textView = this.tipTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
            textView = null;
        }
        setTipBackground(-1);
        textView.setTextColor(-16777216);
    }

    public final void setTipBackground(int color) {
        TextView textView = this.tipTextView;
        ArrowView arrowView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
            textView = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(Utils.INSTANCE.dpToPx(18));
        gradientDrawable.setColor(color);
        textView.setBackground(gradientDrawable);
        ArrowView arrowView2 = this.arrowView;
        if (arrowView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowView");
        } else {
            arrowView = arrowView2;
        }
        arrowView.setArrowColor(color);
    }

    public final void setTipText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.tipTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
            textView = null;
        }
        textView.setText(text);
    }

    public final void setTipTextColor(int color) {
        TextView textView = this.tipTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipTextView");
            textView = null;
        }
        textView.setTextColor(color);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DefaultTipView(Context context, AttributeSet attributeSet, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTipView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.layout_default_tip_view, this);
        initView();
    }
}
