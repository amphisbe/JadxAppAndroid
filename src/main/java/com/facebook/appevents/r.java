package com.facebook.appevents;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Serializable {
    private static final long serialVersionUID = 20160629001L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f19544a;

    public r() {
        this.f19544a = new HashMap();
    }

    private final Object writeReplace() throws ObjectStreamException {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            return new q(this.f19544a);
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final void a(b accessTokenAppIdPair, List appEvents) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            HashMap map = this.f19544a;
            if (!map.containsKey(accessTokenAppIdPair)) {
                map.put(accessTokenAppIdPair, K9.t.d1(appEvents));
                return;
            }
            List list = (List) map.get(accessTokenAppIdPair);
            if (list == null) {
                return;
            }
            list.addAll(appEvents);
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public r(HashMap appEventMap) {
        Intrinsics.checkNotNullParameter(appEventMap, "appEventMap");
        HashMap map = new HashMap();
        this.f19544a = map;
        map.putAll(appEventMap);
    }
}
