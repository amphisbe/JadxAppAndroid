package com.kwai.network.a;

import android.util.Log;
import com.kwai.network.a.v;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o<T extends v, R> implements t<T, R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<t<T, R>> f22875a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t<T, R> f22876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ps f22877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f22878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f22879e;

    public o(q qVar) {
        this.f22879e = qVar;
    }

    @Override // com.kwai.network.a.t
    public void a(ps context, p callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f22877c = context;
        a(this.f22875a.iterator(), context, callback);
    }

    public final void a(t<T, R> tVar) {
        if (tVar != null) {
            this.f22875a.add(tVar);
        }
    }

    public final void a(ps psVar, p pVar, Iterator it) {
        String strA = a();
        StringBuilder sb2 = new StringBuilder("doProcessing isMainThread:");
        sb2.append(this.f22879e != null ? Boolean.valueOf(g7.a()) : null);
        Log.d(strA, sb2.toString());
        t<T, R> tVar = this.f22876b;
        if (tVar != null) {
            tVar.a(psVar, new m(this, pVar, psVar, it));
        }
    }

    public final void a(Iterator it, ps psVar, p pVar) {
        if (!it.hasNext()) {
            ps psVar2 = this.f22877c;
            pVar.a(psVar2 != null ? psVar2.f23053a : null, null);
            os osVar = psVar.f23053a;
            if (osVar != null) {
                osVar.f22963a = null;
                osVar.f22964b = null;
            }
            this.f22875a.clear();
            return;
        }
        this.f22876b = (t) it.next();
        q qVar = this.f22879e;
        if (qVar != null) {
            n run = new n(this, psVar, pVar, it);
            Intrinsics.checkNotNullParameter(run, "run");
            if (g7.a()) {
                g7.f22144a.submit(new xr(run));
                return;
            } else {
                run.invoke();
                return;
            }
        }
        a(psVar, pVar, it);
    }

    @Override // com.kwai.network.a.t
    public String a() {
        Intrinsics.checkNotNullParameter("AdProcessChained", "$this$adProcessTagPrefix");
        return "AdProcess-AdProcessChained";
    }
}
