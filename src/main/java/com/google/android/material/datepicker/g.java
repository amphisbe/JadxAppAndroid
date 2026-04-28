package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f20213b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, Context context, int i7, int i9) {
        super(context, i7, false);
        this.f20213b = lVar;
        this.f20212a = i9;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        int i7 = this.f20212a;
        l lVar = this.f20213b;
        if (i7 == 0) {
            iArr[0] = lVar.f20226L.getWidth();
            iArr[1] = lVar.f20226L.getWidth();
        } else {
            iArr[0] = lVar.f20226L.getHeight();
            iArr[1] = lVar.f20226L.getHeight();
        }
    }
}
