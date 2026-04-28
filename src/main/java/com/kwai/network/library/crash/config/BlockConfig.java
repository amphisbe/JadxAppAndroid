package com.kwai.network.library.crash.config;

import androidx.annotation.Keep;
import com.kwai.network.a.t7;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class BlockConfig extends t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f24003a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f24004b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f24005c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f24006d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f24007e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f24008f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f24011i;
    public int j;

    @Keep
    public BlockConfig() {
    }

    @Override // com.kwai.network.a.t7
    public final void afterParseJson(JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        ArrayList<FeatureConfig> arrayList = this.f24007e;
        if (arrayList != null) {
            for (FeatureConfig featureConfig : arrayList) {
                this.f24008f.put(featureConfig.f24012a, featureConfig);
            }
            this.f24007e.clear();
        }
    }
}
