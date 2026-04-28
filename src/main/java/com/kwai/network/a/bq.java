package com.kwai.network.a;

import com.kwai.network.library.crash.config.BlockConfig;
import com.kwai.network.library.crash.config.FeatureConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class bq implements v7<BlockConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        BlockConfig blockConfig = (BlockConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        blockConfig.f24003a = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("systemFilterList");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                blockConfig.f24003a.add((String) jSONArrayOptJSONArray.opt(i7));
            }
        }
        blockConfig.f24004b = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkFilterList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                blockConfig.f24004b.add((String) jSONArrayOptJSONArray2.opt(i9));
            }
        }
        blockConfig.f24005c = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("matrixPrinterNameList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray3.length(); i10++) {
                blockConfig.f24005c.add((String) jSONArrayOptJSONArray3.opt(i10));
            }
        }
        blockConfig.f24006d = new ArrayList();
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("commonPrinterNameList");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray4.length(); i11++) {
                blockConfig.f24006d.add((String) jSONArrayOptJSONArray4.opt(i11));
            }
        }
        blockConfig.f24007e = new ArrayList();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("featureConfigList");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i12 = 0; i12 < jSONArrayOptJSONArray5.length(); i12++) {
                FeatureConfig featureConfig = new FeatureConfig();
                featureConfig.parseJson(jSONArrayOptJSONArray5.optJSONObject(i12));
                blockConfig.f24007e.add(featureConfig);
            }
        }
        blockConfig.f24009g = jSONObject.optInt("afterFilterSystemCheckNum", new Integer("5").intValue());
        blockConfig.f24010h = jSONObject.optInt("batchNum", new Integer("10").intValue());
        blockConfig.f24011i = jSONObject.optDouble("ratio", new Double("0.01").doubleValue());
        blockConfig.j = jSONObject.optInt("monitorSwitch");
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        BlockConfig blockConfig = (BlockConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "systemFilterList", (List<?>) blockConfig.f24003a);
        C3139f.a(jSONObject, "sdkFilterList", (List<?>) blockConfig.f24004b);
        C3139f.a(jSONObject, "matrixPrinterNameList", (List<?>) blockConfig.f24005c);
        C3139f.a(jSONObject, "commonPrinterNameList", (List<?>) blockConfig.f24006d);
        C3139f.a(jSONObject, "featureConfigList", (List<?>) blockConfig.f24007e);
        C3139f.a(jSONObject, "afterFilterSystemCheckNum", blockConfig.f24009g);
        C3139f.a(jSONObject, "batchNum", blockConfig.f24010h);
        C3139f.a(jSONObject, "ratio", blockConfig.f24011i);
        int i7 = blockConfig.j;
        if (i7 != 0) {
            C3139f.a(jSONObject, "monitorSwitch", i7);
        }
        return jSONObject;
    }
}
