package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f20268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f20269b;

    public q(s sVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f20269b = sVar;
        this.f20268a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f20268a;
        p pVarA = materialCalendarGridView.a();
        if (i7 < pVarA.a() || i7 > pVarA.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i7).longValue() >= this.f20269b.j.f20214a.f20222G.f20199c.f20206a) {
            throw null;
        }
    }
}
