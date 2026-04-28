package com.bytedance.sdk.openadsdk.lw;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private final String JXf;
    private SharedPreferences ZAy;
    private final Context ed;

    public ed(Context context, String str) {
        this.ed = context;
        this.JXf = str;
    }

    private SharedPreferences ed() {
        Context context;
        SharedPreferences sharedPreferences = this.ZAy;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.JXf) || (context = this.ed) == null) {
            return null;
        }
        try {
            this.ZAy = context.getSharedPreferences(this.JXf, 0);
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
        return this.ZAy;
    }

    public void ZAy(JSONObject jSONObject) {
        try {
            SharedPreferences sharedPreferencesEd = ed();
            if (sharedPreferencesEd != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesEd.edit();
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
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(next, ((Float) obj).floatValue());
                            } else if (obj instanceof Double) {
                                Double d9 = (Double) obj;
                                d9.doubleValue();
                                editorEdit.putFloat(next, d9.floatValue());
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

    public long ed(String str, long j) {
        try {
            SharedPreferences sharedPreferencesEd = ed();
            if (sharedPreferencesEd != null && sharedPreferencesEd.contains(str)) {
                return sharedPreferencesEd.getLong(str, j);
            }
            return j;
        } catch (Throwable th) {
            Log.i("SPUnit", this.JXf + th.getMessage());
            return j;
        }
    }

    public void ZAy(String str, long j) {
        try {
            SharedPreferences sharedPreferencesEd = ed();
            if (sharedPreferencesEd != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesEd.edit();
                editorEdit.putLong(str, j);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
    }

    public int ZAy(String str, int i7) {
        try {
            SharedPreferences sharedPreferencesEd = ed();
            if (sharedPreferencesEd != null && sharedPreferencesEd.contains(str)) {
                return sharedPreferencesEd.getInt(str, i7);
            }
            return i7;
        } catch (Throwable th) {
            Log.i("SPUnit", this.JXf + th.getMessage());
            return i7;
        }
    }

    public String ZAy(String str, String str2) {
        try {
            SharedPreferences sharedPreferencesEd = ed();
            if (sharedPreferencesEd != null && sharedPreferencesEd.contains(str)) {
                return sharedPreferencesEd.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            Log.i("SPUnit", this.JXf + th.getMessage());
            return str2;
        }
    }

    public boolean ZAy(String str, boolean z3) {
        try {
            SharedPreferences sharedPreferencesEd = ed();
            if (sharedPreferencesEd != null && sharedPreferencesEd.contains(str)) {
                return sharedPreferencesEd.getBoolean(str, z3);
            }
            return z3;
        } catch (Throwable th) {
            Log.i("SPUnit", this.JXf + th.getMessage());
            return z3;
        }
    }

    public void ZAy() {
        SharedPreferences sharedPreferencesEd = ed();
        if (sharedPreferencesEd != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesEd.edit();
            editorEdit.clear();
            editorEdit.commit();
        }
    }
}
