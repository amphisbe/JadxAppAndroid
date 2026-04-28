package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public class j3 extends a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k3 f22408a;

    public j3(k3 k3Var) {
        this.f22408a = k3Var;
    }

    @Override // com.kwai.network.a.a7
    public void a() {
        k3 k3Var = this.f22408a;
        if (k3Var.f22483b == null) {
            return;
        }
        ConcurrentLinkedQueue<m3> concurrentLinkedQueue = k3Var.f22482a;
        while (true) {
            m3 m3VarPoll = concurrentLinkedQueue.poll();
            if (m3VarPoll == null) {
                return;
            }
            n9 n9Var = this.f22408a.f22483b;
            float f5 = m3VarPoll.k;
            String str = m3VarPoll.f22683a;
            String string = m3VarPoll.toString();
            n9Var.getClass();
            d0 d0Var = (d0) ServiceManager.get(d0.class);
            if (d0Var != null && m9.a(f5)) {
                d0Var.a(str, string);
            }
            concurrentLinkedQueue = this.f22408a.f22482a;
        }
    }
}
