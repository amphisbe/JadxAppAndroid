package v2;

import A0.o;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.l;
import com.android.billingclient.api.zzcv;
import com.google.android.gms.internal.play_billing.zzan;
import com.google.android.gms.internal.play_billing.zzco;
import com.google.android.gms.internal.play_billing.zze;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* JADX INFO: renamed from: v2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC4514b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.a f38074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38075d;

    public /* synthetic */ CallableC4514b(com.android.billingclient.api.a aVar, String str, Object obj, int i7) {
        this.f38072a = i7;
        this.f38073b = str;
        this.f38075d = obj;
        this.f38074c = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzcv zzcvVarN;
        zzan zzanVar;
        androidx.viewpager.widget.b bVar;
        zzan zzanVar2;
        switch (this.f38072a) {
            case 0:
                com.android.billingclient.api.a aVar = this.f38074c;
                String str = this.f38073b;
                aVar.getClass();
                zze.zzk("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
                ArrayList arrayList = new ArrayList();
                boolean z3 = aVar.f12737o;
                boolean z7 = aVar.f12745w;
                PendingPurchasesParams pendingPurchasesParams = aVar.f12720B;
                pendingPurchasesParams.getClass();
                Bundle bundleZzd = zze.zzd(z3, z7, true, pendingPurchasesParams.f12641a, aVar.f12727c, aVar.f12724F.longValue());
                Exception exc = null;
                String string = null;
                while (true) {
                    try {
                        synchronized (aVar.f12725a) {
                            zzanVar = aVar.f12732h;
                            break;
                        }
                        if (zzanVar == null) {
                            zzcvVarN = aVar.n(com.android.billingclient.api.k.f12786m, 119, "Service has been reset to null", exc);
                        } else {
                            Bundle bundleZzj = aVar.f12737o ? zzanVar.zzj(true != aVar.f12745w ? 9 : 19, aVar.f12730f.getPackageName(), str, string, bundleZzd) : zzanVar.zzi(3, aVar.f12730f.getPackageName(), str, string);
                            o oVarA = l.a(bundleZzj, "getPurchase()");
                            BillingResult billingResult = (BillingResult) oVarA.f53c;
                            if (billingResult != com.android.billingclient.api.k.f12785l) {
                                zzcvVarN = aVar.n(billingResult, oVarA.f52b, "Purchase bundle invalid", exc);
                            } else {
                                ArrayList<String> stringArrayList = bundleZzj.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                ArrayList<String> stringArrayList2 = bundleZzj.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                ArrayList<String> stringArrayList3 = bundleZzj.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                boolean z10 = false;
                                for (int i7 = 0; i7 < stringArrayList2.size(); i7++) {
                                    String str2 = stringArrayList2.get(i7);
                                    String str3 = stringArrayList3.get(i7);
                                    zze.zzk("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i7))));
                                    try {
                                        Purchase purchase = new Purchase(str2, str3);
                                        if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                                            zze.zzl("BillingClient", "BUG: empty/null token!");
                                            z10 = true;
                                        }
                                        arrayList.add(purchase);
                                    } catch (JSONException e2) {
                                        zzcvVarN = aVar.n(com.android.billingclient.api.k.k, 51, "Got an exception trying to decode the purchase!", e2);
                                    }
                                }
                                if (z10) {
                                    aVar.C(26, 9, com.android.billingclient.api.k.k);
                                }
                                string = bundleZzj.getString("INAPP_CONTINUATION_TOKEN");
                                zze.zzk("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                                if (TextUtils.isEmpty(string)) {
                                    zzcvVarN = new zzcv(com.android.billingclient.api.k.f12785l, arrayList);
                                } else {
                                    exc = null;
                                }
                            }
                        }
                    } catch (DeadObjectException e10) {
                        zzcvVarN = aVar.n(com.android.billingclient.api.k.f12786m, 52, "Got exception trying to get purchases try to reconnect", e10);
                    } catch (Exception e11) {
                        zzcvVarN = aVar.n(com.android.billingclient.api.k.k, 52, "Got exception trying to get purchases try to reconnect", e11);
                    }
                }
                if (zzcvVarN.zzb() != null) {
                    ((PurchasesResponseListener) this.f38075d).onQueryPurchasesResponse(zzcvVarN.zza(), zzcvVarN.zzb());
                    return null;
                }
                ((PurchasesResponseListener) this.f38075d).onQueryPurchasesResponse(zzcvVarN.zza(), zzco.zzl());
                return null;
            default:
                com.android.billingclient.api.a aVar2 = this.f38074c;
                String str4 = this.f38073b;
                aVar2.getClass();
                zze.zzk("BillingClient", "Querying purchase history, item type: ".concat(String.valueOf(str4)));
                ArrayList arrayList2 = new ArrayList();
                boolean z11 = aVar2.f12737o;
                boolean z12 = aVar2.f12745w;
                PendingPurchasesParams pendingPurchasesParams2 = aVar2.f12720B;
                pendingPurchasesParams2.getClass();
                Bundle bundleZzd2 = zze.zzd(z11, z12, true, pendingPurchasesParams2.f12641a, aVar2.f12727c, aVar2.f12724F.longValue());
                Exception exc2 = null;
                String string2 = null;
                while (true) {
                    if (aVar2.f12735m) {
                        try {
                            synchronized (aVar2.f12725a) {
                                zzanVar2 = aVar2.f12732h;
                                break;
                            }
                            if (zzanVar2 == null) {
                                bVar = aVar2.m(com.android.billingclient.api.k.f12786m, 119, "Service reset to null", exc2);
                            } else {
                                Bundle bundleZzh = zzanVar2.zzh(6, aVar2.f12730f.getPackageName(), str4, string2, bundleZzd2);
                                o oVarA2 = l.a(bundleZzh, "getPurchaseHistory()");
                                BillingResult billingResult2 = (BillingResult) oVarA2.f53c;
                                if (billingResult2 != com.android.billingclient.api.k.f12785l) {
                                    aVar2.C(oVarA2.f52b, 11, billingResult2);
                                    bVar = new androidx.viewpager.widget.b(billingResult2, exc2, 21);
                                } else {
                                    ArrayList<String> stringArrayList4 = bundleZzh.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                    ArrayList<String> stringArrayList5 = bundleZzh.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                    ArrayList<String> stringArrayList6 = bundleZzh.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                    boolean z13 = false;
                                    for (int i9 = 0; i9 < stringArrayList5.size(); i9++) {
                                        String str5 = stringArrayList5.get(i9);
                                        String str6 = stringArrayList6.get(i9);
                                        zze.zzk("BillingClient", "Purchase record found for sku : ".concat(String.valueOf(stringArrayList4.get(i9))));
                                        try {
                                            PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord(str5, str6);
                                            if (TextUtils.isEmpty(purchaseHistoryRecord.getPurchaseToken())) {
                                                zze.zzl("BillingClient", "BUG: empty/null token!");
                                                z13 = true;
                                            }
                                            arrayList2.add(purchaseHistoryRecord);
                                        } catch (JSONException e12) {
                                            bVar = aVar2.m(com.android.billingclient.api.k.k, 51, "Got an exception trying to decode the purchase!", e12);
                                        }
                                    }
                                    if (z13) {
                                        aVar2.C(26, 11, com.android.billingclient.api.k.k);
                                    }
                                    string2 = bundleZzh.getString("INAPP_CONTINUATION_TOKEN");
                                    zze.zzk("BillingClient", "Continuation token: ".concat(String.valueOf(string2)));
                                    if (TextUtils.isEmpty(string2)) {
                                        bVar = new androidx.viewpager.widget.b(com.android.billingclient.api.k.f12785l, arrayList2, 21);
                                    } else {
                                        exc2 = null;
                                    }
                                }
                            }
                        } catch (DeadObjectException e13) {
                            bVar = aVar2.m(com.android.billingclient.api.k.f12786m, 59, "Got exception trying to get purchase history", e13);
                        } catch (Exception e14) {
                            bVar = aVar2.m(com.android.billingclient.api.k.k, 59, "Got exception trying to get purchase history", e14);
                        }
                    } else {
                        zze.zzl("BillingClient", "getPurchaseHistory is not supported on current device");
                        bVar = new androidx.viewpager.widget.b(com.android.billingclient.api.k.f12790q, exc2, 21);
                    }
                }
                ((PurchaseHistoryResponseListener) this.f38075d).onPurchaseHistoryResponse((BillingResult) bVar.f10327c, (ArrayList) bVar.f10326b);
                return null;
        }
    }
}
