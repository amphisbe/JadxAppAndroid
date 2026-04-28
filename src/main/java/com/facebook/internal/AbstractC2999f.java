package com.facebook.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.internal.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2999f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f19684a;

    static {
        HashMap map = new HashMap();
        f19684a = map;
        map.put(Boolean.class, new C2998e(0));
        map.put(Integer.class, new C2998e(1));
        map.put(Long.class, new C2998e(2));
        map.put(Double.class, new C2998e(3));
        map.put(String.class, new C2998e(4));
        map.put(String[].class, new C2998e(5));
        map.put(JSONArray.class, new C2998e(6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle a(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jsonObject.get(key);
            if (value != JSONObject.NULL) {
                if (!(value instanceof JSONObject)) {
                    C2998e c2998e = (C2998e) f19684a.get(value.getClass());
                    if (c2998e == null) {
                        throw new IllegalArgumentException(Intrinsics.stringPlus("Unsupported type: ", value.getClass()));
                    }
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    switch (c2998e.f19683a) {
                        case 0:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            bundle.putBoolean(key, ((Boolean) value).booleanValue());
                            break;
                        case 1:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            bundle.putInt(key, ((Integer) value).intValue());
                            break;
                        case 2:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            bundle.putLong(key, ((Long) value).longValue());
                            break;
                        case 3:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            bundle.putDouble(key, ((Double) value).doubleValue());
                            break;
                        case 4:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            bundle.putString(key, (String) value);
                            break;
                        case 5:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            throw new IllegalArgumentException("Unexpected type from JSON");
                        default:
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(value, "value");
                            JSONArray jSONArray = (JSONArray) value;
                            ArrayList arrayList = new ArrayList();
                            if (jSONArray.length() != 0) {
                                int length = jSONArray.length();
                                if (length > 0) {
                                    int i7 = 0;
                                    while (true) {
                                        int i9 = i7 + 1;
                                        Object obj = jSONArray.get(i7);
                                        if (!(obj instanceof String)) {
                                            throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected type in an array: ", obj.getClass()));
                                        }
                                        arrayList.add(obj);
                                        if (i9 < length) {
                                            i7 = i9;
                                        }
                                    }
                                }
                                bundle.putStringArrayList(key, arrayList);
                            } else {
                                bundle.putStringArrayList(key, arrayList);
                            }
                            break;
                    }
                } else {
                    bundle.putBundle(key, a((JSONObject) value));
                }
            }
        }
        return bundle;
    }
}
