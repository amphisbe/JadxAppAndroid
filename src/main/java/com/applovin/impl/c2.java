package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f13733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlertDialog f13734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f13735d;

    public interface a {
        void a();

        void b();
    }

    public c2(Activity activity, com.applovin.impl.sdk.k kVar) {
        this.f13732a = kVar;
        this.f13733b = activity;
    }

    public void e() {
        this.f13733b.runOnUiThread(new K(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i7) {
        this.f13735d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        AlertDialog alertDialog = this.f13734c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        final int i7 = 0;
        final int i9 = 1;
        this.f13734c = new AlertDialog.Builder(this.f13733b).setTitle((CharSequence) this.f13732a.a(l4.f14455c1)).setMessage((CharSequence) this.f13732a.a(l4.f14462d1)).setCancelable(false).setPositiveButton((CharSequence) this.f13732a.a(l4.f14477f1), new DialogInterface.OnClickListener(this) { // from class: com.applovin.impl.J

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c2 f13415b;

            {
                this.f13415b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                switch (i7) {
                    case 0:
                        this.f13415b.a(dialogInterface, i10);
                        break;
                    default:
                        this.f13415b.b(dialogInterface, i10);
                        break;
                }
            }
        }).setNegativeButton((CharSequence) this.f13732a.a(l4.f14470e1), new DialogInterface.OnClickListener(this) { // from class: com.applovin.impl.J

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c2 f13415b;

            {
                this.f13415b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                switch (i9) {
                    case 0:
                        this.f13415b.a(dialogInterface, i10);
                        break;
                    default:
                        this.f13415b.b(dialogInterface, i10);
                        break;
                }
            }
        }).show();
    }

    public void a(a aVar) {
        this.f13735d = aVar;
    }

    public void a() {
        this.f13733b.runOnUiThread(new K(this, 0));
    }

    public boolean b() {
        AlertDialog alertDialog = this.f13734c;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i7) {
        this.f13735d.b();
    }
}
