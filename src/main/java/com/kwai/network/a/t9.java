package com.kwai.network.a;

import com.kwai.network.a.aa;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class t9 extends gh {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final /* synthetic */ aa.a f23294g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(String str, int i7, aa.a aVar) {
        super(str, i7, 0, 4);
        this.f23294g0 = aVar;
    }

    @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
    public Object a(eh ehVar, Object obj, Object obj2) throws JSONException {
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (str2 == null) {
            str2 = "";
        }
        aa aaVar = aa.this;
        aaVar.getClass();
        gc.a("ConditionScript", str.concat(" find value is start"));
        Object obj3 = aaVar.f21728c;
        Object objB = obj3 != null ? u8.b(obj3, str) : null;
        String string = objB != null ? objB.toString() : null;
        JSONObject jSONObject = aaVar.f21726a;
        if (string == null) {
            string = "";
        }
        jSONObject.put(str2, string);
        gc.a("ConditionScript", str + " find value is " + objB);
        return objB != null ? objB : "";
    }
}
