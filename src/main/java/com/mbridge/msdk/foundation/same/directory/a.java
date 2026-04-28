package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f25517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f25519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f25520d;

    public void a(c cVar, String str) {
        a aVar = new a();
        aVar.a(cVar);
        aVar.a(str);
        a(aVar);
    }

    public String b() {
        return this.f25518b;
    }

    public a c() {
        return this.f25519c;
    }

    public c d() {
        return this.f25520d;
    }

    public void b(a aVar) {
        this.f25519c = aVar;
    }

    public void a(a aVar) {
        if (this.f25517a == null) {
            this.f25517a = new ArrayList();
        }
        aVar.b(this);
        this.f25517a.add(aVar);
    }

    public void a(List<a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public List<a> a() {
        return this.f25517a;
    }

    public void a(String str) {
        this.f25518b = str;
    }

    public void a(c cVar) {
        this.f25520d = cVar;
    }
}
