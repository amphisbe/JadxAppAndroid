package com.kwai.network.framework.adCommon.view;

import W9.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "LJ9/A;", "closeInvoke", "setOnCloseInvoke", "(LW9/a;)V", "Landroid/view/View;", "contentView", "initViews", "(Landroid/view/View;)V", "LW9/a;", "ivClose", "Landroid/view/View;", "Landroid/widget/TextView;", "tvDesc", "Landroid/widget/TextView;", "tvQuit", "adCommon_release"}, k = 1, mv = {1, 4, 1})
public final class DefaultEmptyView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f23947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f23948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23949c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.kwai_network_default_empty, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "this");
        View viewFindViewById = viewInflate.findViewById(R.id.kwai_network_tv_quit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "contentView.findViewById….id.kwai_network_tv_quit)");
        this.f23947a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.kwai_network_iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "contentView.findViewById…id.kwai_network_iv_close)");
        this.f23948b = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.kwai_network_tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "contentView.findViewById….id.kwai_network_tv_desc)");
        View view = this.f23947a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvQuit");
        }
        view.setOnClickListener(this);
        View view2 = this.f23948b;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        }
        view2.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a aVar = this.f23949c;
        if (aVar != null) {
        }
    }

    public final void setOnCloseInvoke(a closeInvoke) {
        this.f23949c = closeInvoke;
    }
}
