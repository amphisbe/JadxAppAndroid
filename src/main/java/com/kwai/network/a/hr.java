package com.kwai.network.a;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class hr extends jr {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f22320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ir f22321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(ir irVar, String str, List list) {
        super(str);
        this.f22321d = irVar;
        this.f22320c = list;
    }

    @Override // com.kwai.network.a.jr
    public void a(int i7, String str) {
        fr frVar = ir.f22385a;
        frVar.f22105a.addAll(this.f22320c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.jr
    public void a() {
        fr frVar = ir.f22385a;
        if (frVar.b() > 0) {
            ir irVar = this.f22321d;
            List<Object> listA = frVar.a(10);
            irVar.getClass();
            new hr(irVar, w5.f23570e, listA).a(listA);
        }
    }
}
