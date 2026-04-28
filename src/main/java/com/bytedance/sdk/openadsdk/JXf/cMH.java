package com.bytedance.sdk.openadsdk.JXf;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private JSONObject GEA;
    protected IListenerManager HFI;
    private String NJ;
    private String QgL;
    private String TH;
    private FilterWord VN;
    private int YF;
    private int blP;
    private String bzE;
    private String par;
    private hjQ uLe;
    public static FilterWord ZAy = new FilterWord("", "");
    public static int ed = 1;
    public static int JXf = 2;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static int f18317pc = 3;
    public static int ys = 4;
    private final Set<JXf> qQ = new HashSet();
    private final Set<ed> CjQ = new HashSet();
    private final Set<pc> JEb = new HashSet();
    private final Set<ZAy> cMH = new HashSet();

    public interface JXf {
        void ZAy(FilterWord filterWord);
    }

    public interface ZAy {
        void ZAy(List<FilterWord> list);
    }

    public interface ed {
        void ZAy(int i7);
    }

    public interface pc {
        void ZAy(String str);
    }

    private void cMH() {
        Iterator<JXf> it = this.qQ.iterator();
        while (it.hasNext()) {
            it.next().ZAy(this.VN);
        }
    }

    public int CjQ() {
        return this.YF;
    }

    public void HFI() {
        Iterator<ed> it = this.CjQ.iterator();
        while (it.hasNext()) {
            it.next().ZAy(ys);
        }
    }

    public boolean JEb() {
        return this.YF < this.blP;
    }

    public boolean JXf() {
        FilterWord filterWord = this.VN;
        return (filterWord == null || filterWord.equals(ZAy)) ? false : true;
    }

    public void ed(String str) {
        this.QgL = str;
    }

    public void pc() {
        if (!JXf() && !TextUtils.isEmpty(this.bzE)) {
            this.VN = new FilterWord("0:00", this.bzE);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.VN);
        if (!TextUtils.isEmpty(this.par)) {
            if (TextUtils.isEmpty(this.bzE)) {
                com.bytedance.sdk.openadsdk.JXf.ed.ZAy().ZAy(this.par, arrayList, this.QgL);
            } else {
                if (this.GEA == null) {
                    hjQ hjq = this.uLe;
                    if (hjq != null) {
                        this.GEA = hjq.Hfu();
                    } else {
                        try {
                            this.GEA = new JSONObject(this.NJ);
                        } catch (Throwable th) {
                            VN.ZAy("TTDislikeManager", "creative info to json exception", th);
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.JXf.ed.ZAy().ZAy(this.par, arrayList, this.GEA, this.bzE, this.QgL);
            }
        }
        if (!TextUtils.isEmpty(this.TH)) {
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                pc("onItemClickClosed");
            } else {
                qQ.ZAy zAyYs = com.bytedance.sdk.openadsdk.core.JEb.ed().ys(this.TH);
                if (zAyYs != null) {
                    zAyYs.ZAy();
                    com.bytedance.sdk.openadsdk.core.JEb.ed().HFI(this.TH);
                }
            }
        }
        Iterator<ed> it = this.CjQ.iterator();
        while (it.hasNext()) {
            it.next().ZAy(ed);
        }
        ZAy(ZAy);
        JXf("");
    }

    public String qQ() {
        return this.bzE;
    }

    public void ys() {
        Iterator<ed> it = this.CjQ.iterator();
        while (it.hasNext()) {
            it.next().ZAy(JXf);
        }
    }

    public void JXf(String str) {
        this.bzE = str;
        Iterator<pc> it = this.JEb.iterator();
        while (it.hasNext()) {
            it.next().ZAy(this.bzE);
        }
    }

    public void ZAy() {
        this.qQ.clear();
        this.CjQ.clear();
        this.JEb.clear();
        this.cMH.clear();
    }

    public FilterWord ed() {
        return this.VN;
    }

    public void ZAy(String str) {
        this.par = str;
    }

    public void ZAy(FilterWord filterWord) {
        this.VN = filterWord;
        cMH();
    }

    public void ZAy(JXf jXf) {
        this.qQ.add(jXf);
    }

    public void ZAy(ed edVar) {
        this.CjQ.add(edVar);
    }

    public void ZAy(pc pcVar) {
        this.JEb.add(pcVar);
    }

    public void ZAy(ZAy zAy) {
        this.cMH.add(zAy);
    }

    public void ZAy(List<FilterWord> list) {
        Iterator<ZAy> it = this.cMH.iterator();
        while (it.hasNext()) {
            it.next().ZAy(list);
        }
    }

    public IListenerManager ZAy(int i7) {
        if (this.HFI == null) {
            this.HFI = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().ZAy(i7));
        }
        return this.HFI;
    }

    public static void ZAy(final int i7, final String str, final qQ.ZAy zAy) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("DislikeClosed_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.JXf.cMH.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy ZAy2 = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy();
                    if (i7 != 6 || zAy == null) {
                        return;
                    }
                    try {
                        com.bytedance.sdk.openadsdk.multipro.aidl.ed.ed edVar = new com.bytedance.sdk.openadsdk.multipro.aidl.ed.ed(str, zAy);
                        IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(ZAy2.ZAy(6));
                        if (iListenerManagerAsInterface != null) {
                            iListenerManagerAsInterface.registerDisLikeClosedListener(str, edVar);
                        }
                    } catch (RemoteException e2) {
                        VN.JXf("TTDislikeManager", e2.getMessage());
                    }
                }
            }, 5);
        }
    }

    public static void ZAy(final int i7, final String str) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("DislikeClosed_unregisterMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.JXf.cMH.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy ZAy2 = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy();
                    if (i7 == 6) {
                        try {
                            IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(ZAy2.ZAy(6));
                            if (iListenerManagerAsInterface != null) {
                                iListenerManagerAsInterface.unregisterDisLikeClosedListener(str);
                            }
                        } catch (RemoteException unused) {
                        }
                    }
                }
            }, 5);
        }
    }

    private void pc(final String str) {
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.JXf.cMH.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (TextUtils.isEmpty(cMH.this.TH)) {
                        return;
                    }
                    cMH.this.ZAy(6).executeDisLikeClosedCallback(cMH.this.TH, str);
                } catch (Throwable th) {
                    VN.ZAy("TTDislikeManager", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void ZAy(String str, hjQ hjq) {
        this.NJ = str;
        this.uLe = hjq;
    }

    public void ZAy(int i7, int i9) {
        this.YF = i7;
        this.blP = i9;
    }
}
