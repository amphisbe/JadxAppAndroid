package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f20272i;
    public final h j;
    public final int k;

    public s(ContextThemeWrapper contextThemeWrapper, b bVar, h hVar) {
        o oVar = bVar.f20197a;
        o oVar2 = bVar.f20200d;
        if (oVar.f20256a.compareTo(oVar2.f20256a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (oVar2.f20256a.compareTo(bVar.f20198b.f20256a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.k = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * p.f20263d) + (m.n(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f20272i = bVar;
        this.j = hVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f20272i.f20203g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i7) {
        Calendar calendarB = x.b(this.f20272i.f20197a.f20256a);
        calendarB.add(2, i7);
        calendarB.set(5, 1);
        Calendar calendarB2 = x.b(calendarB);
        calendarB2.get(2);
        calendarB2.get(1);
        calendarB2.getMaximum(7);
        calendarB2.getActualMaximum(5);
        calendarB2.getTimeInMillis();
        return calendarB2.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        r rVar = (r) viewHolder;
        b bVar = this.f20272i;
        Calendar calendarB = x.b(bVar.f20197a.f20256a);
        calendarB.add(2, i7);
        o oVar = new o(calendarB);
        rVar.f20270t.setText(oVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) rVar.f20271u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !oVar.equals(materialCalendarGridView.a().f20265a)) {
            new p(oVar, bVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!m.n(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new r(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.k));
        return new r(linearLayout, true);
    }
}
