package P7;

import A0.e;
import B7.c;
import F2.f;
import S3.b;
import S7.h;
import a.AbstractC0687a;
import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import r6.C4350b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f6379a = new e();

    public static void a(Context context) {
        e eVar = f6379a;
        Context applicationContext = context.getApplicationContext();
        b.b(applicationContext, "Application Context cannot be null");
        if (eVar.f27a) {
            return;
        }
        eVar.f27a = true;
        f fVarC = f.c();
        Object obj = fVarC.f2916c;
        fVarC.f2917d = new H7.a(new Handler(), applicationContext, new C4350b(), fVarC);
        S7.b bVar = S7.b.f7317e;
        boolean z3 = applicationContext instanceof Application;
        if (z3) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(bVar);
        }
        AbstractC0687a.f9041a = (UiModeManager) applicationContext.getSystemService("uimode");
        WindowManager windowManager = V7.b.f7954a;
        V7.b.f7956c = applicationContext.getResources().getDisplayMetrics().density;
        V7.b.f7954a = (WindowManager) applicationContext.getSystemService("window");
        applicationContext.registerReceiver(new c(3), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        S7.f.f7322b.f7323a = applicationContext.getApplicationContext();
        S7.a aVar = S7.a.f7311f;
        if (!aVar.f7314c) {
            I7.e eVar2 = aVar.f7315d;
            eVar2.getClass();
            if (z3) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(eVar2);
            }
            eVar2.f4088d = aVar;
            eVar2.f4086b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            eVar2.f4087c = runningAppProcessInfo.importance == 100;
            aVar.f7316e = eVar2.f4087c;
            aVar.f7314c = true;
        }
        h.f7325d.f7326a = new WeakReference(applicationContext);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        applicationContext.registerReceiver(new c(2), intentFilter);
    }
}
