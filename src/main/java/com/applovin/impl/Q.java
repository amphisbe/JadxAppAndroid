package com.applovin.impl;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13440b;

    public /* synthetic */ Q(Object obj, int i7) {
        this.f13439a = i7;
        this.f13440b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13439a) {
            case 0:
                ((j1) this.f13440b).a(view);
                break;
            case 1:
                ((r1) this.f13440b).b(view);
                break;
            default:
                ((C1133z0) this.f13440b).a(view);
                break;
        }
    }
}
