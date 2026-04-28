package androidx.work;

import android.text.TextUtils;
import b2.RunnableC0839d;
import java.util.Collections;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public final void a(s sVar) {
        List listSingletonList = Collections.singletonList(sVar);
        S1.l lVar = (S1.l) this;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        S1.e eVar = new S1.e(lVar, listSingletonList);
        if (eVar.f7197f) {
            r.c().f(S1.e.f7192g, AbstractC4549a.g("Already enqueued work ids (", TextUtils.join(", ", eVar.f7195d), ")"), new Throwable[0]);
        } else {
            lVar.f7216d.p(new RunnableC0839d(eVar));
        }
    }
}
