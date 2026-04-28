package com.applovin.impl;

import android.content.DialogInterface;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13431b;

    public /* synthetic */ O(Object obj, int i7) {
        this.f13430a = i7;
        this.f13431b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f13430a) {
            case 0:
                ((f3) this.f13431b).a(dialogInterface, i7);
                break;
            default:
                C1114p0.b((Uri) this.f13431b, dialogInterface, i7);
                break;
        }
    }
}
