package E4;

import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: renamed from: E4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0412j implements BillingClientStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4155k f2271a;

    public /* synthetic */ C0412j(C4155k c4155k) {
        this.f2271a = c4155k;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        y2.g.a("onBillingServiceDisconnected: 断开连接 开始重连");
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        try {
            int responseCode = billingResult.getResponseCode();
            C4155k c4155k = this.f2271a;
            if (responseCode == 0) {
                y2.g.a("onBillingSetupFinished: 连接成功");
                if (c4155k.isActive()) {
                    c4155k.resumeWith(Boolean.TRUE);
                }
            } else {
                y2.g.a("onBillingSetupFinished: 连接错误 开始重连");
                if (c4155k.isActive()) {
                    c4155k.resumeWith(Boolean.FALSE);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
