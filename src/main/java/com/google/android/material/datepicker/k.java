package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f20219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f20220b;

    public k(l lVar, s sVar) {
        this.f20220b = lVar;
        this.f20219a = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l lVar = this.f20220b;
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) lVar.f20226L.getLayoutManager()).findFirstVisibleItemPosition() + 1;
        if (iFindFirstVisibleItemPosition < lVar.f20226L.getAdapter().getItemCount()) {
            Calendar calendarB = x.b(this.f20219a.f20272i.f20197a.f20256a);
            calendarB.add(2, iFindFirstVisibleItemPosition);
            lVar.d(new o(calendarB));
        }
    }
}
