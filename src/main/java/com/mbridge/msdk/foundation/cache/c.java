package com.mbridge.msdk.foundation.cache;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f25118i = 1;
    public static int j = 0;
    public static int k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f25119l = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f25120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25122c = 21;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25123d = j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<String> f25124e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f25125f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f25126g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<String> f25127h = new ArrayList();

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f25120a = copyOnWriteArrayList;
    }

    public String b() {
        List<String> list = this.f25127h;
        return list == null ? "" : list.toString();
    }

    public CopyOnWriteArrayList<CampaignEx> c() {
        return this.f25120a;
    }

    public String d() {
        List<String> list = this.f25126g;
        return list == null ? "" : list.toString();
    }

    public String e() {
        return this.f25121b;
    }

    public String f() {
        List<String> list = this.f25125f;
        return list == null ? "" : list.toString();
    }

    public int g() {
        return this.f25123d;
    }

    public String a() {
        ArrayList<String> arrayList = this.f25124e;
        return arrayList == null ? "" : arrayList.toString();
    }

    public void c(String str) {
        try {
            List<String> list = this.f25125f;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void b(String str) {
        try {
            List<String> list = this.f25126g;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void d(String str) {
        this.f25121b = str;
    }

    public void a(String str) {
        try {
            ArrayList<String> arrayList = this.f25124e;
            if (arrayList != null) {
                arrayList.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i7) {
        this.f25123d = i7;
    }
}
