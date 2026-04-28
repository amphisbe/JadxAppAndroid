package com.google.android.material.datepicker;

import M.AbstractC0561e0;
import M.N;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f20270t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final MaterialCalendarGridView f20271u;

    public r(LinearLayout linearLayout, boolean z3) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f20270t = textView;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        new N(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 2).i(textView, Boolean.TRUE);
        this.f20271u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z3) {
            return;
        }
        textView.setVisibility(8);
    }
}
