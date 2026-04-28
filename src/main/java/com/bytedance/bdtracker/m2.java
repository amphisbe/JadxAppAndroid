package com.bytedance.bdtracker;

import J9.A;
import android.os.Handler;
import com.bytedance.applog.aggregation.Metrics;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n2 f17757a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var) {
        super(1);
        this.f17757a = n2Var;
    }

    @Override // W9.l
    public Object invoke(Object obj) {
        List<Metrics> list = (List) obj;
        Intrinsics.checkParameterIsNotNull(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Metrics metrics : list) {
            h4 h4Var = new h4();
            this.f17757a.f17816c.f17532n.a(this.f17757a.f17816c.f17524d, h4Var);
            h4Var.f17974o = metrics.toParams();
            arrayList.add(h4Var);
        }
        Handler handler = this.f17757a.f17814a;
        handler.sendMessage(handler.obtainMessage(1, arrayList));
        this.f17757a.f17814a.sendEmptyMessage(2);
        return A.f4453a;
    }
}
