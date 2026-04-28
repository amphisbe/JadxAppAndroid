package com.facebook.ads.redexgen.core;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC1968Xb implements DialogInterface.OnClickListener {
    public final /* synthetic */ C1750Om A00;

    public DialogInterfaceOnClickListenerC1968Xb(C1750Om c1750Om) {
        this.A00 = c1750Om;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        dialogInterface.cancel();
    }
}
