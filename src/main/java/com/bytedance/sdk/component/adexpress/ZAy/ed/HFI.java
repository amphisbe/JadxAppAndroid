package com.bytedance.sdk.component.adexpress.ZAy.ed;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    public static int ZAy = 20;
    private static volatile HFI ed;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.JXf> ys;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Object f18185pc = new Object();
    private AtomicBoolean HFI = new AtomicBoolean(false);
    private LruCache<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ed> qQ = new LruCache<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ed>(ZAy) { // from class: com.bytedance.sdk.component.adexpress.ZAy.ed.HFI.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVar) {
            return 1;
        }
    };
    private Set<String> JXf = Collections.synchronizedSet(new HashSet());

    private HFI() {
    }

    public static void ZAy(int i7) {
        ZAy = i7;
    }

    private void pc(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ed> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.qQ) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.f18185pc) {
            this.qQ.remove(str);
        }
    }

    public void JXf(String str) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.JXf jXf;
        try {
            if (this.ys == null || this.ys.isEmpty() || (jXf = this.ys.get(str)) == null) {
                return;
            }
            if (!TextUtils.isEmpty(jXf.ZAy()) && com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().HFI() != null) {
                com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().HFI();
            }
            this.ys.remove(str);
        } catch (Throwable unused) {
        }
    }

    public Set<String> ed(String str) {
        if (!TextUtils.isEmpty(str) && com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed() != null) {
            HashSet hashSet = new HashSet();
            Cursor cursorZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            if (cursorZAy != null) {
                try {
                    try {
                        if (cursorZAy.moveToFirst()) {
                            do {
                                hashSet.add(cursorZAy.getString(cursorZAy.getColumnIndex("id")));
                            } while (cursorZAy.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e2) {
                        Log.e("TmplDbHelper", "", e2);
                    }
                } finally {
                    cursorZAy.close();
                }
            }
        }
        return null;
    }

    public static HFI ZAy() {
        if (ed == null) {
            synchronized (HFI.class) {
                try {
                    if (ed == null) {
                        ed = new HFI();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    public static String JXf() {
        return "CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)";
    }

    public com.bytedance.sdk.component.adexpress.ZAy.JXf.ed ZAy(String str) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVar;
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVarZAy;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed() == null) {
            return null;
        }
        synchronized (this.f18185pc) {
            edVar = this.qQ.get(String.valueOf(str));
        }
        if (edVar != null) {
            return edVar;
        }
        Cursor cursorZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorZAy != null) {
            try {
                if (cursorZAy.moveToFirst()) {
                    do {
                        String string = cursorZAy.getString(cursorZAy.getColumnIndex("rit"));
                        String string2 = cursorZAy.getString(cursorZAy.getColumnIndex("id"));
                        String string3 = cursorZAy.getString(cursorZAy.getColumnIndex("md5"));
                        String string4 = cursorZAy.getString(cursorZAy.getColumnIndex("url"));
                        String string5 = cursorZAy.getString(cursorZAy.getColumnIndex("data"));
                        String string6 = cursorZAy.getString(cursorZAy.getColumnIndex("version"));
                        edVarZAy = new com.bytedance.sdk.component.adexpress.ZAy.JXf.ed().ZAy(string).ed(string2).JXf(string3).pc(string4).ys(string5).HFI(string6).ZAy(Long.valueOf(cursorZAy.getLong(cursorZAy.getColumnIndex("update_time"))));
                        synchronized (this.f18185pc) {
                            this.qQ.put(string2, edVarZAy);
                        }
                        this.JXf.add(string2);
                    } while (cursorZAy.moveToNext());
                    cursorZAy.close();
                    return edVarZAy;
                }
            } catch (Throwable unused) {
            }
            cursorZAy.close();
        }
        return null;
    }

    public List<com.bytedance.sdk.component.adexpress.ZAy.JXf.ed> ed() {
        if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed() == null) {
            return null;
        }
        boolean z3 = this.HFI.get();
        this.HFI.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", null, null, null, null, null, null);
        if (cursorZAy != null) {
            while (cursorZAy.moveToNext()) {
                try {
                    String string = cursorZAy.getString(cursorZAy.getColumnIndex("rit"));
                    String string2 = cursorZAy.getString(cursorZAy.getColumnIndex("id"));
                    String string3 = cursorZAy.getString(cursorZAy.getColumnIndex("md5"));
                    String string4 = cursorZAy.getString(cursorZAy.getColumnIndex("url"));
                    String string5 = cursorZAy.getString(cursorZAy.getColumnIndex("data"));
                    String string6 = cursorZAy.getString(cursorZAy.getColumnIndex("version"));
                    arrayList.add(new com.bytedance.sdk.component.adexpress.ZAy.JXf.ed().ZAy(string).ed(string2).JXf(string3).pc(string4).ys(string5).HFI(string6).ZAy(Long.valueOf(cursorZAy.getLong(cursorZAy.getColumnIndex("update_time")))));
                    synchronized (this.f18185pc) {
                        this.qQ.put(string2, (com.bytedance.sdk.component.adexpress.ZAy.JXf.ed) arrayList.get(arrayList.size() - 1));
                    }
                    this.JXf.add(string2);
                    if (!z3 && com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().HFI() != null) {
                        if (this.ys == null) {
                            this.ys = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.ys.contains(string2)) {
                            this.ys.put(string2, new com.bytedance.sdk.component.adexpress.ZAy.JXf.JXf(string, string2, string3));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            cursorZAy.close();
        }
        return arrayList;
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVar, boolean z3) {
        if (edVar == null || com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed() == null || TextUtils.isEmpty(edVar.ed())) {
            return;
        }
        Cursor cursorZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", null, "id=?", new String[]{edVar.ed()}, null, null, null);
        boolean z7 = cursorZAy != null && cursorZAy.getCount() > 0;
        if (cursorZAy != null) {
            try {
                string = cursorZAy.moveToFirst() ? cursorZAy.getString(cursorZAy.getColumnIndex("rit")) : null;
                cursorZAy.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", edVar.ZAy());
        contentValues.put("id", edVar.ed());
        contentValues.put("md5", edVar.JXf());
        contentValues.put("url", edVar.pc());
        contentValues.put("data", edVar.ys());
        contentValues.put("version", edVar.HFI());
        contentValues.put("update_time", edVar.qQ());
        if (z7) {
            com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", contentValues, "id=?", new String[]{edVar.ed()});
        } else {
            com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", contentValues);
        }
        synchronized (this.f18185pc) {
            this.qQ.put(edVar.ed(), edVar);
        }
        this.JXf.add(edVar.ed());
        if (z3) {
            return;
        }
        try {
            if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().HFI() == null) {
                return;
            }
            if (this.ys == null) {
                this.ys = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.ZAy.JXf.JXf jXf = new com.bytedance.sdk.component.adexpress.ZAy.JXf.JXf(edVar.ZAy(), edVar.ed(), edVar.JXf());
            this.ys.put(edVar.ed(), jXf);
            if (string != null) {
                com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().HFI();
                jXf.ed();
            }
            com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().HFI();
            edVar.ZAy();
        } catch (Throwable unused2) {
        }
    }

    public void ZAy(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i7 = 0; i7 < strArr.length; i7++) {
                pc(strArr[i7]);
                com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ed().ZAy("template_diff_new", "id=?", new String[]{strArr[i7]});
                JXf(strArr[i7]);
            }
        }
    }
}
