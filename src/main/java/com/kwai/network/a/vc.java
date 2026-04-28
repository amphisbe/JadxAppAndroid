package com.kwai.network.a;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class vc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wc f23479a;

    public vc(wc wcVar) {
        this.f23479a = wcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        if (this.f23479a.f23634f == null || this.f23479a.f23633e.isCancelled()) {
            return;
        }
        uc<T> ucVar = this.f23479a.f23634f;
        V v10 = ucVar.f23391a;
        if (v10 != 0) {
            wc wcVar = this.f23479a;
            wcVar.getClass();
            Iterator it = new ArrayList(wcVar.f23630b).iterator();
            while (it.hasNext()) {
                ((rc) it.next()).a(v10);
            }
            return;
        }
        wc wcVar2 = this.f23479a;
        Throwable th = ucVar.f23392b;
        wcVar2.getClass();
        ArrayList arrayList = new ArrayList(wcVar2.f23631c);
        if (arrayList.isEmpty()) {
            Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added.", th);
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((rc) it2.next()).a(th);
        }
    }
}
