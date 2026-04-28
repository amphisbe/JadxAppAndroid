package com.applovin.impl;

import androidx.arch.core.util.Function;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f16179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f16180b = new Object();

    public v4(JSONObject jSONObject) {
        this.f16179a = jSONObject;
    }

    public JSONObject a() {
        JSONObject jSONObjectDeepCopy;
        synchronized (this.f16180b) {
            jSONObjectDeepCopy = JsonUtils.deepCopy(this.f16179a);
        }
        return jSONObjectDeepCopy;
    }

    public List b(String str, List list) {
        List<String> stringList;
        synchronized (this.f16180b) {
            stringList = JsonUtils.getStringList(this.f16179a, str, list);
        }
        return stringList;
    }

    public void c(String str) {
        synchronized (this.f16180b) {
            this.f16179a.remove(str);
        }
    }

    public String toString() {
        String string;
        synchronized (this.f16180b) {
            string = this.f16179a.toString();
        }
        return string;
    }

    public boolean a(String str) {
        boolean zHas;
        synchronized (this.f16180b) {
            zHas = this.f16179a.has(str);
        }
        return zHas;
    }

    public Object b(String str) {
        Object objOpt;
        synchronized (this.f16180b) {
            objOpt = this.f16179a.opt(str);
        }
        return objOpt;
    }

    public void a(L.a aVar) {
        synchronized (this.f16180b) {
            aVar.accept(this);
        }
    }

    public void b(String str, int i7) {
        synchronized (this.f16180b) {
            JsonUtils.putInt(this.f16179a, str, i7);
        }
    }

    public Object a(Function function) {
        Object objApply;
        synchronized (this.f16180b) {
            objApply = function.apply(this);
        }
        return objApply;
    }

    public void b(String str, long j) {
        synchronized (this.f16180b) {
            JsonUtils.putLong(this.f16179a, str, j);
        }
    }

    public Boolean a(String str, Boolean bool) {
        Boolean bool2;
        synchronized (this.f16180b) {
            bool2 = JsonUtils.getBoolean(this.f16179a, str, bool);
        }
        return bool2;
    }

    public void b(String str, String str2) {
        synchronized (this.f16180b) {
            JsonUtils.putString(this.f16179a, str, str2);
        }
    }

    public float a(String str, float f5) {
        float f10;
        synchronized (this.f16180b) {
            f10 = JsonUtils.getFloat(this.f16179a, str, f5);
        }
        return f10;
    }

    public int a(String str, int i7) {
        int i9;
        synchronized (this.f16180b) {
            i9 = JsonUtils.getInt(this.f16179a, str, i7);
        }
        return i9;
    }

    public JSONArray a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        synchronized (this.f16180b) {
            jSONArray2 = JsonUtils.getJSONArray(this.f16179a, str, jSONArray);
        }
        return jSONArray2;
    }

    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (this.f16180b) {
            jSONObject2 = JsonUtils.getJSONObject(this.f16179a, str, jSONObject);
        }
        return jSONObject2;
    }

    public long a(String str, long j) {
        long j9;
        synchronized (this.f16180b) {
            j9 = JsonUtils.getLong(this.f16179a, str, j);
        }
        return j9;
    }

    public String a(String str, String str2) {
        String string;
        synchronized (this.f16180b) {
            string = JsonUtils.getString(this.f16179a, str, str2);
        }
        return string;
    }

    public List a(String str, List list) {
        List<Integer> integerList;
        synchronized (this.f16180b) {
            integerList = JsonUtils.getIntegerList(this.f16179a, str, list);
        }
        return integerList;
    }

    public void a(String str, boolean z3) {
        synchronized (this.f16180b) {
            JsonUtils.putBoolean(this.f16179a, str, z3);
        }
    }

    public void a(String str, Object obj) {
        synchronized (this.f16180b) {
            JsonUtils.putObject(this.f16179a, str, obj);
        }
    }
}
