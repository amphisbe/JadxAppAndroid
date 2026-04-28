package Q2;

import K2.v;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.N;
import java.util.HashMap;
import java.util.Map;
import r6.C4350b;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Handler.Callback {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4350b f6671g = new C4350b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.k f6672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6673b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6674c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f6675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4350b f6676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f6677f;

    public j(Z6.a aVar) {
        new Bundle();
        this.f6676e = f6671g;
        this.f6675d = new Handler(Looper.getMainLooper(), this);
        this.f6677f = (v.f4667h && v.f4666g) ? ((Map) aVar.f8862b).containsKey(com.bumptech.glide.e.class) ? new d() : new Z5.e(12) : new N6.e(12);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final com.bumptech.glide.k b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = X2.m.f8308a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof N) {
                return c((N) context);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return b(activity.getApplicationContext());
                }
                if (activity instanceof N) {
                    return c((N) activity);
                }
                if (activity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                this.f6677f.getClass();
                FragmentManager fragmentManager = activity.getFragmentManager();
                Activity activityA = a(activity);
                boolean z3 = activityA == null || !activityA.isFinishing();
                i iVarD = d(fragmentManager);
                com.bumptech.glide.k kVar = iVarD.f6669d;
                if (kVar != null) {
                    return kVar;
                }
                com.bumptech.glide.b bVarB = com.bumptech.glide.b.b(activity);
                A4.i iVar = iVarD.f6667b;
                this.f6676e.getClass();
                com.bumptech.glide.k kVar2 = new com.bumptech.glide.k(bVarB, iVarD.f6666a, iVar, activity);
                if (z3) {
                    kVar2.onStart();
                }
                iVarD.f6669d = kVar2;
                return kVar2;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f6672a == null) {
            synchronized (this) {
                try {
                    if (this.f6672a == null) {
                        com.bumptech.glide.b bVarB2 = com.bumptech.glide.b.b(context.getApplicationContext());
                        C4350b c4350b = this.f6676e;
                        C4350b c4350b2 = new C4350b();
                        Rb.c cVar = new Rb.c(12);
                        Context applicationContext = context.getApplicationContext();
                        c4350b.getClass();
                        this.f6672a = new com.bumptech.glide.k(bVarB2, c4350b2, cVar, applicationContext);
                    }
                } finally {
                }
            }
        }
        return this.f6672a;
    }

    public final com.bumptech.glide.k c(N n10) {
        char[] cArr = X2.m.f8308a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return b(n10.getApplicationContext());
        }
        if (n10.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f6677f.getClass();
        AbstractC0766i0 supportFragmentManager = n10.getSupportFragmentManager();
        Activity activityA = a(n10);
        boolean z3 = activityA == null || !activityA.isFinishing();
        l lVarE = e(supportFragmentManager);
        com.bumptech.glide.k kVar = lVarE.f6681I;
        if (kVar != null) {
            return kVar;
        }
        com.bumptech.glide.b bVarB = com.bumptech.glide.b.b(n10);
        this.f6676e.getClass();
        com.bumptech.glide.k kVar2 = new com.bumptech.glide.k(bVarB, lVarE.f6678E, lVarE.f6679F, n10);
        if (z3) {
            kVar2.onStart();
        }
        lVarE.f6681I = kVar2;
        return kVar2;
    }

    public final i d(FragmentManager fragmentManager) {
        i iVar = (i) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (iVar != null) {
            return iVar;
        }
        HashMap map = this.f6673b;
        i iVar2 = (i) map.get(fragmentManager);
        if (iVar2 == null) {
            iVar2 = new i();
            map.put(fragmentManager, iVar2);
            fragmentManager.beginTransaction().add(iVar2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f6675d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return iVar2;
    }

    public final l e(AbstractC0766i0 abstractC0766i0) {
        l lVar = (l) abstractC0766i0.D("com.bumptech.glide.manager");
        if (lVar != null) {
            return lVar;
        }
        HashMap map = this.f6674c;
        l lVar2 = (l) map.get(abstractC0766i0);
        if (lVar2 == null) {
            lVar2 = new l();
            map.put(abstractC0766i0, lVar2);
            C0749a c0749a = new C0749a(abstractC0766i0);
            c0749a.c(0, lVar2, "com.bumptech.glide.manager", 1);
            c0749a.h(true, true);
            this.f6675d.obtainMessage(2, abstractC0766i0).sendToTarget();
        }
        return lVar2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object objRemove;
        Object obj2;
        Object obj3;
        int i7 = message.what;
        boolean z3 = true;
        if (i7 == 1) {
            obj = (FragmentManager) message.obj;
            objRemove = this.f6673b.remove(obj);
        } else {
            if (i7 != 2) {
                obj3 = null;
                z3 = false;
                obj2 = null;
                if (z3 && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z3;
            }
            obj = (AbstractC0766i0) message.obj;
            objRemove = this.f6674c.remove(obj);
        }
        Object obj4 = objRemove;
        obj2 = obj;
        obj3 = obj4;
        if (z3) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z3;
    }
}
