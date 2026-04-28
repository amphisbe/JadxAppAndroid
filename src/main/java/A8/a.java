package A8;

import M4.l;
import com.bytedance.applog.IDataObserver;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements IDataObserver {
    @Override // com.bytedance.applog.IDataObserver
    public final void onAbVidsChange(String str, String str2) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onIdLoaded(String str, String str2, String str3) {
        StringBuilder sbQ = Z1.a.q("getDeviceID addDataObserver,onIdLoaded:", str, ",s1:", str2, ",s2:");
        sbQ.append(str3);
        l.r(sbQ.toString());
        b.c();
        b.d();
        b.e();
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteAbConfigGet(boolean z3, JSONObject jSONObject) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteConfigGet(boolean z3, JSONObject jSONObject) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteIdGet(boolean z3, String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder sbQ = Z1.a.q("getDeviceID addDataObserver,onRemoteIdGet:", str, ",s1:", str2, ",s2:");
        sbQ.append(str3);
        l.r(sbQ.toString());
        b.c();
        b.d();
        b.e();
    }
}
