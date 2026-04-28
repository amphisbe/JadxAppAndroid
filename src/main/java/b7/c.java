package B7;

import S7.h;
import a5.AbstractC0702b;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.appevents.i;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f557a;

    public /* synthetic */ c(int i7) {
        this.f557a = i7;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z3;
        boolean z7;
        boolean z10;
        boolean z11;
        switch (this.f557a) {
            case 0:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra == 0) {
                        AbstractC0702b.f9110a = 1;
                    } else if (intExtra == 1) {
                        AbstractC0702b.f9110a = 2;
                    }
                }
                break;
            case 1:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra2 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra2 == 0) {
                        i.f19516a = 1;
                    } else if (intExtra2 == 1) {
                        i.f19516a = 2;
                    }
                }
                break;
            case 2:
                boolean zEquals = intent.getAction().equals("android.intent.action.SCREEN_OFF");
                h hVar = h.f7325d;
                if (zEquals) {
                    z3 = hVar.f7328c;
                    z7 = true;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    z3 = hVar.f7328c;
                    z7 = false;
                }
                hVar.a(z7, z3);
                hVar.f7327b = z7;
                break;
            case 3:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra3 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra3 == 0) {
                        android.support.v4.media.session.a.f9203a = 1;
                    } else if (intExtra3 == 1) {
                        android.support.v4.media.session.a.f9203a = 2;
                    }
                }
                break;
            default:
                boolean zEquals2 = intent.getAction().equals("android.intent.action.SCREEN_OFF");
                y7.i iVar = y7.i.f39787d;
                if (zEquals2) {
                    z10 = iVar.f39790c;
                    z11 = true;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    z10 = iVar.f39790c;
                    z11 = false;
                }
                iVar.a(z11, z10);
                iVar.f39789b = z11;
                break;
        }
    }
}
