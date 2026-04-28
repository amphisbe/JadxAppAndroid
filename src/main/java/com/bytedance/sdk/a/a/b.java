package com.bytedance.sdk.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f18096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f18097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18098c;

    public b(Context context, String str) {
        this.f18097b = context;
        this.f18098c = str;
    }

    public final int a(String str, int i7) {
        try {
            SharedPreferences sharedPreferencesA = a();
            if (sharedPreferencesA != null && sharedPreferencesA.contains(str)) {
                return sharedPreferencesA.getInt(str, i7);
            }
            return i7;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f18098c + th.getMessage());
            return i7;
        }
    }

    public final long a(String str) {
        try {
            SharedPreferences sharedPreferencesA = a();
            if (sharedPreferencesA != null && sharedPreferencesA.contains(str)) {
                return sharedPreferencesA.getLong(str, 0L);
            }
            return 0L;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f18098c + th.getMessage());
            return 0L;
        }
    }

    public final SharedPreferences a() {
        Context context;
        SharedPreferences sharedPreferences = this.f18096a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.f18098c) || (context = this.f18097b) == null) {
            return null;
        }
        try {
            this.f18096a = context.getSharedPreferences(this.f18098c, 0);
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
        return this.f18096a;
    }

    public final String a(String str, String str2) {
        try {
            SharedPreferences sharedPreferencesA = a();
            if (sharedPreferencesA != null && sharedPreferencesA.contains(str)) {
                return sharedPreferencesA.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f18098c + th.getMessage());
            return str2;
        }
    }

    public final void a(JSONObject jSONObject) {
        float fFloatValue;
        try {
            SharedPreferences sharedPreferencesA = a();
            if (sharedPreferencesA != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (!TextUtils.isEmpty(next)) {
                            Object obj = jSONObject.get(next);
                            if (obj instanceof Integer) {
                                editorEdit.putInt(next, ((Integer) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(next, ((Long) obj).longValue());
                            } else if (obj instanceof String) {
                                editorEdit.putString(next, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(next, ((Boolean) obj).booleanValue());
                            } else {
                                if (obj instanceof Float) {
                                    fFloatValue = ((Float) obj).floatValue();
                                } else if (obj instanceof Double) {
                                    Double d9 = (Double) obj;
                                    d9.doubleValue();
                                    fFloatValue = d9.floatValue();
                                }
                                editorEdit.putFloat(next, fFloatValue);
                            }
                        }
                    } catch (Throwable th) {
                        Log.e("SPUnit", th.getMessage());
                    }
                }
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            Log.e("SPUnit", th2.getMessage());
        }
    }
}
