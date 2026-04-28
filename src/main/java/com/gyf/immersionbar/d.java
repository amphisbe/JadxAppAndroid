package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import com.formal.shortsky.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f20711d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f20712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f20713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f20714c;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        ArrayList arrayList;
        int i7;
        int i9;
        super.onChange(z3);
        Application application = this.f20713b;
        if (application == null || application.getContentResolver() == null || (arrayList = this.f20712a) == null || arrayList.isEmpty()) {
            return;
        }
        int i10 = Settings.System.getInt(this.f20713b.getContentResolver(), "navigationbar_is_min", 0);
        for (h hVar : this.f20712a) {
            boolean z7 = i10 == 0;
            View viewFindViewById = hVar.f20725c.findViewById(R.id.immersion_navigation_bar_view);
            if (viewFindViewById != null) {
                hVar.f20731i = new a(hVar.f20723a);
                hVar.f20726d.getPaddingBottom();
                hVar.f20726d.getPaddingRight();
                if (z7) {
                    viewFindViewById.setVisibility(0);
                    if (!h.a(hVar.f20725c.findViewById(android.R.id.content))) {
                        if (hVar.j == 0) {
                            hVar.j = hVar.f20731i.f20697c;
                        }
                        if (hVar.k == 0) {
                            hVar.k = hVar.f20731i.f20698d;
                        }
                        hVar.f20730h.getClass();
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        if (hVar.f20731i.c()) {
                            layoutParams.gravity = 80;
                            layoutParams.height = hVar.j;
                            hVar.f20730h.getClass();
                            i9 = hVar.j;
                            i7 = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            layoutParams.width = hVar.k;
                            hVar.f20730h.getClass();
                            i7 = hVar.k;
                            i9 = 0;
                        }
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                    hVar.g(hVar.f20726d.getPaddingTop(), i7, i9);
                } else {
                    viewFindViewById.setVisibility(8);
                }
                i9 = 0;
                i7 = 0;
                hVar.g(hVar.f20726d.getPaddingTop(), i7, i9);
            }
        }
    }
}
