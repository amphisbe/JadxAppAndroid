package com.kuaishou.weapon.p0;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21513a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21514b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21515c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21516d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21517e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f21518f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21519g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f21520h = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static long f21521o;
    public Context j;
    public q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f21523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public File f21524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public dn f21525n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21526p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f21528r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21527q = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Integer> f21522i = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, a> f21529s = new HashMap();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21530a;

        public a(int i7) {
            this.f21530a = i7;
        }
    }

    public u(Context context, int i7, boolean z3) {
        this.f21526p = 0;
        this.f21528r = false;
        this.j = context;
        this.k = q.a(context);
        this.f21523l = t.a(context);
        this.f21525n = dn.a(context);
        this.f21524m = new File(context.getFilesDir(), bg.k);
        this.f21526p = i7;
        this.f21528r = z3;
    }

    public JSONObject a() {
        try {
            String str = cs.f21250a + cs.f21256g;
            String strA = ct.a(this.j);
            if (!TextUtils.isEmpty(strA)) {
                str = str + "?" + strA;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectC = ct.c(this.j);
            if (jSONObjectC != null) {
                jSONObject.put("data", new bl(this.j).c(jSONObjectC.toString()));
            }
            l lVarA = l.a(this.j);
            m mVar = new m(str, jSONObject);
            mVar.a(WeaponHI.cookieData);
            mVar.b(WeaponHI.encryENV);
            JSONObject jSONObject2 = new JSONObject(lVarA.a(mVar));
            int iOptInt = jSONObject2.optInt("result", 0);
            if (iOptInt != 1) {
                if (iOptInt != -7) {
                    return null;
                }
                dn.a(this.j).a(dn.f21372a, 1, false);
                return null;
            }
            String strA2 = new bl(this.j).a(jSONObject2.getString("antispamPluginManageRsp"));
            if (TextUtils.isEmpty(strA2)) {
                if (this.f21527q == 0) {
                    this.f21527q = 8;
                }
                throw new NetworkErrorException("kuaishou risk pluginloader response is null");
            }
            JSONObject jSONObject3 = new JSONObject(strA2);
            if (jSONObject3.optInt(NotificationCompat.CATEGORY_STATUS, 0) == 1) {
                return jSONObject3.optJSONObject("plugin");
            }
            dn dnVar = this.f21525n;
            if (dnVar == null) {
                return null;
            }
            dnVar.a(dn.f21373b, System.currentTimeMillis(), true);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator<String> it;
        JSONObject jSONObject;
        boolean z3;
        StringBuilder sb2;
        String str;
        try {
        } catch (Throwable unused) {
            this.k.c();
            this.f21523l.b();
        }
        synchronized (u.class) {
            try {
                int i7 = this.f21526p;
                if (i7 == 1 || i7 == 2 || i7 == 4 || this.f21528r || System.currentTimeMillis() - f21521o >= 300000) {
                    this.f21523l.d();
                    f21521o = System.currentTimeMillis();
                    if ((System.currentTimeMillis() - this.f21525n.a(dn.f21373b)) - (((long) this.f21525n.a(dn.f21374c, 6)) * bg.f21111s) > 0) {
                        List<s> listA = this.f21523l.a();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<s> arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        JSONObject jSONObjectA = a();
                        if (jSONObjectA == null) {
                            throw new Exception("pluginJsonObject is null ");
                        }
                        boolean z7 = false;
                        try {
                            boolean zB = dk.b(this.j);
                            Iterator<String> itKeys = jSONObjectA.keys();
                            HashSet hashSet = new HashSet();
                            boolean z10 = false;
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (zB && next.endsWith("64")) {
                                    if (next.length() > 3) {
                                        hashSet.add(next.substring(0, next.length() - 3));
                                        sb2 = new StringBuilder();
                                        sb2.append(next.substring(0, next.length() - 3));
                                        str = ".32";
                                        sb2.append(str);
                                        hashSet.add(sb2.toString());
                                    }
                                    z10 = true;
                                } else if (!zB && next.endsWith("32")) {
                                    if (next.length() > 3) {
                                        hashSet.add(next.substring(0, next.length() - 3));
                                        sb2 = new StringBuilder();
                                        sb2.append(next.substring(0, next.length() - 3));
                                        str = ".64";
                                        sb2.append(str);
                                        hashSet.add(sb2.toString());
                                    }
                                    z10 = true;
                                } else if (zB && next.endsWith("v8")) {
                                    if (next.length() > 3) {
                                        hashSet.add(next.substring(0, next.length() - 3));
                                        sb2 = new StringBuilder();
                                        sb2.append(next.substring(0, next.length() - 3));
                                        str = ".v7";
                                        sb2.append(str);
                                        hashSet.add(sb2.toString());
                                    }
                                    z10 = true;
                                } else if (!zB && next.endsWith("v7")) {
                                    if (next.length() > 3) {
                                        hashSet.add(next.substring(0, next.length() - 3));
                                        sb2 = new StringBuilder();
                                        sb2.append(next.substring(0, next.length() - 3));
                                        str = ".v8";
                                        sb2.append(str);
                                        hashSet.add(sb2.toString());
                                    }
                                    z10 = true;
                                }
                            }
                            if (z10) {
                                Iterator it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    jSONObjectA.remove((String) it2.next());
                                }
                            }
                            z7 = z10;
                        } catch (Throwable unused2) {
                        }
                        Iterator<String> itKeys2 = jSONObjectA.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            s sVarA = o.a(jSONObjectA.optJSONObject(next2));
                            if (sVarA != null) {
                                if (z7 && !sVarA.f21482y && (next2.endsWith("32") || next2.endsWith("64") || next2.endsWith("v7") || next2.endsWith("v8"))) {
                                    sVarA.f21482y = true;
                                }
                                if (sVarA.f21479v) {
                                    arrayList4.add(next2);
                                }
                                if (!sVarA.f21482y) {
                                    arrayList3.add(sVarA);
                                }
                                int iIndexOf = listA.indexOf(sVarA);
                                if (iIndexOf < 0 || !sVarA.f21482y) {
                                    it = itKeys2;
                                    jSONObject = jSONObjectA;
                                    z3 = z7;
                                    if (sVarA.f21482y) {
                                        arrayList2.add(sVarA);
                                    }
                                } else {
                                    s sVar = listA.get(iIndexOf);
                                    if (dl.b(sVarA.f21463d, sVar.f21463d)) {
                                        int i9 = sVarA.f21481x;
                                        if (i9 != sVar.f21481x) {
                                            this.f21523l.c(sVarA.f21460a, i9);
                                        }
                                        if (!this.f21523l.d(sVarA.f21460a)) {
                                            arrayList2.add(sVarA);
                                        }
                                        it = itKeys2;
                                        jSONObject = jSONObjectA;
                                        z3 = z7;
                                    } else {
                                        jSONObject = jSONObjectA;
                                        z3 = z7;
                                        it = itKeys2;
                                        this.f21525n.a(dn.f21373b, System.currentTimeMillis(), true);
                                        int i10 = sVarA.f21481x;
                                        if (i10 != sVar.f21481x) {
                                            this.f21523l.c(sVarA.f21460a, i10);
                                        }
                                        arrayList.add(sVarA);
                                    }
                                    listA.remove(iIndexOf);
                                }
                                jSONObjectA = jSONObject;
                                z7 = z3;
                                itKeys2 = it;
                            }
                        }
                        for (s sVar2 : listA) {
                            if (!arrayList4.contains(sVar2.f21462c)) {
                                List<Integer> list = this.f21522i;
                                if (list != null) {
                                    list.add(Integer.valueOf(sVar2.f21460a));
                                }
                                this.k.a(sVar2.f21462c);
                            }
                        }
                        for (s sVar3 : arrayList3) {
                            if (!arrayList4.contains(sVar3.f21462c)) {
                                List<Integer> list2 = this.f21522i;
                                if (list2 != null) {
                                    list2.add(Integer.valueOf(sVar3.f21460a));
                                }
                                this.k.a(sVar3.f21462c);
                            }
                        }
                        ArrayList<s> arrayList5 = new ArrayList();
                        if (arrayList2.size() != 0) {
                            arrayList5.addAll(arrayList2);
                        }
                        if (arrayList.size() != 0) {
                            arrayList5.addAll(arrayList);
                        }
                        for (s sVar4 : arrayList5) {
                            if (sVar4 != null) {
                                if (arrayList.contains(sVar4)) {
                                    this.k.a(sVar4.f21460a, sVar4.f21463d, (PackageInfo) null);
                                } else if (arrayList2.contains(sVar4)) {
                                    a(sVar4);
                                }
                            }
                        }
                    } else {
                        this.k.c();
                        this.f21523l.b();
                    }
                }
            } finally {
                WeaponHI.iD();
            }
        }
    }

    private void a(s sVar) {
        q qVar;
        try {
            if (!TextUtils.isEmpty(sVar.j) && sVar.j.length() >= 10) {
                if (!this.f21524m.exists()) {
                    this.f21524m.mkdir();
                }
                File file = new File(this.f21524m, sVar.f21460a + "-" + sVar.f21463d + bg.k);
                File file2 = new File(this.f21524m, sVar.f21460a + "-" + sVar.f21463d + ".zip");
                boolean zA = l.a(this.j).a(sVar.f21468i, file);
                if (!zA) {
                    zA = l.a(this.j).a(sVar.f21468i, file);
                }
                if (zA) {
                    if (file2.exists()) {
                        file2.delete();
                    }
                    int iC = b.c(file.getAbsolutePath(), file2.getAbsolutePath(), c.a("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes("utf-8"), 2));
                    if (iC != 0) {
                        if (file2.exists()) {
                            file2.delete();
                        }
                        zA = false;
                    }
                    if (iC == 0 && file.exists()) {
                        file.delete();
                    }
                } else {
                    this.f21529s.put(Integer.valueOf(sVar.f21460a), new a(3));
                }
                String strA = f.a(file2);
                if (zA && sVar.j.equals(strA)) {
                    dl.a(file2.getAbsolutePath(), Boolean.TRUE);
                    sVar.f21464e = file2.getAbsolutePath();
                    if (this.k.a(sVar, (String) null, (String) null)) {
                        Map<Integer, a> map = this.f21529s;
                        if (map != null && !map.containsKey(Integer.valueOf(sVar.f21460a))) {
                            this.f21529s.put(Integer.valueOf(sVar.f21460a), new a(1));
                        }
                        this.f21525n.a(dn.f21373b, System.currentTimeMillis(), true);
                        return;
                    }
                    Map<Integer, a> map2 = this.f21529s;
                    if (map2 != null && !map2.containsKey(Integer.valueOf(sVar.f21460a))) {
                        this.f21529s.put(Integer.valueOf(sVar.f21460a), new a(4));
                    }
                    qVar = this.k;
                } else {
                    if (file.exists()) {
                        file.length();
                        file.delete();
                    }
                    qVar = this.k;
                }
                qVar.a(sVar.f21460a, sVar.f21463d, (PackageInfo) null);
                return;
            }
            this.k.a(sVar.f21460a, sVar.f21463d, (PackageInfo) null);
        } catch (Throwable unused) {
            this.k.a(sVar.f21460a, sVar.f21463d, (PackageInfo) null);
        }
    }
}
