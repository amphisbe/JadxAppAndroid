package com.kwai.network.a;

import com.kwai.network.a.aa;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class w9 extends gh {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final /* synthetic */ aa.a f23593g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(String str, int i7, aa.a aVar) {
        super(str, i7, 0, 4);
        this.f23593g0 = aVar;
    }

    @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
    public Object a(eh ehVar, Object obj, Object obj2) throws JSONException {
        CheckPointRuleMap checkPointRuleMap;
        aa aaVar = aa.this;
        aaVar.getClass();
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (str == null) {
            str = "";
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str2 = (String) obj;
        String str3 = str2 != null ? str2 : "";
        int i7 = 1;
        Object objA = aaVar.a(str3, true);
        if (!aaVar.a(objA)) {
            HashMap<String, CheckPointRuleMap> map = aaVar.f21729d;
            if (map != null && (checkPointRuleMap = map.get(str)) != null) {
                Intrinsics.checkNotNullExpressionValue(checkPointRuleMap, "mCommonRules?.get(rule) ?: return RESULT_MISMATCH");
                gc.a("ConditionScript", "start parseData");
                u8.a(aaVar.f21726a, q9.a(new q9(aaVar.f21730e, aaVar.f21729d), objA, checkPointRuleMap, null, 4));
                gc.a("ConditionScript", "end parseData");
            }
            i7 = 0;
        }
        return Integer.valueOf(i7);
    }
}
