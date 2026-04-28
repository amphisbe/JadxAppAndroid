package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a7 implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            y yVar = (y) ServiceManager.get(y.class);
            if (yVar != null) {
                yVar.a(th);
            }
        }
    }
}
