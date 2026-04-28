package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.ss.ttm.player.C;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static ZAy ZAy;

    public interface ZAy {
        ExecutorService getAsyncStartActivityThreadPool();

        boolean isEnableAsyncStartActivity();

        boolean isStartActivityBySubThread();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.ed$ed, reason: collision with other inner class name */
    public interface InterfaceC0090ed {
        void ZAy();

        void ZAy(Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean JXf(Context context, Intent intent, InterfaceC0090ed interfaceC0090ed) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(C.ENCODING_PCM_MU_LAW);
                }
                context.startActivity(intent);
                if (interfaceC0090ed == null) {
                    return true;
                }
                interfaceC0090ed.ZAy();
                return true;
            } catch (Throwable th) {
                if (interfaceC0090ed != null) {
                    interfaceC0090ed.ZAy(th);
                }
            }
        }
        return false;
    }

    public static void ZAy(ZAy zAy) {
        ZAy = zAy;
    }

    public static void ZAy(final Context context, final Intent intent, final InterfaceC0090ed interfaceC0090ed) {
        ExecutorService asyncStartActivityThreadPool;
        ZAy zAy = ZAy;
        if (zAy == null || !zAy.isStartActivityBySubThread() || (asyncStartActivityThreadPool = ZAy.getAsyncStartActivityThreadPool()) == null) {
            JXf(context, intent, interfaceC0090ed);
        } else {
            asyncStartActivityThreadPool.execute(new com.bytedance.sdk.component.CjQ.CjQ("startAct") { // from class: com.bytedance.sdk.component.utils.ed.1
                @Override // java.lang.Runnable
                public void run() {
                    ed.JXf(context, intent, interfaceC0090ed);
                }
            });
        }
    }

    public static boolean ZAy(final Context context, final Intent intent, final InterfaceC0090ed interfaceC0090ed, boolean z3) {
        ZAy zAy;
        ExecutorService asyncStartActivityThreadPool;
        if (z3 && (zAy = ZAy) != null && zAy.isEnableAsyncStartActivity() && (asyncStartActivityThreadPool = ZAy.getAsyncStartActivityThreadPool()) != null) {
            asyncStartActivityThreadPool.execute(new com.bytedance.sdk.component.CjQ.CjQ("startAct") { // from class: com.bytedance.sdk.component.utils.ed.2
                @Override // java.lang.Runnable
                public void run() {
                    ed.JXf(context, intent, interfaceC0090ed);
                }
            });
            return true;
        }
        return JXf(context, intent, interfaceC0090ed);
    }

    public static Activity ZAy(View view) {
        View viewFindViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (viewFindViewById = rootView.findViewById(R.id.content)) == null || (context = viewFindViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }
}
