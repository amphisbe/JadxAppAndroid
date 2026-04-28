package com.mbridge.msdk.foundation.same.net.toolbox;

import com.mbridge.msdk.tracker.network.g;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f25589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<g> f25590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f25591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25592d;

    public a(int i7, byte[] bArr, List<g> list) {
        this(i7, bArr, a(list), list);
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

    private a(int i7, byte[] bArr, Map<String, String> map, List<g> list) {
        this.f25592d = i7;
        this.f25589a = bArr;
        this.f25591c = map;
        if (list == null) {
            this.f25590b = null;
        } else {
            this.f25590b = Collections.unmodifiableList(list);
        }
    }
}
