package com.kwai.network.a;

import com.kwai.network.a.aa;

/* JADX INFO: loaded from: classes3.dex */
public final class s9 extends gh {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final /* synthetic */ aa.a f23246g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(String str, int i7, aa.a aVar) {
        super(str, i7, 0, 4);
        this.f23246g0 = aVar;
    }

    @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
    public Object a(eh ehVar, Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        Object objA = aa.a(aa.this, str, false, 2);
        return objA != null ? objA : "";
    }
}
