package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import com.google.android.gms.common.Scopes;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x3 f18086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f18087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y3 f18088c;

    public z3(e0 e0Var, String str) {
        x3 x3Var = new x3(e0Var, str, null, 51);
        this.f18086a = x3Var;
        this.f18087b = e0Var;
        this.f18088c = new y3(e0Var, x3Var);
    }

    public final List<Long> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("local_time_ms")) {
                    try {
                        arrayList.add(Long.valueOf(jSONObjectOptJSONObject.getLong("local_time_ms")));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void b(List<c4> list) {
        if (list == null) {
            return;
        }
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = this.f18086a.getWritableDatabase();
            writableDatabase.beginTransaction();
            for (c4 c4Var : list) {
                int i7 = c4Var.f17437A;
                if (i7 != 0 && (i7 <= 0 || Math.abs(System.currentTimeMillis() - c4Var.f17964c) <= 2592000000L)) {
                    int i9 = c4Var.f17437A;
                    if (i9 > 0) {
                        writableDatabase.execSQL("UPDATE packV2 SET _fail= ? WHERE _id= ?", new Object[]{Integer.valueOf(i9), Long.valueOf(c4Var.f17963b)});
                    }
                }
                writableDatabase.execSQL("DELETE FROM packV2 WHERE _id=?", new Object[]{Long.valueOf(c4Var.f17963b)});
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    public final List<d4> c(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z3;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = str2 == null ? sQLiteDatabase.rawQuery("SELECT * FROM page WHERE _app_id= ? and user_unique_id is null order by duration desc", new String[]{str}) : sQLiteDatabase.rawQuery("SELECT * FROM page WHERE _app_id= ? and user_unique_id = ? order by duration desc", new String[]{str, str2});
            while (cursorRawQuery.moveToNext()) {
                d4 d4Var = new d4();
                d4Var.a(cursorRawQuery);
                arrayList.add(d4Var);
            }
            l0.b.a(cursorRawQuery);
            z3 = false;
        } catch (Throwable th) {
            try {
                boolean z7 = th instanceof SQLiteBlobTooBigException;
                this.f18087b.f17524d.f17455D.error(5, "Query pages by userId:{} failed", th, str2);
                l2.a(this.f18087b.f17535q, th);
                l0.b.a(cursorRawQuery);
                z3 = z7;
            } catch (Throwable th2) {
                l0.b.a(cursorRawQuery);
                throw th2;
            }
        }
        if (z3) {
            b();
        }
        return arrayList;
    }

    public final void d(List<Long> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Long l9 : list) {
            i2 i2Var = this.f18087b.f17535q;
            long jLongValue = jCurrentTimeMillis - l9.longValue();
            if (i2Var != null) {
                ((n2) i2Var).a(new x2(jLongValue));
            }
        }
    }

    public void a(JSONObject jSONObject) {
        d(a(jSONObject.optJSONArray("launch")));
        d(a(jSONObject.optJSONArray("terminate")));
        d(a(jSONObject.optJSONArray("event_v3")));
    }

    public synchronized void a() {
        SQLiteDatabase writableDatabase;
        Throwable th;
        try {
            writableDatabase = this.f18086a.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                for (t3 t3Var : t3.j().values()) {
                    if (l0.b.d(t3Var.a())) {
                        writableDatabase.delete(t3Var.f(), null, null);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                l0.b.a(writableDatabase);
            } catch (Throwable th2) {
                th = th2;
                try {
                    this.f18087b.f17524d.f17455D.error(5, "Clear database failed", th, new Object[0]);
                    l2.a(this.f18087b.f17535q, th);
                } finally {
                    if (writableDatabase != null) {
                        l0.b.a(writableDatabase);
                    }
                }
            }
        } catch (Throwable th3) {
            writableDatabase = null;
            th = th3;
        }
    }

    public synchronized void c(List<e4> list) {
        SQLiteDatabase writableDatabase;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            writableDatabase = this.f18086a.getWritableDatabase();
        } catch (Throwable th) {
            th = th;
        }
        try {
            writableDatabase.beginTransaction();
            Iterator<e4> it = list.iterator();
            ContentValues contentValuesA = null;
            while (it.hasNext()) {
                contentValuesA = it.next().a(contentValuesA);
                writableDatabase.insert(Scopes.PROFILE, null, contentValuesA);
            }
            writableDatabase.setTransactionSuccessful();
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = writableDatabase;
            try {
                try {
                    this.f18087b.f17524d.f17455D.error(5, "Save profiles failed", th, new Object[0]);
                    l2.a(this.f18087b.f17535q, th);
                    writableDatabase = sQLiteDatabase;
                } finally {
                    l0.b.a(sQLiteDatabase);
                }
            } finally {
            }
        }
    }

    public final List<g4> a(List<d4> list, List<d4> list2) {
        ArrayList arrayList;
        String strD = this.f18087b.d();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        for (d4 d4Var : list) {
            if (!l0.b.a(d4Var.f17966e, strD)) {
                String strA = l0.b.a((Object) d4Var.f17966e);
                List arrayList3 = (List) map.get(strA);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    map.put(strA, arrayList3);
                }
                arrayList3.add(d4Var);
            }
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            HashMap map2 = new HashMap();
            d4 d4Var2 = (d4) ((List) entry.getValue()).get(0);
            long j = 0;
            long j9 = 0;
            for (d4 d4Var3 : (List) entry.getValue()) {
                Integer num = (Integer) map2.get(d4Var3.f17502u);
                ArrayList arrayList4 = arrayList2;
                Iterator it2 = it;
                if (d4Var3.k()) {
                    if (num != null) {
                        int iIntValue = num.intValue() - 1;
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            map2.put(d4Var3.f17502u, numValueOf);
                        } else {
                            map2.remove(d4Var3.f17502u);
                        }
                    } else {
                        d4Var3.f17500s = 1000L;
                        if (!d4Var3.f17498D) {
                            j9 += 1000;
                        }
                        list2.add(d4Var3);
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = arrayList4;
                    long jMax = Math.max(1000L, d4Var3.f17500s);
                    d4Var3.f17500s = jMax;
                    if (!d4Var3.f17498D) {
                        j9 += jMax;
                    }
                    map2.put(d4Var3.f17502u, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                    list2.add(d4Var3);
                }
                long j10 = !d4Var3.k() ? d4Var3.f17964c : d4Var3.f17964c + d4Var3.f17500s;
                if (!d4Var3.f17498D && j10 > j) {
                    j = j10;
                    d4Var2 = d4Var3;
                }
                it = it2;
                arrayList2 = arrayList;
            }
            ArrayList arrayList5 = arrayList2;
            Iterator it3 = it;
            g4 g4Var = new g4();
            g4Var.f17966e = (String) entry.getKey();
            g4Var.f17577s = j9;
            g4Var.f17964c = j;
            g4Var.f17967f = d4Var2.f17967f;
            g4Var.f17968g = d4Var2.f17968g;
            g4Var.f17969h = d4Var2.f17969h;
            g4Var.f17970i = d4Var2.f17970i;
            g4Var.j = d4Var2.j;
            g4Var.f17578t = j;
            g4Var.f17965d = j0.f17636o.incrementAndGet();
            g4Var.f17579u = null;
            if (!TextUtils.isEmpty(d4Var2.f17496B)) {
                g4Var.f17579u = d4Var2.f17496B;
            }
            t3.a(g4Var, this.f18087b.f17529i.n());
            JSONObject jSONObject = d4Var2.f17974o;
            if (jSONObject != null && jSONObject.has("$screen_orientation")) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("$screen_orientation", d4Var2.f17974o.optString("$screen_orientation"));
                    g4Var.f17974o = jSONObject2;
                } catch (Throwable th) {
                    this.f18087b.f17524d.f17455D.warn(5, "JSON handle failed", th);
                }
            }
            arrayList5.add(g4Var);
            arrayList2 = arrayList5;
            it = it3;
        }
        return arrayList2;
    }

    public synchronized void b(String str, JSONObject jSONObject) {
        this.f18087b.f17524d.f17455D.debug(5, "Pack trace events for appId:{} start...", str);
        try {
            SQLiteDatabase writableDatabase = this.f18086a.getWritableDatabase();
            List<h4> listA = a(writableDatabase, str);
            if (listA.isEmpty()) {
                return;
            }
            c4 c4Var = new c4();
            JSONObject jSONObject2 = new JSONObject();
            l0.b.a(jSONObject2, jSONObject);
            jSONObject2.remove("user_unique_id");
            jSONObject2.remove("user_unique_id_type");
            c4Var.f17445y = jSONObject2;
            c4Var.f17972m = str;
            c4Var.f17444x = listA;
            a(writableDatabase, c4Var);
        } catch (Throwable th) {
            this.f18087b.f17524d.f17455D.error(5, "Pack trace events for appId:{} failed", th, str);
            l2.a(this.f18087b.f17535q, th);
        }
    }

    public final List<a4> b(SQLiteDatabase sQLiteDatabase, String str, String str2, int i7) {
        Throwable th;
        Cursor cursorRawQuery;
        boolean z3;
        if (i7 <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorRawQuery = str2 == null ? sQLiteDatabase.rawQuery("SELECT * FROM eventv3 WHERE _app_id= ? and user_unique_id is null limit 0, ?", new String[]{str, String.valueOf(i7)}) : sQLiteDatabase.rawQuery("SELECT * FROM eventv3 WHERE _app_id= ? and user_unique_id = ? limit 0, ?", new String[]{str, str2, String.valueOf(i7)});
            while (cursorRawQuery.moveToNext()) {
                try {
                    a4 a4Var = new a4();
                    a4Var.a(cursorRawQuery);
                    arrayList.add(a4Var);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        boolean z7 = th instanceof SQLiteBlobTooBigException;
                        this.f18087b.f17524d.f17455D.error(5, "Query v3 event by uuid:{} for appId:{} failed", th, str2, str);
                        l2.a(this.f18087b.f17535q, th);
                        l0.b.a(cursorRawQuery);
                        z3 = z7;
                    } catch (Throwable th3) {
                        l0.b.a(cursorRawQuery);
                        throw th3;
                    }
                }
            }
            l0.b.a(cursorRawQuery);
            z3 = false;
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = null;
        }
        if (z3) {
            b();
        }
        return arrayList;
    }

    public final int a(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr) {
        if (sQLiteDatabase == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT count(1) FROM " + str + " WHERE " + str2, strArr);
            if (cursorRawQuery.moveToNext()) {
                return cursorRawQuery.getInt(0);
            }
        } catch (Throwable th) {
            try {
                this.f18087b.f17524d.f17455D.error(5, "Count table:{} failed", th, str);
                l2.a(this.f18087b.f17535q, th);
            } finally {
                l0.b.a(cursorRawQuery);
            }
        }
        return 0;
    }

    public final List<b4> b(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z3;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = str2 == null ? sQLiteDatabase.rawQuery("SELECT * FROM launch WHERE _app_id= ? and user_unique_id is null", new String[]{str}) : sQLiteDatabase.rawQuery("SELECT * FROM launch WHERE _app_id= ? and user_unique_id = ?", new String[]{str, str2});
            while (true) {
                z3 = false;
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
                b4 b4Var = new b4();
                b4Var.a(cursorRawQuery);
                arrayList.add(b4Var);
                if (l0.b.d(b4Var.f17966e) && a(sQLiteDatabase, "page", "session_id = ? LIMIT 1", new String[]{b4Var.f17966e}) > 0) {
                    z3 = true;
                }
                b4Var.f17413u = !z3;
            }
        } catch (Throwable th) {
            try {
                z3 = th instanceof SQLiteBlobTooBigException;
                this.f18087b.f17524d.f17455D.error(5, "Query launch by uuid:{} for appId:{} failed", th, str2, str);
                l2.a(this.f18087b.f17535q, th);
            } finally {
                l0.b.a(cursorRawQuery);
            }
        }
        if (z3) {
            b();
        }
        return arrayList;
    }

    public synchronized void a(List<e4> list) {
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = this.f18086a.getWritableDatabase();
                writableDatabase.beginTransaction();
                Iterator<e4> it = list.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(Scopes.PROFILE, "_id=?", new String[]{String.valueOf(it.next().f17963b)});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int b(String str) {
        int i7;
        boolean z3 = false;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f18086a.getReadableDatabase().rawQuery("SELECT * FROM packV2 WHERE _app_id= ? ORDER BY _id DESC LIMIT 8", new String[]{str});
        } catch (Throwable th) {
            th = th;
            i7 = 0;
        }
        if (cursorRawQuery == null) {
            return 0;
        }
        i7 = 0;
        while (cursorRawQuery.moveToNext()) {
            try {
                i7++;
            } catch (Throwable th2) {
                th = th2;
                try {
                    boolean z7 = th instanceof SQLiteBlobTooBigException;
                    this.f18087b.f17524d.f17455D.error(5, "Query event packs count failed", th, new Object[0]);
                    l2.a(this.f18087b.f17535q, th);
                    l0.b.a(cursorRawQuery);
                    z3 = z7;
                } finally {
                    l0.b.a(cursorRawQuery);
                }
            }
        }
        if (z3) {
            b();
        }
        return i7;
    }

    public final Set<String> a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z3;
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT `user_unique_id` FROM " + str + " WHERE _app_id= ?", new String[]{str2});
            while (true) {
                z3 = false;
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
                hashSet.add(cursorRawQuery.getString(0));
            }
        } catch (Throwable th) {
            try {
                z3 = th instanceof SQLiteBlobTooBigException;
                this.f18087b.f17524d.f17455D.error(5, "Query uuid set from table:{} for appId:{} failed", th, str, str2);
                l2.a(this.f18087b.f17535q, th);
            } finally {
                l0.b.a(cursorRawQuery);
            }
        }
        if (z3) {
            b();
        }
        return hashSet;
    }

    public final void b() {
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int i7 = declaredField.getInt(null);
            if (i7 > 0 && i7 <= 8388608) {
                int i9 = i7 * 2;
                declaredField.setInt(null, i9);
                this.f18087b.f17524d.f17455D.debug("tryIncreaseCursorWindowSize set new curCursorWindowSize = " + i9, new Object[0]);
            } else {
                this.f18087b.f17524d.f17455D.debug("tryIncreaseCursorWindowSize curCursorWindowSize invalid = " + i7, new Object[0]);
            }
        } catch (Throwable th) {
            this.f18087b.f17524d.f17455D.error(5, "tryIncreaseCursorWindowSize", th, new Object[0]);
        }
    }

    public synchronized boolean a(String str, JSONObject jSONObject) {
        SQLiteDatabase readableDatabase;
        List<g4> list;
        List<w3> list2;
        try {
            this.f18087b.f17524d.f17455D.debug(5, "Pack events for appId:{} start...", str);
            try {
                readableDatabase = this.f18086a.getReadableDatabase();
            } catch (Throwable th) {
                this.f18087b.f17524d.f17455D.error(5, "Open db failed", th, new Object[0]);
                l2.a(this.f18087b.f17535q, th);
                readableDatabase = null;
            }
            HashSet<String> hashSet = new HashSet();
            if (readableDatabase != null) {
                hashSet.addAll(a(readableDatabase, "launch", str));
                hashSet.addAll(a(readableDatabase, "page", str));
                hashSet.addAll(a(readableDatabase, "eventv3", str));
                hashSet.addAll(a(readableDatabase, "custom_event", str));
            }
            if (hashSet.isEmpty()) {
                return false;
            }
            HashSet hashSet2 = new HashSet();
            try {
                SQLiteDatabase writableDatabase = this.f18086a.getWritableDatabase();
                for (String str2 : hashSet) {
                    c4 c4Var = new c4();
                    c4Var.f17972m = str;
                    JSONObject jSONObject2 = new JSONObject();
                    l0.b.a(jSONObject2, jSONObject);
                    jSONObject2.remove("ssid");
                    jSONObject2.put("user_unique_id", l0.b.c(str2) ? JSONObject.NULL : str2);
                    c4Var.f17445y = jSONObject2;
                    c4Var.f17442v = b(writableDatabase, str, str2);
                    List<d4> listC = c(writableDatabase, str, str2);
                    ArrayList arrayList = new ArrayList();
                    List<g4> listA = a(listC, arrayList);
                    c4Var.f17441u = arrayList;
                    c4Var.f17443w = listA;
                    c4Var.f17440t = a(writableDatabase, str, str2, c4Var.k());
                    int iK = c4Var.k();
                    List<w3> list3 = c4Var.f17440t;
                    if (list3 != null) {
                        iK -= list3.size();
                    }
                    c4Var.f17439s = b(writableDatabase, str, str2, iK);
                    List<b4> list4 = c4Var.f17442v;
                    if ((list4 != null && !list4.isEmpty()) || (((list = c4Var.f17443w) != null && !list.isEmpty()) || c4Var.a((Set<String>) null).length() != 0 || ((list2 = c4Var.f17440t) != null && !list2.isEmpty()))) {
                        c4Var.m();
                        c4Var.n();
                        if (!this.f18087b.a(jSONObject2)) {
                            this.f18087b.f17524d.f17455D.warn(5, "Register to get ssid by temp header failed.", new Object[0]);
                        } else {
                            this.f18087b.f17524d.f17455D.debug(5, c4Var.toString(), new Object[0]);
                            hashSet2.add(str2);
                            a(writableDatabase, c4Var);
                        }
                    }
                }
            } catch (Throwable th2) {
                this.f18087b.f17524d.f17455D.warn(5, "Pack events for appId:{} failed", th2, str);
                l2.a(this.f18087b.f17535q, th2);
            }
            return !hashSet2.isEmpty();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final List<w3> a(SQLiteDatabase sQLiteDatabase, String str, String str2, int i7) {
        Throwable th;
        Cursor cursorRawQuery;
        boolean z3;
        if (i7 <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorRawQuery = str2 == null ? sQLiteDatabase.rawQuery("SELECT * FROM custom_event WHERE _app_id= ? and user_unique_id is null limit 0, ?", new String[]{str, String.valueOf(i7)}) : sQLiteDatabase.rawQuery("SELECT * FROM custom_event WHERE _app_id= ? and user_unique_id = ? limit 0, ?", new String[]{str, str2, String.valueOf(i7)});
            while (cursorRawQuery.moveToNext()) {
                try {
                    w3 w3Var = new w3();
                    w3Var.a(cursorRawQuery);
                    arrayList.add(w3Var);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        boolean z7 = th instanceof SQLiteBlobTooBigException;
                        this.f18087b.f17524d.f17455D.error(5, "Query custom event by uuid:{} for appId:{} failed", th, str2, str);
                        l2.a(this.f18087b.f17535q, th);
                        l0.b.a(cursorRawQuery);
                        z3 = z7;
                    } catch (Throwable th3) {
                        l0.b.a(cursorRawQuery);
                        throw th3;
                    }
                }
            }
            l0.b.a(cursorRawQuery);
            z3 = false;
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = null;
        }
        if (z3) {
            b();
        }
        return arrayList;
    }

    public synchronized Map<String, List<e4>> a(String str) {
        HashMap map;
        boolean z3;
        map = new HashMap();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f18086a.getWritableDatabase().rawQuery("SELECT * FROM profile WHERE _app_id=? ORDER BY _id DESC LIMIT 200", new String[]{str});
            while (cursorRawQuery.moveToNext()) {
                e4 e4Var = new e4();
                e4Var.a(cursorRawQuery);
                String strA = l0.b.a((Object) e4Var.f17968g);
                List arrayList = (List) map.get(strA);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strA, arrayList);
                }
                arrayList.add(e4Var);
            }
            z3 = false;
        } catch (Throwable th) {
            try {
                boolean z7 = th instanceof SQLiteBlobTooBigException;
                this.f18087b.f17524d.f17455D.error(5, "Query profiles for appId:{} failed", th, str);
                l2.a(this.f18087b.f17535q, th);
                l0.b.a(cursorRawQuery);
                z3 = z7;
            } finally {
                l0.b.a(cursorRawQuery);
            }
        }
        if (z3) {
            b();
        }
        return map;
    }

    public final List<h4> a(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z3;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM trace WHERE _app_id= ? ", new String[]{str});
            while (cursorRawQuery.moveToNext()) {
                h4 h4Var = new h4();
                h4Var.a(cursorRawQuery);
                arrayList.add(h4Var);
            }
            l0.b.a(cursorRawQuery);
            z3 = false;
        } catch (Throwable th) {
            try {
                boolean z7 = th instanceof SQLiteBlobTooBigException;
                this.f18087b.f17524d.f17455D.error(5, "Query trace for appId:{} failed", th, str);
                l2.a(this.f18087b.f17535q, th);
                l0.b.a(cursorRawQuery);
                z3 = z7;
            } catch (Throwable th2) {
                l0.b.a(cursorRawQuery);
                throw th2;
            }
        }
        if (z3) {
            b();
        }
        return arrayList;
    }

    public final synchronized void a(SQLiteDatabase sQLiteDatabase, c4 c4Var) {
        try {
            sQLiteDatabase.beginTransaction();
            if (sQLiteDatabase.insert("packV2", null, c4Var.a((ContentValues) null)) < 0) {
                return;
            }
            List<b4> list = c4Var.f17442v;
            if (list != null) {
                for (b4 b4Var : list) {
                    sQLiteDatabase.delete("launch", "_id = ?", new String[]{String.valueOf(b4Var.f17963b)});
                    LogUtils.sendObject("event_pack", b4Var);
                }
            }
            List<d4> list2 = c4Var.f17441u;
            if (list2 != null) {
                for (d4 d4Var : list2) {
                    sQLiteDatabase.delete("page", "session_id = ? and page_key = ?", new String[]{String.valueOf(d4Var.f17966e), l0.b.a((Object) d4Var.f17502u)});
                    LogUtils.sendObject("event_pack", d4Var);
                }
            }
            List<w3> list3 = c4Var.f17440t;
            if (list3 != null) {
                for (w3 w3Var : list3) {
                    sQLiteDatabase.delete("custom_event", "_id = ?", new String[]{String.valueOf(w3Var.f17963b)});
                    LogUtils.sendObject("event_pack", w3Var);
                }
            }
            List<a4> list4 = c4Var.f17439s;
            if (list4 != null) {
                for (a4 a4Var : list4) {
                    sQLiteDatabase.delete("eventv3", "_id = ?", new String[]{String.valueOf(a4Var.f17963b)});
                    LogUtils.sendObject("event_pack", a4Var);
                }
            }
            if (c4Var.f17444x != null) {
                sQLiteDatabase.delete("trace", "_app_id= ? ", new String[]{String.valueOf(c4Var.f17972m)});
                Iterator<h4> it = c4Var.f17444x.iterator();
                while (it.hasNext()) {
                    LogUtils.sendObject("event_pack", it.next());
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    public synchronized void a(String str, String str2) {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = this.f18086a.getWritableDatabase();
            writableDatabase.beginTransaction();
            writableDatabase.execSQL("UPDATE launch SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE page SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE eventv3 SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE profile SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE trace SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }
}
