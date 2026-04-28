package com.bytedance.sdk.component.adexpress.dynamic.pc;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private HashMap<String, Object> ZAy = new HashMap<>();
    private JSONObject ed;

    public JXf(JSONObject jSONObject) {
        this.ed = jSONObject;
    }

    public Object ZAy(String str) {
        if (this.ZAy.containsKey(str)) {
            return this.ZAy.get(str);
        }
        return null;
    }

    public boolean ed(String str) {
        return this.ZAy.containsKey(str);
    }

    public void ZAy() {
        Iterator<String> itKeys = this.ed.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = this.ed.opt(next);
            int i7 = 0;
            if (TextUtils.equals("image", next)) {
                if (objOpt instanceof JSONArray) {
                    while (true) {
                        JSONArray jSONArray = (JSONArray) objOpt;
                        if (i7 < jSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                            if (jSONObjectOptJSONObject != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                                    this.ZAy.put(next + "." + i7 + "." + next2, objOpt2);
                                }
                            }
                            i7++;
                        }
                    }
                }
            } else if (TextUtils.equals("dynamic_creative", next)) {
                if (objOpt instanceof String) {
                    try {
                        JSONObject jSONObject = new JSONObject((String) objOpt);
                        Iterator<String> itKeys3 = jSONObject.keys();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            Object objOpt3 = jSONObject.opt(next3);
                            if ((objOpt3 instanceof JSONArray) && !TextUtils.equals(next3, "short_phrase") && !TextUtils.equals(next3, "long_phrase")) {
                                for (int i9 = 0; i9 < ((JSONArray) objOpt3).length(); i9++) {
                                    this.ZAy.put(next + "." + next3 + "." + i9, ((JSONArray) objOpt3).opt(i9));
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "coupon")) {
                                Iterator<String> itKeys4 = ((JSONObject) objOpt3).keys();
                                while (itKeys4.hasNext()) {
                                    String next4 = itKeys4.next();
                                    Object objOpt4 = ((JSONObject) objOpt3).opt(next4);
                                    this.ZAy.put(next + "." + next3 + "." + next4, objOpt4);
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "live_room_data")) {
                                ZAy(next, next3, objOpt3);
                            } else {
                                this.ZAy.put(next + "." + next3, objOpt3);
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else if (!(objOpt instanceof JSONObject)) {
                this.ZAy.put(next, objOpt);
                if (objOpt instanceof String) {
                    this.ZAy.put(next, objOpt);
                }
            } else if (objOpt != null) {
                JSONObject jSONObject2 = (JSONObject) objOpt;
                Iterator<String> itKeys5 = jSONObject2.keys();
                while (itKeys5.hasNext()) {
                    String next5 = itKeys5.next();
                    Object objOpt5 = jSONObject2.opt(next5);
                    this.ZAy.put(next + "." + next5, objOpt5);
                }
            }
        }
    }

    private void ZAy(String str, String str2, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof JSONArray) && TextUtils.equals(next, "product_infos")) {
                int i7 = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (i7 < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                            this.ZAy.put(str + "." + str2 + "." + next + "." + i7 + "." + next2, objOpt2);
                        }
                        i7++;
                    }
                }
            } else {
                this.ZAy.put(str + "." + str2 + "." + next, objOpt);
            }
        }
    }
}
