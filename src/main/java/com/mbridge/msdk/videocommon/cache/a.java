package com.mbridge.msdk.videocommon.cache;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.videocommon.setting.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f30331b = "com.mbridge.msdk.videocommon.cache.a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f30332c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f30333a;

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.cache.a$a, reason: collision with other inner class name */
    public class RunnableC0302a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f30334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f30335b;

        public RunnableC0302a(String str, CampaignEx campaignEx) {
            this.f30334a = str;
            this.f30335b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.f30334a, this.f30335b);
        }
    }

    private a() {
        try {
            Context contextD = c.m().d();
            if (contextD != null) {
                this.f30333a = e.a(g.a(contextD));
            } else {
                p0.b(f30331b, "RewardCampaignCache get Context is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static a a() {
        if (f30332c == null) {
            synchronized (a.class) {
                try {
                    if (f30332c == null) {
                        f30332c = new a();
                    }
                } finally {
                }
            }
        }
        return f30332c;
    }

    public void b(String str, String str2) {
        if (this.f30333a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f30333a.a(str, str2);
    }

    public CopyOnWriteArrayList<CampaignEx> c(String str, int i7) {
        List<CampaignEx> listA;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (listA = this.f30333a.a(str, 0, 0, i7)) == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : listA) {
                    if (campaignEx != null) {
                        copyOnWriteArrayList2.add(campaignEx);
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e2) {
                e = e2;
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        e.printStackTrace();
        return copyOnWriteArrayList;
    }

    public synchronized void d(String str, String str2) {
        try {
            this.f30333a.f(str2, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public List<CampaignEx> b(String str, int i7, boolean z3) {
        return b(str, i7, z3, "");
    }

    public CopyOnWriteArrayList<CampaignEx> b(String str, int i7, boolean z3, String str2) {
        List<CampaignEx> listA;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            com.mbridge.msdk.videocommon.setting.a aVarC = b.b().c();
            long jE = aVarC != null ? aVarC.e() : 0L;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z3) {
                listA = this.f30333a.a(str, 0, 0, i7, str2);
            } else {
                listA = this.f30333a.a(str, 0, 0, i7, false);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (listA == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : listA) {
                    if (campaignEx != null && (campaignEx.getReadyState() == 0 || campaignEx.getLoadTimeoutState() == 1)) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = jCurrentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && jE >= timestamp)) {
                            copyOnWriteArrayList2.add(campaignEx);
                        }
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e2) {
                e = e2;
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        e.printStackTrace();
        return copyOnWriteArrayList;
    }

    public void a(String str, List<CampaignEx> list, String str2, int i7) {
        e eVar;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || TextUtils.isEmpty(str2) || (eVar = this.f30333a) == null) {
            return;
        }
        eVar.a(str, list, str2, i7);
    }

    public List<CampaignEx> c(String str, int i7, boolean z3) {
        return c(str, i7, z3, "");
    }

    public List<CampaignEx> c(String str, int i7, boolean z3, String str2) {
        long jA0;
        List<CampaignEx> listA;
        ArrayList arrayList = null;
        try {
            com.mbridge.msdk.setting.g gVarD = h.b().d(c.m().b());
            if (gVarD != null) {
                jA0 = gVarD.a0();
            } else {
                jA0 = h.b().a().a0();
            }
            long j = jA0 * 1000;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z3) {
                listA = this.f30333a.a(str, 0, 0, i7, str2);
            } else {
                listA = this.f30333a.a(str, 0, 0, i7, false);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (listA == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : listA) {
                    if (campaignEx != null && campaignEx.getReadyState() == 0) {
                        long plctb = campaignEx.getPlctb() * 1000;
                        long timestamp = jCurrentTimeMillis - campaignEx.getTimestamp();
                        if ((plctb <= 0 && j >= timestamp) || (plctb > 0 && plctb >= timestamp)) {
                            arrayList2.add(campaignEx);
                        }
                    }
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

    public void a(String str, List<CampaignEx> list) {
        e eVar;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (eVar = this.f30333a) == null) {
            return;
        }
        eVar.b(str, list);
    }

    public void a(String str, List<CampaignEx> list, String str2) {
        e eVar;
        try {
            if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (eVar = this.f30333a) == null) {
                return;
            }
            eVar.a(str, list, str2);
        } catch (Exception e2) {
            p0.b(f30331b, e2.getMessage());
        }
    }

    public List<CampaignEx> a(List<CampaignEx> list) {
        ArrayList arrayList = null;
        if (list == null) {
            return null;
        }
        try {
            com.mbridge.msdk.videocommon.setting.a aVarC = b.b().c();
            long jE = aVarC != null ? aVarC.e() : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (list.size() <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : list) {
                    if (campaignEx != null) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = jCurrentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && jE >= timestamp)) {
                            arrayList2.add(campaignEx);
                        }
                    }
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

    public void b(String str, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new RunnableC0302a(str, campaignEx));
    }

    public void b(String str) {
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> concurrentHashMapF;
        try {
            if (TextUtils.isEmpty(str) || (concurrentHashMapF = this.f30333a.f(str)) == null || concurrentHashMapF.size() <= 0) {
                return;
            }
            com.mbridge.msdk.setting.g gVarD = h.b().d(c.m().b());
            if (gVarD == null) {
                gVarD = h.b().a();
            }
            long jA0 = gVarD != null ? gVarD.a0() : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (com.mbridge.msdk.foundation.entity.c cVar : concurrentHashMapF.values()) {
                if (cVar != null) {
                    long jE = cVar.e();
                    if (jE <= 0) {
                        jE = jA0;
                    }
                    if ((jE * 1000) + cVar.f() < jCurrentTimeMillis && !TextUtils.isEmpty(cVar.a())) {
                        p0.b("HBOPTIMIZE", "不在有效期范围内 删除" + cVar.a());
                        d(str, cVar.a());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public List<com.mbridge.msdk.foundation.entity.c> a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return this.f30333a.d(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public void c(String str, String str2) {
        e eVar = this.f30333a;
        if (eVar != null) {
            eVar.c(str, str2);
        }
    }

    public int a(String str, int i7, boolean z3, String str2) {
        List<CampaignEx> listA;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            if (z3) {
                listA = this.f30333a.a(str, 0, 0, i7, str2);
            } else {
                listA = this.f30333a.a(str, 0, 0, i7, false);
            }
            if (listA == null) {
                return 0;
            }
            for (CampaignEx campaignEx : listA) {
                if (campaignEx != null && campaignEx.getReadyState() == 0) {
                    arrayList.add(campaignEx);
                }
            }
            return arrayList.size();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public synchronized void b(String str, int i7) {
        try {
            try {
                com.mbridge.msdk.setting.g gVarD = h.b().d(c.m().b());
                if (gVarD == null) {
                    gVarD = h.b().a();
                }
                int iF = gVarD.f();
                if (iF == 0) {
                    return;
                }
                List<CampaignEx> listB = this.f30333a.b(str, i7, iF == 2);
                if (listB != null && listB.size() > 0) {
                    for (CampaignEx campaignEx : listB) {
                        String requestIdNotice = campaignEx.getRequestIdNotice();
                        String id = campaignEx.getId();
                        com.mbridge.msdk.videocommon.a.e(campaignEx.getCampaignUnitId() + "_" + id + "_" + requestIdNotice + "_" + campaignEx.getCMPTEntryUrl());
                    }
                }
                this.f30333a.a(str, i7, iF == 2);
            } catch (Exception e2) {
                p0.b(f30331b, e2.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public List<CampaignEx> a(String str, int i7, boolean z3) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f30333a.a(str, 0, 0, i7, z3);
        } catch (Exception e2) {
            p0.b(f30331b, e2.getLocalizedMessage());
            return null;
        }
    }

    public void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (campaignEx.isBidCampaign()) {
                    com.mbridge.msdk.foundation.same.buffer.b.c(str, campaignEx.getRequestId());
                }
                String localRequestId = campaignEx.getLocalRequestId();
                if (!TextUtils.isEmpty(localRequestId)) {
                    boolean z3 = true;
                    if (campaignEx.getSecondRequestIndex() != 1 && !localRequestId.contains("label_second")) {
                        z3 = false;
                    }
                    if (localRequestId.contains("label_second")) {
                        localRequestId = localRequestId.replace("label_second", "");
                    }
                    if (z3) {
                        this.f30333a.a(str, localRequestId, localRequestId + "label_second");
                        return;
                    }
                    this.f30333a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
                    return;
                }
                this.f30333a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String localRequestId = campaignEx.getLocalRequestId();
                if (!TextUtils.isEmpty(localRequestId)) {
                    boolean z3 = true;
                    if (campaignEx.getSecondRequestIndex() != 1 && !localRequestId.contains("label_second")) {
                        z3 = false;
                    }
                    if (localRequestId.contains("label_second")) {
                        localRequestId = localRequestId.replace("label_second", "");
                    }
                    if (z3) {
                        this.f30333a.a(str, localRequestId, localRequestId + "label_second");
                        return;
                    }
                    this.f30333a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
                    return;
                }
                this.f30333a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getId())) {
                    return;
                }
                this.f30333a.d(campaignEx.getId(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2)) {
                List<com.mbridge.msdk.foundation.entity.c> listD = this.f30333a.d(str);
                if (str2.contains("label_second")) {
                    String strReplace = str2.replace("label_second", "");
                    if (listD != null && !listD.isEmpty() && !TextUtils.isEmpty(strReplace)) {
                        Iterator<com.mbridge.msdk.foundation.entity.c> it = listD.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                com.mbridge.msdk.foundation.entity.c next = it.next();
                                if (strReplace.equals(next.d())) {
                                    d(str, next.a());
                                    com.mbridge.msdk.foundation.same.buffer.b.c(str, next.a());
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    String strConcat = str2.concat("label_second");
                    if (listD != null && !listD.isEmpty() && !TextUtils.isEmpty(strConcat)) {
                        Iterator<com.mbridge.msdk.foundation.entity.c> it2 = listD.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (strConcat.equals(it2.next().d())) {
                                    Iterator<com.mbridge.msdk.foundation.entity.c> it3 = listD.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            com.mbridge.msdk.foundation.entity.c next2 = it3.next();
                                            if (str2.equals(next2.d())) {
                                                d(str, next2.a());
                                                com.mbridge.msdk.foundation.same.buffer.b.c(str, next2.a());
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            p0.b("videoCache", e2.getMessage());
        }
    }

    public void a(String str, int i7) {
        int size;
        try {
            List<com.mbridge.msdk.foundation.entity.c> listD = this.f30333a.d(str);
            if (listD == null || listD.size() <= 0 || (size = listD.size() - i7) <= 0) {
                return;
            }
            for (int i9 = 0; i9 < size; i9++) {
                d(str, listD.get(i9).a());
                com.mbridge.msdk.foundation.same.buffer.b.c(str, listD.get(i9).a());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(String str, String str2, List<CampaignEx> list) {
        try {
            if (TextUtils.isEmpty(str2) || list == null || list.size() <= 0) {
                return;
            }
            this.f30333a.a(list, str, str2, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public synchronized void a(long j, String str) {
        try {
            this.f30333a.b(j, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            p0.b(f30331b, e2.getMessage());
        }
    }
}
