package G0;

import android.app.Activity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import c3.C1034b;
import com.applovin.impl.AbstractActivityC1111o;
import com.applovin.impl.AbstractActivityC1113p;
import com.applovin.impl.C1107m;
import com.applovin.impl.d2;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.privacy.cmp.a;
import com.bytedance.vodsetting.Module;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import l5.C3845b;
import r5.C4342a;
import r5.C4343b;
import r5.C4345d;
import r5.C4346e;
import r5.C4347f;
import r5.C4348g;
import r5.EnumC4344c;
import t5.C4442a;
import v5.C4525a;
import w5.InterfaceC4564b;
import y5.AbstractC4675a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements A0.k, OnPaidEventListener, k2.a, ConsentInformation.OnConsentInfoUpdateSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener, InterfaceC4564b, v5.f, Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3180d;

    public /* synthetic */ m(int i7, Object obj, Object obj2, Object obj3) {
        this.f3177a = i7;
        this.f3178b = obj;
        this.f3179c = obj2;
        this.f3180d = obj3;
    }

    @Override // com.applovin.impl.k2.a
    public void a(d2 d2Var, j2 j2Var) {
        switch (this.f3177a) {
            case 6:
                ((AbstractActivityC1111o) this.f3178b).a((com.applovin.impl.sdk.k) this.f3179c, (C1107m) this.f3180d, d2Var, j2Var);
                break;
            default:
                ((AbstractActivityC1113p) this.f3178b).a((List) this.f3179c, (com.applovin.impl.sdk.k) this.f3180d, d2Var, j2Var);
                break;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // v5.f
    public Object apply(Object obj) {
        long jInsert;
        v5.h hVar;
        EnumC4344c enumC4344c;
        EnumC4344c enumC4344c2;
        int i7 = 5;
        int i9 = 4;
        int i10 = 3;
        EnumC4344c enumC4344c3 = EnumC4344c.CACHE_FULL;
        int i11 = 2;
        Object obj2 = this.f3180d;
        int i12 = 0;
        Object obj3 = this.f3179c;
        Object obj4 = this.f3178b;
        int i13 = 1;
        switch (this.f3177a) {
            case 11:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                v5.h hVar2 = (v5.h) obj4;
                long jSimpleQueryForLong = hVar2.d().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar2.d().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C4525a c4525a = hVar2.f38200d;
                long j = c4525a.f38185a;
                o5.h hVar3 = (o5.h) obj3;
                String str = hVar3.f35494a;
                if (jSimpleQueryForLong >= j) {
                    hVar2.i(1L, enumC4344c3, str);
                    return -1L;
                }
                o5.i iVar = (o5.i) obj2;
                Long lE = v5.h.e(sQLiteDatabase, iVar);
                if (lE != null) {
                    jInsert = lE.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", iVar.f35503a);
                    contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(AbstractC4675a.a(iVar.f35505c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = iVar.f35504b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                o5.k kVar = hVar3.f35496c;
                byte[] bArr2 = kVar.f35513b;
                int length = bArr2.length;
                int i14 = c4525a.f38189e;
                boolean z3 = length <= i14;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(hVar3.f35497d));
                contentValues2.put("uptime_ms", Long.valueOf(hVar3.f35498e));
                contentValues2.put("payload_encoding", kVar.f35512a.f34141a);
                contentValues2.put(Module.ResponseKey.Code, hVar3.f35495b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z3));
                contentValues2.put("payload", z3 ? bArr2 : new byte[0]);
                contentValues2.put("product_id", hVar3.f35500g);
                contentValues2.put("pseudonymous_id", hVar3.f35501h);
                contentValues2.put("experiment_ids_clear_blob", hVar3.f35502i);
                contentValues2.put("experiment_ids_encrypted_blob", hVar3.j);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z3) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i14));
                    for (int i15 = 1; i15 <= iCeil; i15++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i15 - 1) * i14, Math.min(i15 * i14, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i15));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(hVar3.f35499f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 12:
                Cursor cursor = (Cursor) obj;
                v5.h hVar4 = (v5.h) obj4;
                hVar4.getClass();
                while (cursor.moveToNext()) {
                    long j9 = cursor.getLong(0);
                    int i16 = cursor.getInt(7) != 0 ? i13 : 0;
                    C1034b c1034b = new C1034b();
                    c1034b.f11997f = new HashMap();
                    String string = cursor.getString(i13);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c1034b.f11992a = string;
                    c1034b.f11995d = Long.valueOf(cursor.getLong(i11));
                    c1034b.f11996e = Long.valueOf(cursor.getLong(3));
                    if (i16 != 0) {
                        String string2 = cursor.getString(4);
                        c1034b.f11994c = new o5.k(string2 == null ? v5.h.f38196f : new C3845b(string2), cursor.getBlob(5));
                        hVar = hVar4;
                    } else {
                        String string3 = cursor.getString(4);
                        C3845b c3845b = string3 == null ? v5.h.f38196f : new C3845b(string3);
                        Cursor cursorQuery = hVar4.d().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j9)}, null, null, "sequence_num");
                        try {
                            Cursor cursor2 = cursorQuery;
                            ArrayList arrayList = new ArrayList();
                            int length2 = 0;
                            while (cursor2.moveToNext()) {
                                byte[] blob = cursor2.getBlob(0);
                                arrayList.add(blob);
                                length2 += blob.length;
                                break;
                            }
                            byte[] bArr3 = new byte[length2];
                            int i17 = 0;
                            int length3 = 0;
                            while (i17 < arrayList.size()) {
                                byte[] bArr4 = (byte[]) arrayList.get(i17);
                                ArrayList arrayList2 = arrayList;
                                v5.h hVar5 = hVar4;
                                System.arraycopy(bArr4, 0, bArr3, length3, bArr4.length);
                                length3 += bArr4.length;
                                i17++;
                                arrayList = arrayList2;
                                hVar4 = hVar5;
                            }
                            hVar = hVar4;
                            cursorQuery.close();
                            c1034b.f11994c = new o5.k(c3845b, bArr3);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        c1034b.f11993b = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        c1034b.f11998g = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        c1034b.f11999h = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        c1034b.f12000i = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        c1034b.j = cursor.getBlob(11);
                    }
                    ((ArrayList) obj3).add(new v5.b(j9, (o5.i) obj2, c1034b.f()));
                    hVar4 = hVar;
                    i11 = 2;
                    i13 = 1;
                }
                return null;
            default:
                Cursor cursor3 = (Cursor) obj;
                v5.h hVar6 = (v5.h) obj4;
                hVar6.getClass();
                while (true) {
                    HashMap map = (HashMap) obj3;
                    if (cursor3.moveToNext()) {
                        String string4 = cursor3.getString(i12);
                        int i18 = cursor3.getInt(1);
                        EnumC4344c enumC4344c4 = EnumC4344c.REASON_UNKNOWN;
                        if (i18 != 0) {
                            if (i18 == 1) {
                                enumC4344c4 = EnumC4344c.MESSAGE_TOO_OLD;
                            } else if (i18 == 2) {
                                enumC4344c = enumC4344c3;
                                enumC4344c2 = enumC4344c;
                            } else if (i18 == i10) {
                                enumC4344c4 = EnumC4344c.PAYLOAD_TOO_BIG;
                            } else if (i18 == i9) {
                                enumC4344c4 = EnumC4344c.MAX_RETRIES_REACHED;
                            } else if (i18 == i7) {
                                enumC4344c4 = EnumC4344c.INVALID_PAYLOD;
                            } else if (i18 == 6) {
                                enumC4344c4 = EnumC4344c.SERVER_ERROR;
                            } else {
                                com.facebook.appevents.i.d("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i18));
                            }
                            enumC4344c2 = enumC4344c3;
                            enumC4344c = enumC4344c4;
                        } else {
                            enumC4344c2 = enumC4344c3;
                            enumC4344c = enumC4344c4;
                        }
                        long j10 = cursor3.getLong(2);
                        if (!map.containsKey(string4)) {
                            map.put(string4, new ArrayList());
                        }
                        ((List) map.get(string4)).add(new C4345d(j10, enumC4344c));
                        enumC4344c3 = enumC4344c2;
                        i7 = 5;
                        i9 = 4;
                        i10 = 3;
                        i12 = 0;
                    } else {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            Y1.h hVar7 = (Y1.h) obj2;
                            if (!it.hasNext()) {
                                final long time = hVar6.f38198b.getTime();
                                SQLiteDatabase sQLiteDatabaseD = hVar6.d();
                                sQLiteDatabaseD.beginTransaction();
                                try {
                                    C4348g c4348g = (C4348g) v5.h.l(sQLiteDatabaseD.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new v5.f() { // from class: v5.e
                                        @Override // v5.f
                                        public final Object apply(Object obj5) {
                                            Cursor cursor4 = (Cursor) obj5;
                                            cursor4.moveToNext();
                                            return new C4348g(cursor4.getLong(0), time);
                                        }
                                    });
                                    sQLiteDatabaseD.setTransactionSuccessful();
                                    sQLiteDatabaseD.endTransaction();
                                    hVar7.f8618b = c4348g;
                                    hVar7.f8620d = new C4343b(new C4347f(hVar6.d().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar6.d().compileStatement("PRAGMA page_count").simpleQueryForLong(), C4525a.f38184f.f38185a));
                                    hVar7.f8621e = (String) hVar6.f38201e.get();
                                    return new C4342a((C4348g) hVar7.f8618b, Collections.unmodifiableList((ArrayList) hVar7.f8619c), (C4343b) hVar7.f8620d, (String) hVar7.f8621e);
                                } catch (Throwable th2) {
                                    sQLiteDatabaseD.endTransaction();
                                    throw th2;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            int i19 = C4346e.f36965c;
                            new ArrayList();
                            ((ArrayList) hVar7.f8619c).add(new C4346e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                        }
                    }
                }
                break;
        }
    }

    @Override // w5.InterfaceC4564b
    public Object execute() {
        C4442a c4442a = (C4442a) this.f3178b;
        v5.h hVar = (v5.h) c4442a.f37460d;
        hVar.getClass();
        o5.i iVar = (o5.i) this.f3179c;
        o5.h hVar2 = (o5.h) this.f3180d;
        String strConcat = "TRuntime.".concat("SQLiteEventStore");
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, "Storing event with priority=" + iVar.f35505c + ", name=" + hVar2.f35494a + " for destination " + iVar.f35503a);
        }
        ((Long) hVar.f(new m(11, hVar, hVar2, iVar))).getClass();
        c4442a.f37457a.a(iVar, 1, false);
        return null;
    }

    @Override // A0.k
    public void invoke(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        ((y) null).G();
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
    public void onConsentFormLoadFailure(FormError formError) {
        ((com.applovin.impl.privacy.cmp.a) this.f3178b).a((a.InterfaceC0028a) this.f3179c, (FormError) this.f3180d, formError);
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void onConsentInfoUpdateSuccess() {
        ((com.applovin.impl.privacy.cmp.a) this.f3178b).a((Activity) this.f3179c, (a.InterfaceC0028a) this.f3180d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        switch (this.f3177a) {
            case 1:
                AdInfoModel adInfo = (AdInfoModel) this.f3178b;
                Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
                InterstitialAd interstitialAd = (InterstitialAd) this.f3179c;
                Intrinsics.checkNotNullParameter(interstitialAd, "$interstitialAd");
                Ref.ObjectRef adUnitID = (Ref.ObjectRef) this.f3180d;
                Intrinsics.checkNotNullParameter(adUnitID, "$adUnitID");
                Intrinsics.checkNotNullParameter(adValue, "adValue");
                O3.c.a(adValue, adInfo, interstitialAd.getResponseInfo());
                O3.c.c(Constants.PLACEMENT_TYPE_INTERSTITIAL, (String) adUnitID.element, interstitialAd.getResponseInfo(), adValue);
                break;
            case 2:
                AdInfoModel adInfo2 = (AdInfoModel) this.f3178b;
                Intrinsics.checkNotNullParameter(adInfo2, "$adInfo");
                AppOpenAd ad = (AppOpenAd) this.f3179c;
                Intrinsics.checkNotNullParameter(ad, "$ad");
                Ref.ObjectRef adUnitID2 = (Ref.ObjectRef) this.f3180d;
                Intrinsics.checkNotNullParameter(adUnitID2, "$adUnitID");
                Intrinsics.checkNotNullParameter(adValue, "adValue");
                O3.c.a(adValue, adInfo2, ad.getResponseInfo());
                O3.c.c("AppOpen", (String) adUnitID2.element, ad.getResponseInfo(), adValue);
                break;
            case 3:
                AdInfoModel adInfo3 = (AdInfoModel) this.f3178b;
                Intrinsics.checkNotNullParameter(adInfo3, "$adInfo");
                NativeAd nativeAd = (NativeAd) this.f3179c;
                Intrinsics.checkNotNullParameter(nativeAd, "$nativeAd");
                Ref.ObjectRef adUnitID3 = (Ref.ObjectRef) this.f3180d;
                Intrinsics.checkNotNullParameter(adUnitID3, "$adUnitID");
                Intrinsics.checkNotNullParameter(adValue, "adValue");
                O3.c.a(adValue, adInfo3, nativeAd.getResponseInfo());
                O3.c.c("native", (String) adUnitID3.element, nativeAd.getResponseInfo(), adValue);
                break;
            default:
                AdInfoModel adInfo4 = (AdInfoModel) this.f3178b;
                Intrinsics.checkNotNullParameter(adInfo4, "$adInfo");
                RewardedAd rewardedAd = (RewardedAd) this.f3179c;
                Intrinsics.checkNotNullParameter(rewardedAd, "$rewardedAd");
                Ref.ObjectRef adUnitID4 = (Ref.ObjectRef) this.f3180d;
                Intrinsics.checkNotNullParameter(adUnitID4, "$adUnitID");
                Intrinsics.checkNotNullParameter(adValue, "adValue");
                O3.c.a(adValue, adInfo4, rewardedAd.getResponseInfo());
                O3.c.c(Constants.PLACEMENT_TYPE_REWARDED, (String) adUnitID4.element, rewardedAd.getResponseInfo(), adValue);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f3178b;
        if (zIsSuccessful) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (((AtomicBoolean) this.f3179c).getAndSet(true)) {
            ((CancellationTokenSource) this.f3180d).cancel();
        }
        return Tasks.forResult(null);
    }
}
