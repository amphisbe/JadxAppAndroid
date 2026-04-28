package com.mbridge.msdk.interstitial.cache;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f26078b = "com.mbridge.msdk.interstitial.cache.a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f26079c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f26080a;

    private a() {
        try {
            Context contextD = c.m().d();
            if (contextD != null) {
                this.f26080a = e.a(g.a(contextD));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static synchronized a a() {
        try {
            if (f26079c == null) {
                f26079c = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26079c;
    }

    public void b(CampaignEx campaignEx, String str) {
        try {
            if (this.f26080a == null || campaignEx == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f26080a.a(campaignEx, str, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public List<CampaignEx> a(String str, int i7) {
        List<CampaignEx> listA;
        ArrayList arrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (listA = this.f26080a.a(str, i7, 0, 1)) == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                Iterator<CampaignEx> it = listA.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        e.printStackTrace();
        return arrayList;
    }

    public void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.f26080a.e(campaignEx.getId(), str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(List<CampaignEx> list, String str) {
        if (list == null || list.size() <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<CampaignEx> it = list.iterator();
        while (it.hasNext()) {
            a(it.next(), str);
        }
    }

    public void a(String str, List<CampaignEx> list) {
        try {
            if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
                return;
            }
            Iterator<CampaignEx> it = list.iterator();
            while (it.hasNext()) {
                b(it.next(), str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public synchronized void a(long j, String str) {
        try {
            if (this.f26080a != null && j != 0 && !TextUtils.isEmpty(str)) {
                this.f26080a.a(j, str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            p0.b(f26078b, e2.getMessage());
        }
    }
}
