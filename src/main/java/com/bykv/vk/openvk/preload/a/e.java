package com.bykv.vk.openvk.preload.a;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16881g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.c f16875a = com.bykv.vk.openvk.preload.a.b.c.f16788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f16876b = q.f16888a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f16877c = b.f16651a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Type, f<?>> f16878d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<s> f16879e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<s> f16880f = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16882h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16883i = 2;
    private boolean j = true;

    public final e a(Type type, Object obj) {
        com.bykv.vk.openvk.preload.falconx.a.a.a(true);
        this.f16879e.add(com.bykv.vk.openvk.preload.a.b.a.m.a(com.bykv.vk.openvk.preload.a.c.a.a(type), (r) obj));
        return this;
    }

    public final d a() {
        a aVar;
        a aVar2;
        a aVar3;
        ArrayList arrayList = new ArrayList(this.f16880f.size() + this.f16879e.size() + 3);
        arrayList.addAll(this.f16879e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f16880f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        String str = this.f16881g;
        int i7 = this.f16882h;
        int i9 = this.f16883i;
        if (str != null && !"".equals(str.trim())) {
            aVar = new a(Date.class, str);
            aVar2 = new a(Timestamp.class, str);
            aVar3 = new a(java.sql.Date.class, str);
        } else {
            if (i7 != 2 && i9 != 2) {
                a aVar4 = new a(Date.class, i7, i9);
                a aVar5 = new a(Timestamp.class, i7, i9);
                a aVar6 = new a(java.sql.Date.class, i7, i9);
                aVar = aVar4;
                aVar2 = aVar5;
                aVar3 = aVar6;
            }
            return new d(this.f16875a, this.f16877c, this.f16878d, this.j, this.f16876b, arrayList);
        }
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Date.class, aVar));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Timestamp.class, aVar2));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(java.sql.Date.class, aVar3));
        return new d(this.f16875a, this.f16877c, this.f16878d, this.j, this.f16876b, arrayList);
    }
}
