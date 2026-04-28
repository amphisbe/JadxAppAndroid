package com.kwai.network.a;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<qd<pf, Path>> f23637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<qd<Integer, Integer>> f23638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<kf> f23639c;

    public wd(List<kf> list) {
        this.f23639c = list;
        this.f23637a = new ArrayList(list.size());
        this.f23638b = new ArrayList(list.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f23637a.add(list.get(i7).a().a());
            this.f23638b.add(list.get(i7).b().a());
        }
    }

    public List<qd<pf, Path>> a() {
        return this.f23637a;
    }

    public List<qd<Integer, Integer>> b() {
        return this.f23638b;
    }
}
