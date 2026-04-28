package com.kwai.network.a;

import com.kwai.network.a.aa;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class v9 extends gh {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final /* synthetic */ aa.a f23470g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(String str, int i7, aa.a aVar) {
        super(str, i7, 0, 4);
        this.f23470g0 = aVar;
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
        String string = obj2 != null ? obj2.toString() : null;
        if (string == null) {
            string = "";
        }
        aa aaVar = aa.this;
        Object objA = aaVar.a(string, false);
        String string2 = objA != null ? objA.toString() : null;
        aaVar.f21726a.put(str, string2 != null ? string2 : "");
        StringBuilder sb2 = new StringBuilder("key: ");
        sb2.append(str);
        return com.mbridge.msdk.video.bt.component.e.i(sb2, " value: ", string);
    }
}
