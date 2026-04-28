package com.bytedance.sdk.component.ZAy;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class CjQ {
    private QgL ZAy;

    private CjQ(QgL qgL) {
        this.ZAy = qgL;
    }

    public static CjQ ZAy(QgL qgL) {
        return new CjQ(qgL);
    }

    public <T> T ZAy(String str, Type type) throws JSONException {
        ZAy(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.ZAy.ZAy(str, type);
    }

    public <T> String ZAy(T t10) {
        String string;
        if (t10 == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if (!(t10 instanceof JSONObject) && !(t10 instanceof JSONArray)) {
            string = this.ZAy.ZAy(t10);
        } else {
            string = t10.toString();
        }
        ZAy(string);
        return string;
    }

    private static void ZAy(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        JEb.ZAy(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
