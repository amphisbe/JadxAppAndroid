package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.applog.event.AutoTrackEventType;
import com.bytedance.bdtracker.l0;
import com.ss.texturerender.effect.ICEffect.ICEffectKeys;
import java.util.ArrayList;
import java.util.Arrays;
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
public class c4 extends t3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f17437A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f17438B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<a4> f17439s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List<w3> f17440t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List<d4> f17441u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List<b4> f17442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List<g4> f17443w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List<h4> f17444x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public JSONObject f17445y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public byte[] f17446z;

    @Override // com.bytedance.bdtracker.t3
    public int a(Cursor cursor) {
        this.f17963b = cursor.getLong(0);
        this.f17964c = cursor.getLong(1);
        this.f17446z = cursor.getBlob(2);
        this.f17437A = cursor.getInt(3);
        this.f17971l = cursor.getInt(4);
        this.f17972m = cursor.getString(5);
        this.f17438B = cursor.getString(6);
        this.f17966e = "";
        return 7;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "_data", "blob", "_fail", "integer", ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, "integer", "_app_id", "varchar", "e_ids", "varchar");
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        return String.valueOf(this.f17963b);
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "packV2";
    }

    @Override // com.bytedance.bdtracker.t3
    public JSONObject i() throws JSONException {
        int i7;
        d dVarA = b.a(this.f17972m);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", this.f17445y);
        jSONObject.put("time_sync", o3.f17846d);
        HashSet hashSet = new HashSet();
        List<b4> list = this.f17442v;
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (b4 b4Var : this.f17442v) {
                jSONArray.put(b4Var.h());
                hashSet.add(b4Var.f17975p);
            }
            jSONObject.put("launch", jSONArray);
        }
        List<g4> list2 = this.f17443w;
        if (list2 != null && !list2.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<g4> it = this.f17443w.iterator();
            while (it.hasNext()) {
                g4 next = it.next();
                JSONObject jSONObjectH = next.h();
                if (dVarA != null && (i7 = dVarA.f17469l) > 0) {
                    jSONObjectH.put("launch_from", i7);
                    dVarA.f17469l = 0;
                }
                if (this.f17441u != null) {
                    ArrayList arrayList = new ArrayList();
                    for (d4 d4Var : this.f17441u) {
                        if (l0.b.a(d4Var.f17966e, next.f17966e)) {
                            arrayList.add(d4Var);
                        }
                    }
                    if (arrayList.size() != 0) {
                        int size = arrayList.size();
                        JSONArray jSONArray3 = new JSONArray();
                        long j = 0;
                        int i9 = 0;
                        while (i9 < size) {
                            d4 d4Var2 = (d4) arrayList.get(i9);
                            JSONArray jSONArray4 = new JSONArray();
                            d dVar = dVarA;
                            Iterator<g4> it2 = it;
                            jSONArray4.put(0, d4Var2.f17502u);
                            g4 g4Var = next;
                            ArrayList arrayList2 = arrayList;
                            jSONArray4.put(1, (d4Var2.f17500s + 999) / 1000);
                            jSONArray3.put(jSONArray4);
                            long j9 = d4Var2.f17964c;
                            if (j9 > j) {
                                jSONObjectH.put("$page_title", l0.b.a((Object) d4Var2.f17503v));
                                jSONObjectH.put("$page_key", l0.b.a((Object) d4Var2.f17502u));
                                j = j9;
                            }
                            i9++;
                            next = g4Var;
                            dVarA = dVar;
                            it = it2;
                            arrayList = arrayList2;
                        }
                        jSONObjectH.put("activites", jSONArray3);
                        jSONArray2.put(jSONObjectH);
                        hashSet.add(next.f17975p);
                        dVarA = dVarA;
                        it = it;
                    }
                }
            }
            jSONObject.put("terminate", jSONArray2);
        }
        JSONArray jSONArrayA = a(hashSet);
        if (jSONArrayA.length() > 0) {
            jSONObject.put("event_v3", jSONArrayA);
        }
        List<w3> list3 = this.f17440t;
        if (list3 != null && !list3.isEmpty()) {
            HashMap map = new HashMap();
            for (w3 w3Var : this.f17440t) {
                JSONArray jSONArray5 = (JSONArray) map.get(w3Var.f18045s);
                if (jSONArray5 == null) {
                    jSONArray5 = new JSONArray();
                    map.put(w3Var.f18045s, jSONArray5);
                }
                jSONArray5.put(w3Var.h());
                hashSet.add(w3Var.f17975p);
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        this.f17438B = TextUtils.join(",", hashSet);
        d().debug(4, this.f17962a, "Pack success ts:{}", Long.valueOf(this.f17964c));
        return jSONObject;
    }

    public int k() {
        List<d4> list;
        List<b4> list2 = this.f17442v;
        int size = list2 != null ? 200 - list2.size() : 200;
        List<g4> list3 = this.f17443w;
        if (list3 != null) {
            size -= list3.size();
        }
        d dVarA = b.a(this.f17972m);
        return (dVarA == null || !dVarA.isBavEnabled() || (list = this.f17441u) == null) ? size : size - list.size();
    }

    public Set<String> l() {
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(this.f17438B)) {
            return hashSet;
        }
        hashSet.addAll(Arrays.asList(this.f17438B.split(",")));
        return hashSet;
    }

    public void m() {
        JSONObject jSONObject = this.f17445y;
        if (jSONObject == null) {
            return;
        }
        jSONObject.remove("ssid");
        try {
            List<b4> list = this.f17442v;
            if (list != null) {
                for (b4 b4Var : list) {
                    if (l0.b.d(b4Var.f17970i)) {
                        this.f17445y.put("ssid", b4Var.f17970i);
                        return;
                    }
                }
            }
            List<d4> list2 = this.f17441u;
            if (list2 != null) {
                for (d4 d4Var : list2) {
                    if (l0.b.d(d4Var.f17970i)) {
                        this.f17445y.put("ssid", d4Var.f17970i);
                        return;
                    }
                }
            }
            List<w3> list3 = this.f17440t;
            if (list3 != null) {
                for (w3 w3Var : list3) {
                    if (l0.b.d(w3Var.f17970i)) {
                        this.f17445y.put("ssid", w3Var.f17970i);
                        return;
                    }
                }
            }
            List<a4> list4 = this.f17439s;
            if (list4 != null) {
                for (a4 a4Var : list4) {
                    if (l0.b.d(a4Var.f17970i)) {
                        this.f17445y.put("ssid", a4Var.f17970i);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            d().error(4, this.f17962a, "Reload ssid from event failed", th, new Object[0]);
        }
    }

    public void n() {
        JSONObject jSONObject = this.f17445y;
        if (jSONObject == null) {
            return;
        }
        jSONObject.remove("user_unique_id_type");
        try {
            List<b4> list = this.f17442v;
            if (list != null) {
                for (b4 b4Var : list) {
                    if (l0.b.d(b4Var.f17969h)) {
                        this.f17445y.put("user_unique_id_type", b4Var.f17969h);
                        return;
                    }
                }
            }
            List<d4> list2 = this.f17441u;
            if (list2 != null) {
                for (d4 d4Var : list2) {
                    if (l0.b.d(d4Var.f17969h)) {
                        this.f17445y.put("user_unique_id_type", d4Var.f17969h);
                        return;
                    }
                }
            }
            List<w3> list3 = this.f17440t;
            if (list3 != null) {
                for (w3 w3Var : list3) {
                    if (l0.b.d(w3Var.f17969h)) {
                        this.f17445y.put("user_unique_id_type", w3Var.f17969h);
                        return;
                    }
                }
            }
            List<a4> list4 = this.f17439s;
            if (list4 != null) {
                for (a4 a4Var : list4) {
                    if (l0.b.d(a4Var.f17969h)) {
                        this.f17445y.put("user_unique_id_type", a4Var.f17969h);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            d().error(4, this.f17962a, "Reload uuid type from event failed", th, new Object[0]);
        }
    }

    public final byte[] o() {
        try {
            return h().toString().getBytes("UTF-8");
        } catch (Throwable th) {
            d().error(4, this.f17962a, "Convert json to bytes failed", th, new Object[0]);
            return null;
        }
    }

    @Override // com.bytedance.bdtracker.t3
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Pack detail:");
        List<a4> list = this.f17439s;
        int size = list != null ? list.size() : 0;
        List<w3> list2 = this.f17440t;
        if (list2 != null) {
            size += list2.size();
        }
        if (size > 0) {
            sb2.append("\teventCount=");
            sb2.append(size);
        }
        List<d4> list3 = this.f17441u;
        if (list3 != null && !list3.isEmpty()) {
            sb2.append("\tpageCount=");
            sb2.append(this.f17441u.size());
        }
        List<b4> list4 = this.f17442v;
        if (list4 != null && !list4.isEmpty()) {
            sb2.append("\tlaunchCount=");
            sb2.append(this.f17442v.size());
        }
        List<g4> list5 = this.f17443w;
        if (list5 != null && !list5.isEmpty()) {
            sb2.append("\tterminateCount=");
            sb2.append(this.f17443w.size());
        }
        List<h4> list6 = this.f17444x;
        if (list6 != null && !list6.isEmpty()) {
            sb2.append("\ttraceCount=");
            sb2.append(this.f17444x.size());
        }
        if (this.f17437A > 0) {
            sb2.append("\tfailCount=");
            sb2.append(this.f17437A);
        }
        return sb2.toString();
    }

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
        return null;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f17964c));
        contentValues.put("_data", o());
        contentValues.put(ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, Integer.valueOf(this.f17971l));
        contentValues.put("_app_id", this.f17972m);
        contentValues.put("e_ids", this.f17438B);
    }

    public final JSONArray a(Set<String> set) {
        d dVarA = b.a(this.f17972m);
        JSONArray jSONArray = new JSONArray();
        if (dVarA == null || !dVarA.isBavEnabled()) {
            List<d4> list = this.f17441u;
            if (list != null) {
                for (d4 d4Var : list) {
                    if (d4Var.f17497C) {
                        jSONArray.put(d4Var.h());
                        if (set != null) {
                            set.add(d4Var.f17975p);
                        }
                    }
                }
            }
        } else if (this.f17441u != null && (dVarA.getInitConfig() == null || AutoTrackEventType.a(dVarA.getInitConfig().getAutoTrackEventType(), 2))) {
            for (d4 d4Var2 : this.f17441u) {
                jSONArray.put(d4Var2.h());
                if (set != null) {
                    set.add(d4Var2.f17975p);
                }
            }
        }
        List<a4> list2 = this.f17439s;
        if (list2 != null && !list2.isEmpty()) {
            for (a4 a4Var : this.f17439s) {
                jSONArray.put(a4Var.h());
                if (set != null) {
                    set.add(a4Var.f17975p);
                }
            }
        }
        List<h4> list3 = this.f17444x;
        if (list3 != null && !list3.isEmpty()) {
            for (h4 h4Var : this.f17444x) {
                jSONArray.put(h4Var.h());
                if (set != null) {
                    set.add(h4Var.f17975p);
                }
            }
        }
        return jSONArray;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
    }
}
