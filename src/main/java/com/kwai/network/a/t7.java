package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class t7 implements u7 {
    public static final List<String> WHITE_LIST;
    public List<v7<t7>> mHolders;

    static {
        ArrayList arrayList = new ArrayList();
        WHITE_LIST = arrayList;
        arrayList.add("com.kwai.network.sdk.core.logreport.report.BaseReportAction");
    }

    private v7<t7> getHolder(Class<? extends t7> cls) {
        if (t7.class.equals(cls) || WHITE_LIST.contains(cls.getName())) {
            return null;
        }
        return t6.f23292a.get(cls);
    }

    private synchronized List<v7<t7>> getHolders() {
        try {
            if (this.mHolders == null) {
                this.mHolders = new ArrayList();
                for (Class<?> superclass = getClass(); superclass != null && t7.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
                    v7<t7> holder = getHolder(superclass);
                    if (holder != null) {
                        this.mHolders.add(0, holder);
                    }
                }
            }
            List<v7<t7>> list = this.mHolders;
            if (list == null || list.isEmpty()) {
                gc.a(new IllegalStateException("no holders for class: " + getClass()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mHolders;
    }

    public void afterParseJson(@Nullable JSONObject jSONObject) {
    }

    public void afterToJson(JSONObject jSONObject) {
    }

    public void beforeToJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public void parseJson(@Nullable JSONObject jSONObject) {
        List<v7<t7>> holders = getHolders();
        for (int size = holders.size() - 1; size >= 0; size--) {
            holders.get(size).a(this, jSONObject);
        }
        afterParseJson(jSONObject);
    }

    @Override // com.kwai.network.a.u7
    public JSONObject toJson() {
        List<v7<t7>> holders = getHolders();
        JSONObject jSONObject = new JSONObject();
        beforeToJson(jSONObject);
        if (holders == null) {
            return jSONObject;
        }
        for (int size = holders.size() - 1; size >= 0; size--) {
            v7<t7> v7Var = holders.get(size);
            if (v7Var != null) {
                v7Var.b(this, jSONObject);
            }
        }
        afterToJson(jSONObject);
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }
}
