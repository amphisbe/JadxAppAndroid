package com.bytedance.sdk.openadsdk.core.cMH.ZAy;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    public static int ZAy = 20;
    private static volatile JXf ed;
    private final Object JXf = new Object();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final LruCache<String, ZAy> f18516pc = new LruCache<String, ZAy>(ZAy) { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.JXf.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, ZAy zAy) {
            return 1;
        }
    };

    private JXf() {
    }

    public static String JXf() {
        return "CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)";
    }

    public static JXf ZAy() {
        if (ed == null) {
            synchronized (JXf.class) {
                try {
                    if (ed == null) {
                        ed = new JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    public static String pc() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    public List<ZAy> ed() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.JXf jXf = new com.bytedance.sdk.openadsdk.multipro.aidl.JXf(com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", null, null, null, null, null, null));
        try {
            if (jXf.moveToFirst()) {
                do {
                    int columnIndex = jXf.getColumnIndex("id");
                    int columnIndex2 = jXf.getColumnIndex("md5");
                    int columnIndex3 = jXf.getColumnIndex("url");
                    int columnIndex4 = jXf.getColumnIndex("data");
                    int columnIndex5 = jXf.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = jXf.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? jXf.getString(columnIndex6) : null;
                        String string2 = jXf.getString(columnIndex);
                        String string3 = jXf.getString(columnIndex2);
                        String string4 = jXf.getString(columnIndex3);
                        ZAy ZAy2 = new ZAy().ZAy(string2).ed(string3).JXf(string4).pc(jXf.getString(columnIndex4)).ys(string).ZAy(Long.valueOf(jXf.getLong(columnIndex5)));
                        arrayList.add(ZAy2);
                        synchronized (this.JXf) {
                            this.f18516pc.put(string2, ZAy2);
                        }
                    }
                } while (jXf.moveToNext());
            }
        } finally {
            try {
            } finally {
            }
        }
        return arrayList;
    }

    public ZAy ZAy(String str, String str2) {
        ZAy zAy;
        ZAy ZAy2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.JXf) {
            zAy = this.f18516pc.get(str);
        }
        if (zAy != null) {
            if (TextUtils.equals(str2, zAy.ed())) {
                return zAy;
            }
            ed(str2);
            return null;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.JXf jXf = new com.bytedance.sdk.openadsdk.multipro.aidl.JXf(com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null));
        try {
            if (jXf.moveToFirst()) {
                do {
                    int columnIndex = jXf.getColumnIndex("id");
                    int columnIndex2 = jXf.getColumnIndex("md5");
                    int columnIndex3 = jXf.getColumnIndex("url");
                    int columnIndex4 = jXf.getColumnIndex("data");
                    int columnIndex5 = jXf.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = jXf.getColumnIndex("rit");
                        String string = jXf.getString(columnIndex);
                        String string2 = jXf.getString(columnIndex2);
                        String string3 = jXf.getString(columnIndex3);
                        String string4 = jXf.getString(columnIndex4);
                        if (TextUtils.isEmpty(string4)) {
                            return null;
                        }
                        ZAy2 = new ZAy().ZAy(string).ed(string2).pc(string4).JXf(string3).ys(columnIndex6 != -1 ? jXf.getString(columnIndex6) : null).ZAy(Long.valueOf(jXf.getLong(columnIndex5)));
                        synchronized (this.JXf) {
                            this.f18516pc.put(string, ZAy2);
                        }
                    }
                    return null;
                } while (jXf.moveToNext());
                return ZAy2;
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    private void ed(String str) {
        if (!TextUtils.isEmpty(str) && this.f18516pc.size() > 0) {
            synchronized (this.JXf) {
                this.f18516pc.remove(str);
            }
        }
    }

    public void ZAy(ZAy zAy) {
        if (zAy == null || TextUtils.isEmpty(zAy.ZAy())) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.JXf jXf = new com.bytedance.sdk.openadsdk.multipro.aidl.JXf(com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", null, "id=?", new String[]{zAy.ZAy()}, null, null, null));
        boolean z3 = jXf.getCount() > 0;
        try {
            jXf.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", zAy.ZAy());
            contentValues.put("md5", zAy.ed());
            contentValues.put("url", zAy.JXf());
            contentValues.put("data", zAy.ys());
            contentValues.put("rit", zAy.HFI());
            contentValues.put("update_time", zAy.pc());
            if (z3) {
                com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", contentValues, "id=?", new String[]{zAy.ZAy()});
            } else {
                com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", contentValues);
            }
            synchronized (this.JXf) {
                this.f18516pc.put(zAy.ZAy(), zAy);
            }
        } catch (Throwable unused) {
        }
    }

    public Set<ZAy> ZAy(String str) {
        ZAy zAy;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        com.bytedance.sdk.openadsdk.multipro.aidl.JXf jXf = new com.bytedance.sdk.openadsdk.multipro.aidl.JXf(com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null));
        try {
            if (jXf.moveToFirst()) {
                do {
                    int columnIndex = jXf.getColumnIndex("id");
                    if (columnIndex != -1) {
                        String string = jXf.getString(columnIndex);
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.JXf) {
                                zAy = this.f18516pc.get(string);
                            }
                            if (zAy != null) {
                                hashSet.add(zAy);
                            } else {
                                ZAy zAy2 = new ZAy();
                                int columnIndex2 = jXf.getColumnIndex("data");
                                if (columnIndex2 != -1) {
                                    String string2 = jXf.getString(columnIndex2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        zAy2.pc(string2);
                                        zAy2.ZAy(string);
                                        zAy2.ys(str);
                                        int columnIndex3 = jXf.getColumnIndex("md5");
                                        int columnIndex4 = jXf.getColumnIndex("url");
                                        int columnIndex5 = jXf.getColumnIndex("update_time");
                                        if (columnIndex3 != -1) {
                                            zAy2.ed(jXf.getString(columnIndex3));
                                        }
                                        if (columnIndex4 != -1) {
                                            zAy2.JXf(jXf.getString(columnIndex4));
                                        }
                                        if (columnIndex5 != -1) {
                                            zAy2.ZAy(Long.valueOf(jXf.getLong(columnIndex5)));
                                        }
                                        hashSet.add(zAy2);
                                        synchronized (this.JXf) {
                                            this.f18516pc.put(string, zAy2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } while (jXf.moveToNext());
            }
        } finally {
            try {
            } finally {
            }
        }
        return hashSet;
    }

    public void ZAy(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (String str : strArr) {
                ed(str);
                com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy(), "ugen_template", "id=?", new String[]{str});
            }
        }
    }
}
