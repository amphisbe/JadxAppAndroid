package com.kwai.network.a;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class br extends jr {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f21846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cr f21847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(cr crVar, String str, List list) {
        super(str);
        this.f21847d = crVar;
        this.f21846c = list;
    }

    @Override // com.kwai.network.a.jr
    public void a(int i7, String str) {
        fr frVar = cr.f21894a;
        frVar.f22105a.addAll(this.f21846c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.jr
    public void a() {
        fr frVar = cr.f21894a;
        if (frVar.b() >= 10) {
            cr crVar = this.f21847d;
            List<Object> listA = frVar.a(10);
            crVar.getClass();
            new br(crVar, w5.f23569d, listA).a(listA);
        }
    }
}
