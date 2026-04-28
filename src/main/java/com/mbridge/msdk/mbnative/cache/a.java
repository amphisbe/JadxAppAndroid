package com.mbridge.msdk.mbnative.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a extends b<String, List<Campaign>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f26385a = e.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26386b;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.cache.a$a, reason: collision with other inner class name */
    public class RunnableC0236a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f26387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26388b;

        public RunnableC0236a(List list, String str) {
            this.f26387a = list;
            this.f26388b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i7 = 0; i7 < this.f26387a.size(); i7++) {
                CampaignEx campaignEx = (CampaignEx) this.f26387a.get(i7);
                campaignEx.setCacheLevel(1);
                a.this.f26385a.a(campaignEx, this.f26388b, 1);
            }
        }
    }

    public a(int i7) {
        this.f26386b = i7;
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public List<Campaign> b(String str, int i7) {
        List<CampaignEx> listA = this.f26385a.a(str, i7, 2, this.f26386b);
        if (listA == null) {
            return null;
        }
        if (a(listA, 2)) {
            this.f26385a.a(str, 2, this.f26386b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listA);
        return arrayList;
    }

    public void a(List<CampaignEx> list, String str) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            CampaignEx campaignEx = list.get(i7);
            campaignEx.setCacheLevel(2);
            this.f26385a.a(campaignEx, str, 1);
        }
    }

    public boolean a(List<CampaignEx> list, int i7) {
        long jA;
        if (list != null && list.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long timestamp = list.get(0).getTimestamp();
            if (i7 != 1) {
                jA = i7 != 2 ? 0L : b();
            } else {
                jA = a();
            }
            if (jCurrentTimeMillis - timestamp > jA) {
                return true;
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public void a(String str, List<Campaign> list) {
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
            return;
        }
        this.f26385a.a(str, 1, this.f26386b, false);
        this.f26385a.a(str, 2, this.f26386b, false);
        for (int i7 = 0; i7 < list.size(); i7++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i7);
            campaignEx.setCacheLevel(1);
            this.f26385a.a(campaignEx, str, 1);
        }
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public void a(String str, List<Campaign> list, String str2) {
        boolean z3 = !TextUtils.isEmpty(str2);
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
            return;
        }
        this.f26385a.a(str, 1, this.f26386b, z3);
        this.f26385a.a(str, 2, this.f26386b, z3);
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new RunnableC0236a(list, str));
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public List<Campaign> a(String str, int i7) {
        List<CampaignEx> listA = this.f26385a.a(str, i7, 1, this.f26386b);
        if (listA == null) {
            return null;
        }
        if (a(listA, 1)) {
            a(listA, str);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listA);
        return arrayList;
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public void a(String str, Campaign campaign, String str2) {
        boolean z3 = !TextUtils.isEmpty(str2);
        if (campaign == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (this.f26385a.a(campaignEx.getId(), campaignEx.getTab(), str, campaignEx.getCacheLevel(), campaignEx.getType(), z3)) {
                this.f26385a.a(campaignEx.getId(), str, campaignEx.getCacheLevel(), this.f26386b, z3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
