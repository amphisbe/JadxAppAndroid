package com.kwai.network.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class df<V, O> implements cf<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<yg<V>> f21952a;

    public df(V v10) {
        this(Collections.singletonList(new yg(v10)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f21952a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f21952a.toArray()));
        }
        return sb2.toString();
    }

    public df(List<yg<V>> list) {
        this.f21952a = list;
    }
}
