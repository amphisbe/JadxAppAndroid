package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f20210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f20211b;

    public f(l lVar, s sVar) {
        this.f20211b = lVar;
        this.f20210a = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l lVar = this.f20211b;
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) lVar.f20226L.getLayoutManager()).findLastVisibleItemPosition() - 1;
        if (iFindLastVisibleItemPosition >= 0) {
            Calendar calendarB = x.b(this.f20210a.f20272i.f20197a.f20256a);
            calendarB.add(2, iFindLastVisibleItemPosition);
            lVar.d(new o(calendarB));
        }
    }
}
