package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f20276i;

    public z(l lVar) {
        this.f20276i = lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f20276i.f20222G.f20202f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        y yVar = (y) viewHolder;
        l lVar = this.f20276i;
        int i9 = lVar.f20222G.f20197a.f20258c + i7;
        yVar.f20275t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i9)));
        TextView textView = yVar.f20275t;
        Context context = textView.getContext();
        textView.setContentDescription(x.c().get(1) == i9 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i9)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i9)));
        c cVar = lVar.f20224J;
        if (x.c().get(1) == i9) {
            N6.e eVar = cVar.f20205b;
        } else {
            N6.e eVar2 = cVar.f20204a;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new y((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
