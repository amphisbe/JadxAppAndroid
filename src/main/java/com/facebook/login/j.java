package com.facebook.login;

import Za.O;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.N;
import androidx.view.LifecycleOwner;
import com.formal.shortsky.R;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import r8.AbstractC4353b;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19845a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LifecycleOwner f19846b;

    public /* synthetic */ j(Context context, int i7) {
        super(context, i7);
    }

    public void a() {
        ((t8.f) this.f19846b).f37475a.getClass();
        ((t8.f) this.f19846b).f37475a.getClass();
        int i7 = AbstractC4353b.f36979d;
        if (i7 != 0) {
            View decorView = getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(i7 > 0 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            Window window = getWindow();
            ((t8.f) this.f19846b).f37475a.getClass();
            window.setStatusBarColor(0);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        switch (this.f19845a) {
            case 0:
                ((k) this.f19846b).getClass();
                super.onBackPressed();
                break;
            default:
                super.onBackPressed();
                break;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        t8.f fVar;
        O o9;
        switch (this.f19845a) {
            case 1:
                super.onCreate(bundle);
                if (getWindow() != null && (fVar = (t8.f) this.f19846b) != null && (o9 = fVar.f37475a) != null) {
                    o9.getClass();
                    getWindow().getDecorView().setPadding(0, 0, 0, 0);
                    getWindow().getAttributes().format = -2;
                    getWindow().setFlags(16777216, 16777216);
                    getWindow().setSoftInputMode(16);
                    getWindow().setLayout(-1, -1);
                    getWindow().getDecorView().setSystemUiVisibility(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER);
                    getWindow().setBackgroundDrawable(null);
                    WindowManager.LayoutParams attributes = getWindow().getAttributes();
                    attributes.flags &= -201326593;
                    getWindow().setAttributes(attributes);
                    getWindow().setStatusBarColor(0);
                    ((t8.f) this.f19846b).f37475a.getClass();
                    int i7 = AbstractC4353b.f36976a;
                    getWindow().addFlags(Integer.MIN_VALUE);
                    ((t8.f) this.f19846b).f37475a.getClass();
                    ((t8.f) this.f19846b).f37475a.getClass();
                    a();
                    ((t8.f) this.f19846b).f37475a.getClass();
                    ((t8.f) this.f19846b).f37475a.getClass();
                    setContentView((t8.f) this.f19846b);
                    break;
                }
                break;
            default:
                super.onCreate(bundle);
                break;
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z3) {
        t8.f fVar;
        switch (this.f19845a) {
            case 1:
                super.onWindowFocusChanged(z3);
                a();
                ((t8.f) this.f19846b).f37475a.getClass();
                ((t8.f) this.f19846b).f37475a.getClass();
                int i7 = AbstractC4353b.f36976a;
                if (z3 && (fVar = (t8.f) this.f19846b) != null && fVar.f37483i && fVar.f37479e == 1) {
                    fVar.j();
                    w8.c.b((t8.f) this.f19846b);
                    break;
                }
                break;
            default:
                super.onWindowFocusChanged(z3);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, N n10) {
        super(n10, R.style.com_facebook_auth_dialog);
        this.f19846b = kVar;
    }
}
