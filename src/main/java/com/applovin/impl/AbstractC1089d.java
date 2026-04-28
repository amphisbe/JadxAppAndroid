package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.applovin.adview.AppLovinFullscreenActivity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1089d {

    /* JADX INFO: renamed from: com.applovin.impl.d$a */
    public class a extends AbstractC1085b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f13773a = new WeakReference(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f13774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f13775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C1087c f13776d;

        public a(Class cls, b bVar, C1087c c1087c) {
            this.f13774b = cls;
            this.f13775c = bVar;
            this.f13776d = c1087c;
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (this.f13774b.isInstance(activity) && this.f13773a.get() == null) {
                this.f13773a = new WeakReference(activity);
                this.f13775c.a(activity);
            }
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f13774b.isInstance(activity) && !activity.isChangingConfigurations() && this.f13773a.get() == activity) {
                this.f13776d.b(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d$b */
    public interface b {
        void a(Activity activity);
    }

    public static void a(Context context, Class cls, C1087c c1087c, b bVar) {
        c1087c.a(new a(cls, bVar, c1087c));
        a(context, cls);
    }

    public static String b(AppLovinFullscreenActivity appLovinFullscreenActivity) {
        try {
            return appLovinFullscreenActivity.getPackageManager().getActivityInfo(new ComponentName(appLovinFullscreenActivity, appLovinFullscreenActivity.getClass()), 0).taskAffinity;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Context context, Class cls) {
        Intent intent = new Intent(context, (Class<?>) cls);
        if (!(context instanceof Activity)) {
            intent.setFlags(com.ss.ttm.player.C.ENCODING_PCM_MU_LAW);
        }
        context.startActivity(intent);
    }

    public static void a(boolean z3, Activity activity) {
        if (z3 && AbstractC1104k0.b()) {
            WindowInsetsController insetsController = activity.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsBehavior(2);
                insetsController.hide(WindowInsets.Type.systemBars());
                return;
            } else {
                activity.getWindow().getDecorView().setSystemUiVisibility(5894);
                return;
            }
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    public static boolean a(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isChangingConfigurations() || activity.isDestroyed();
    }

    public static Activity a(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static String a(AppLovinFullscreenActivity appLovinFullscreenActivity) {
        ComponentName componentName;
        if (!AbstractC1104k0.i()) {
            return null;
        }
        try {
            List<ActivityManager.AppTask> appTasks = ((ActivityManager) appLovinFullscreenActivity.getSystemService("activity")).getAppTasks();
            if (appTasks != null && !appTasks.isEmpty()) {
                Iterator<ActivityManager.AppTask> it = appTasks.iterator();
                while (it.hasNext()) {
                    ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                    ComponentName componentName2 = taskInfo.topActivity;
                    String name = appLovinFullscreenActivity.getClass().getName();
                    if (componentName2 != null && componentName2.getClassName().equals(name) && (componentName = taskInfo.baseActivity) != null) {
                        return appLovinFullscreenActivity.getPackageManager().getActivityInfo(componentName, 0).taskAffinity;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
