package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adCommon.constants.CleanablePaths;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import g8.EnumC3521a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public class ht extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002003;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "KSwitchInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("开关系统初始化异常。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        ServiceManager.register(e0.class, new ds());
        xo xoVar = xo.f23716b;
        xoVar.getClass();
        gc.d("AllianceSwitchConfigManager", "init ");
        String strA = k7.a(CleanablePaths.SharedPreferencePath.SP_SWITCH, "key_alliance_sp_switch_biz", "");
        gc.a("AllianceSwitchConfigManager", "readFromSP bizStr" + strA);
        if (!TextUtils.isEmpty(strA)) {
            List<String> arrayList = new ArrayList();
            if (!TextUtils.isEmpty(strA)) {
                try {
                    arrayList = C3139f.a(new JSONArray(strA));
                } catch (Throwable th) {
                    gc.a(th);
                }
            }
            if (!arrayList.isEmpty()) {
                for (String str : arrayList) {
                    AllianceSwitchModel.SwitchItemWrap switchItemWrap = new AllianceSwitchModel.SwitchItemWrap();
                    String strA2 = k7.a(CleanablePaths.SharedPreferencePath.SP_SWITCH, str, "");
                    if (TextUtils.isEmpty(strA2)) {
                        break;
                    }
                    gc.a("AllianceSwitchConfigManager", "readFromSP biz:" + str + " switchItemJson:" + strA2);
                    try {
                        JSONObject jSONObject = new JSONObject(strA2);
                        switchItemWrap.f24168a = jSONObject.optString("biz");
                        if (JSONObject.NULL.toString().equals(switchItemWrap.f24168a)) {
                            switchItemWrap.f24168a = "";
                        }
                        switchItemWrap.f24169b = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                                AllianceSwitchModel.SwitchItemModel switchItemModel = new AllianceSwitchModel.SwitchItemModel();
                                switchItemModel.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                                switchItemWrap.f24169b.add(switchItemModel);
                            }
                        }
                        if (switchItemWrap.f24169b != null) {
                            gc.a("AllianceSwitchConfigManager", "updateCacheMap");
                            for (AllianceSwitchModel.SwitchItemModel switchItemModel2 : switchItemWrap.f24169b) {
                                xoVar.f23717a.put(switchItemModel2.f24163a, switchItemModel2);
                            }
                        }
                    } catch (JSONException e2) {
                        gc.b(e2);
                    }
                }
            }
        }
        xoVar.a();
    }
}
