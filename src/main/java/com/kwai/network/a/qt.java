package com.kwai.network.a;

import android.content.Context;
import android.os.ConditionVariable;
import com.kuaishou.security.kste.export.KSTEApi;
import com.kuaishou.security.kste.logic.base.InitCommonKSTEParams;
import com.yxcorp.kuaishou.addfp.android.Orange;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class qt {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f23150e = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f23152b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConditionVariable f23154d = new ConditionVariable();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f23151a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConditionVariable f23153c = new ConditionVariable();

    public qt() {
        new ReentrantLock();
    }

    public void a(Context context) {
        if (this.f23151a) {
            return;
        }
        this.f23153c.open();
        InitCommonKSTEParams.Builder builder = InitCommonKSTEParams.builder();
        builder.appkey("adsense").context(context).did("").userId("17373383838111").appKPN("ad").appVer("1.0.0").initCallback(new rt(this));
        KSTEApi.registerBizId("adsense", "ad", "1e785005-09c5-42fb-9b5d-f66da1b3640d");
        KSTEApi.registerBizId("adsense", "ad", "fad53b68-1781-4fc7-968e-d93582d35cce");
        KSTEApi.initialize(builder);
        f23150e = true;
    }

    public synchronized byte[] b(Context context, byte[] bArr) {
        try {
            byte[] magicWrapper = new byte[0];
            if (context != null && bArr.length != 0) {
                if (f23150e) {
                    magicWrapper = KSTEApi.invoke("adsense", "ad", "fad53b68-1781-4fc7-968e-d93582d35cce", bArr, bArr.length + 200).getResult();
                }
                if (magicWrapper.length == 0) {
                    magicWrapper = Orange.getInstance().getMagicWrapper(context, bArr, 0, 0);
                }
                return magicWrapper;
            }
            return magicWrapper;
        } finally {
        }
    }

    public synchronized byte[] a(Context context, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (context != null && bArr.length != 0) {
            return Orange.getInstance().getMagicWrapper(context, bArr, 0, 1);
        }
        return bArr2;
    }
}
