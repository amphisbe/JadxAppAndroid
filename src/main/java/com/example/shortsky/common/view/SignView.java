package com.example.shortsky.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import b4.Q2;
import com.example.shortsky.model.SignModel;
import com.formal.shortsky.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import fc.a;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/example/shortsky/common/view/SignView;", "Landroid/widget/FrameLayout;", "", CampaignEx.JSON_KEY_TITLE, "LJ9/A;", "setTitle", "(Ljava/lang/String;)V", MimeTypes.BASE_TYPE_TEXT, "setBtnText", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBtnOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "Lcom/example/shortsky/model/SignModel;", "data", "setData", "(Ljava/util/List;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignView.kt\ncom/example/shortsky/common/view/SignView\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,131:1\n13#2,6:132\n1147#3,7:138\n1147#3,7:149\n470#4:145\n470#4:146\n470#4:147\n470#4:148\n470#4:156\n470#4:157\n257#5,6:158\n*S KotlinDebug\n*F\n+ 1 SignView.kt\ncom/example/shortsky/common/view/SignView\n*L\n32#1:132,6\n60#1:138,7\n90#1:149,7\n66#1:145\n75#1:146\n76#1:147\n84#1:148\n96#1:156\n104#1:157\n37#1:158,6\n*E\n"})
public final class SignView extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f19213c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q2 f19214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f19215b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(LayoutInflater.from(context), R.layout.sign_view, this, true);
        Intrinsics.checkNotNullExpressionValue(abstractC3574mC, "inflate(...)");
        Q2 q22 = (Q2) abstractC3574mC;
        this.f19214a = q22;
        RecyclerView rv = q22.f10937t;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.s(rv, 4, 6);
        a.m(rv, new W3.a(2));
        this.f19215b = a.C(rv, new B4.d(5));
    }

    public final void setBtnOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f19214a.f10936s.setOnClickListener(listener);
    }

    public final void setBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.f19214a.f10938u.setText(text);
    }

    public final void setData(List<SignModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f19215b.q(data);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f19214a.f10939v.setText(title);
    }
}
