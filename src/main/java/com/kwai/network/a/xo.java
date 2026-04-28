package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.c0;
import com.kwai.network.framework.adCommon.constants.CleanablePaths;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xo f23716b = new xo();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public Map<String, AllianceSwitchModel.SwitchItemModel> f23717a = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ap apVar = new ap();
        F0.r requestCallback = new F0.r(this, 28);
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        gc.a("SwitchDataFetcher", "sendRequest");
        c0.c cVarA = apVar.a();
        c0 c0Var = (c0) ServiceManager.get(c0.class);
        if (c0Var != null) {
            c0Var.a(cVarA, new zo(requestCallback, AllianceSwitchModel.class));
        }
    }

    public static /* synthetic */ void b(AllianceSwitchModel allianceSwitchModel) {
        gc.a("AllianceSwitchConfigManager", "writeAllToSP");
        if (allianceSwitchModel == null || allianceSwitchModel.f24162a == null) {
            gc.a("AllianceSwitchConfigManager", "allianceSwitchModel is empty");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (AllianceSwitchModel.SwitchItemWrap switchItemWrap : allianceSwitchModel.f24162a) {
            if (switchItemWrap == null || TextUtils.isEmpty(switchItemWrap.f24168a)) {
                gc.c("AllianceSwitchConfigManager", "saveAll: itemWrap为空，或者biz为空");
            } else {
                JSONObject jSONObject = new JSONObject();
                String str = switchItemWrap.f24168a;
                if (str != null && !str.equals("")) {
                    C3139f.a(jSONObject, "biz", switchItemWrap.f24168a);
                }
                C3139f.a(jSONObject, "values", (List<?>) switchItemWrap.f24169b);
                String string = jSONObject.toString();
                arrayList.add(switchItemWrap.f24168a);
                String str2 = switchItemWrap.f24168a;
                if (ServiceManager.getContext() != null) {
                    o7.a(CleanablePaths.SharedPreferencePath.SP_SWITCH, str2, string, false);
                }
            }
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        String string2 = jSONArray.toString();
        if (ServiceManager.getContext() == null) {
            return;
        }
        o7.a(CleanablePaths.SharedPreferencePath.SP_SWITCH, "key_alliance_sp_switch_biz", string2, false);
    }

    public synchronized void a(@Nullable AllianceSwitchModel allianceSwitchModel) {
        C3139f.a(new B(allianceSwitchModel, 3));
    }

    public final void a() {
        gc.a("AllianceSwitchConfigManager", "refreshFromNetWork");
        B runnable = new B(this, 4);
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        Long lValueOf = e0Var != null ? Long.valueOf(e0Var.a((h0) d5.SWITCH_UPDATE_DELAY_TIME, 5000L)) : null;
        gc.a("SwitchKeyHelper", "getSwitchUpdateDelayTime:" + lValueOf);
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 5000L;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        f0 f0Var = (f0) ServiceManager.get(f0.class);
        if (f0Var != null) {
            f0Var.a(runnable, jLongValue);
        }
    }
}
