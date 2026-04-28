package com.example.shortsky.modules.drama.custom;

import B4.e;
import W9.a;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomPSErrorView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LJ9/A;", "init", "()V", "", "errorMsg", "setErrorMsg", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "retryClickListener", "setRetryClickListener", "(LW9/a;)V", "LW9/a;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomPSErrorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomPSErrorView.kt\ncom/example/shortsky/modules/drama/custom/CustomPSErrorView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,60:1\n256#2,2:61\n*S KotlinDebug\n*F\n+ 1 CustomPSErrorView.kt\ncom/example/shortsky/modules/drama/custom/CustomPSErrorView\n*L\n45#1:61,2\n*E\n"})
public final class CustomPSErrorView extends FrameLayout {
    private a retryClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPSErrorView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    private final void init() {
        View.inflate(getContext(), R.layout.player_view_error, this);
        findViewById(R.id.errorBtn).setOnClickListener(new e(this, 11));
        TextView textView = (TextView) findViewById(R.id.errorMsg);
        textView.setOnClickListener(new e(textView, 12));
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        ((TextView) findViewById(R.id.errorTip)).setText(com.example.shortsky.common.language.e.a("video_failed_load"));
        ((TextView) findViewById(R.id.errorBtn)).setText(com.example.shortsky.common.language.e.a("button_retry"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(CustomPSErrorView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        a aVar = this$0.retryClickListener;
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.setErrorMsg("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2$lambda$1(TextView textView, View view) {
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void setErrorMsg(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((TextView) findViewById(R.id.errorMsg)).setText(errorMsg);
    }

    public final void setRetryClickListener(a retryClickListener) {
        Intrinsics.checkNotNullParameter(retryClickListener, "retryClickListener");
        this.retryClickListener = retryClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPSErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPSErrorView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }
}
