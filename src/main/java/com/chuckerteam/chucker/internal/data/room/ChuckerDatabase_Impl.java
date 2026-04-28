package com.chuckerteam.chucker.internal.data.room;

import C1.C0359e;
import C1.q;
import C1.y;
import G1.b;
import G1.d;
import S1.k;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;

/* JADX INFO: loaded from: classes2.dex */
public final class ChuckerDatabase_Impl extends ChuckerDatabase {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile C4015c f19131m;

    @Override // C1.v
    public final q d() {
        return new q(this, new HashMap(0), new HashMap(0), "transactions");
    }

    @Override // C1.v
    public final d e(C0359e c0359e) {
        y callback = new y(c0359e, new k(this), "ac72c06b37efb89e6417a7707016d4f5", "a70b1841a05694f746087779f5a5c887");
        Context context = c0359e.f755a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return c0359e.f757c.j(new b(context, c0359e.f756b, callback, false));
    }

    @Override // C1.v
    public final List f(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // C1.v
    public final Set h() {
        return new HashSet();
    }

    @Override // C1.v
    public final Map i() {
        HashMap map = new HashMap();
        map.put(C4015c.class, Collections.emptyList());
        return map;
    }

    @Override // com.chuckerteam.chucker.internal.data.room.ChuckerDatabase
    public final C4015c p() {
        C4015c c4015c;
        if (this.f19131m != null) {
            return this.f19131m;
        }
        synchronized (this) {
            try {
                if (this.f19131m == null) {
                    this.f19131m = new C4015c(this);
                }
                c4015c = this.f19131m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4015c;
    }
}
