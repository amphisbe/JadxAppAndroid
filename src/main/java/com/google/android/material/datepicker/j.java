package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f20216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f20217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f20218c;

    public j(l lVar, s sVar, MaterialButton materialButton) {
        this.f20218c = lVar;
        this.f20216a = sVar;
        this.f20217b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i7) {
        if (i7 == 0) {
            recyclerView.announceForAccessibility(this.f20217b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i7, int i9) {
        l lVar = this.f20218c;
        int iFindFirstVisibleItemPosition = i7 < 0 ? ((LinearLayoutManager) lVar.f20226L.getLayoutManager()).findFirstVisibleItemPosition() : ((LinearLayoutManager) lVar.f20226L.getLayoutManager()).findLastVisibleItemPosition();
        b bVar = this.f20216a.f20272i;
        Calendar calendarB = x.b(bVar.f20197a.f20256a);
        calendarB.add(2, iFindFirstVisibleItemPosition);
        lVar.H = new o(calendarB);
        Calendar calendarB2 = x.b(bVar.f20197a.f20256a);
        calendarB2.add(2, iFindFirstVisibleItemPosition);
        calendarB2.set(5, 1);
        Calendar calendarB3 = x.b(calendarB2);
        calendarB3.get(2);
        calendarB3.get(1);
        calendarB3.getMaximum(7);
        calendarB3.getActualMaximum(5);
        calendarB3.getTimeInMillis();
        this.f20217b.setText(x.a("yMMMM", Locale.getDefault()).format(new Date(calendarB3.getTimeInMillis())));
    }
}
