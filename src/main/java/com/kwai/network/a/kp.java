package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class kp {
    @NonNull
    public static List<String> a(@Nullable String str) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        try {
            JSONArray jSONArray2 = new JSONObject(str).getJSONArray("adaptationSet");
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                for (int i7 = 0; i7 < jSONArray2.length() && (jSONObject = jSONArray2.getJSONObject(i7)) != null && (jSONArray = jSONObject.getJSONArray("representation")) != null; i7++) {
                    for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                        if (jSONObject2 == null) {
                            return arrayList;
                        }
                        String string = jSONObject2.getString("url");
                        if (!TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                        }
                    }
                }
                return arrayList;
            }
            return arrayList;
        } catch (JSONException e2) {
            gc.b(e2);
            a(jp.f22462d.f22463a, "manifest解析失败");
        }
        return arrayList;
    }

    public static void a(int i7, String str) {
        gc.c("ks_ad_video_log", "msg: " + str + ", code: " + i7);
    }

    public static boolean a() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        boolean zA = e0Var == null ? false : e0Var.a((h0) d5.SWITCH_ENABLE_VIDEO_PLAY_DOWNLOAD, true);
        gc.a("ks_ad_video_log", "ExoMediaPlayerCache 是否开启播放器边下边播 " + zA);
        return zA;
    }
}
