package com.bytedance.bdtracker;

import com.bytedance.bdtracker.b;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b.d {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f17422a;

        public a(c cVar, d dVar) {
            this.f17422a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = this.f17422a;
            q1 q1Var = dVar.b("getConfig") ? null : dVar.f17474q.f17525e;
            if (q1Var == null || q1Var.f17894r || q1Var.f17884f.getBoolean("enter_background_not_send", false)) {
                return;
            }
            this.f17422a.flush();
        }
    }

    @Override // com.bytedance.bdtracker.b.d
    public void a(d dVar) {
        x.f18048a.execute(new a(this, dVar));
    }
}
