package com.gyf.immersionbar;

import C1.p;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.N;
import java.util.HashMap;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20738a = h.class.getName().concat(".");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f20740c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f20741d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f20742e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f20743f = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f20739b = new Handler(Looper.getMainLooper(), this);

    public final h a(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("activity is null");
        }
        StringBuilder sbB = AbstractC4428f.b(this.f20738a + activity.getClass().getName());
        sbB.append(System.identityHashCode(activity));
        sbB.append(".tag.notOnly.");
        String string = sbB.toString();
        if (activity instanceof N) {
            o oVarB = b(((N) activity).getSupportFragmentManager(), string);
            if (oVarB.f20744E == null) {
                oVarB.f20744E = new p(activity);
            }
            return (h) oVarB.f20744E.f781b;
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        l lVar = (l) fragmentManager.findFragmentByTag(string);
        Handler handler = this.f20739b;
        if (lVar == null) {
            HashMap map = this.f20740c;
            l lVar2 = (l) map.get(fragmentManager);
            if (lVar2 == null) {
                for (Fragment fragment : fragmentManager.getFragments()) {
                    if (fragment instanceof l) {
                        String tag = fragment.getTag();
                        if (tag == null) {
                            fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                        } else if (tag.contains(".tag.notOnly.")) {
                            fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                        }
                    }
                }
                l lVar3 = new l();
                map.put(fragmentManager, lVar3);
                fragmentManager.beginTransaction().add(lVar3, string).commitAllowingStateLoss();
                handler.obtainMessage(1, fragmentManager).sendToTarget();
                lVar = lVar3;
            } else {
                lVar = lVar2;
            }
        }
        if (lVar.f20736a == null) {
            lVar.f20736a = new p(activity);
        }
        return (h) lVar.f20736a.f781b;
    }

    public final o b(AbstractC0766i0 abstractC0766i0, String str) {
        o oVar = (o) abstractC0766i0.D(str);
        Handler handler = this.f20739b;
        if (oVar != null) {
            return oVar;
        }
        HashMap map = this.f20741d;
        o oVar2 = (o) map.get(abstractC0766i0);
        if (oVar2 == null) {
            for (androidx.fragment.app.Fragment fragment : abstractC0766i0.f10049c.f()) {
                if (fragment instanceof o) {
                    String tag = fragment.getTag();
                    if (tag == null) {
                        C0749a c0749a = new C0749a(abstractC0766i0);
                        c0749a.j(fragment);
                        c0749a.h(true, true);
                    } else if (tag.contains(".tag.notOnly.")) {
                        C0749a c0749a2 = new C0749a(abstractC0766i0);
                        c0749a2.j(fragment);
                        c0749a2.h(true, true);
                    }
                }
            }
            oVar2 = new o();
            map.put(abstractC0766i0, oVar2);
            C0749a c0749a3 = new C0749a(abstractC0766i0);
            c0749a3.c(0, oVar2, str, 1);
            c0749a3.h(true, true);
            handler.obtainMessage(2, abstractC0766i0).sendToTarget();
        }
        return oVar2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == 1) {
            this.f20740c.remove((FragmentManager) message.obj);
            return true;
        }
        if (i7 == 2) {
            this.f20741d.remove((AbstractC0766i0) message.obj);
            return true;
        }
        if (i7 == 3) {
            this.f20742e.remove((String) message.obj);
            return true;
        }
        if (i7 != 4) {
            return false;
        }
        this.f20743f.remove((String) message.obj);
        return true;
    }
}
