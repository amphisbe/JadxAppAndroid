package com.kwai.network.a;

import com.kwai.network.a.cl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class li implements cl.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<cl.f> f22649a = new ArrayList();

    @Override // com.kwai.network.a.cl.f
    public void a(cl clVar, int i7, int i9) {
        Iterator<cl.f> it = this.f22649a.iterator();
        while (it.hasNext()) {
            it.next().a(clVar, i7, i9);
        }
    }
}
