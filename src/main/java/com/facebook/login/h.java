package com.facebook.login;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19839b;

    public /* synthetic */ h(Object obj, int i7) {
        this.f19838a = i7;
        this.f19839b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f19838a) {
            case 0:
                k this$0 = (k) this.f19839b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                View viewF = this$0.f(false);
                Dialog dialog = this$0.getDialog();
                if (dialog != null) {
                    dialog.setContentView(viewF);
                }
                r rVar = this$0.f19856O;
                if (rVar != null) {
                    this$0.r(rVar);
                    break;
                }
                break;
            case 1:
                NativeAdPresenter.m230showGdpr$lambda8((NativeAdPresenter) this.f19839b, dialogInterface, i7);
                break;
            default:
                W9.a aVar = (W9.a) this.f19839b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
        }
    }
}
