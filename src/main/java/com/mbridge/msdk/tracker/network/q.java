package com.mbridge.msdk.tracker.network;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f28931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<g> f28932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28934f;

    public q(int i7, byte[] bArr, boolean z3, long j, List<g> list) {
        this(i7, bArr, a(list), list, z3, j);
    }

    private static Map<String, String> a(List<g> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (g gVar : list) {
            treeMap.put(gVar.a(), gVar.b());
        }
        return treeMap;
    }

    private q(int i7, byte[] bArr, Map<String, String> map, List<g> list, boolean z3, long j) {
        this.f28929a = i7;
        this.f28930b = bArr;
        this.f28931c = map;
        if (list == null) {
            this.f28932d = null;
        } else {
            this.f28932d = Collections.unmodifiableList(list);
        }
        this.f28933e = z3;
        this.f28934f = j;
    }
}
