package Za;

import E4.C0404b;
import M.AbstractC0561e0;
import M.C0581o0;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import a2.C0697b;
import a2.C0698c;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.work.impl.WorkDatabase_Impl;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.data.TurntableJiangliData;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkd;
import com.google.android.gms.internal.play_billing.zzks;
import com.google.android.gms.internal.play_billing.zzku;
import com.google.android.gms.internal.play_billing.zzli;
import com.google.android.gms.internal.play_billing.zzlk;
import com.google.android.gms.internal.play_billing.zzlq;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.mbridge.msdk.out.SDKInitStatusListener;
import i.C3661o;
import i4.C3670a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import l.AbstractC3833b;
import l.InterfaceC3832a;
import l5.C3845b;
import m.MenuC3888m;
import m4.C3917h;
import m5.C3920a;
import n4.C4019d;
import ob.C4155k;
import r0.C4299a;
import r0.C4307i;
import rb.InterfaceC4368e;
import t.AbstractC4428f;
import t.C4427e;
import t.C4429g;
import y2.AbstractC4670e;

/* JADX INFO: loaded from: classes4.dex */
public final class J implements SDKInitStatusListener, InterfaceC3832a, i1.b, N3.a, n2.h, pc.a, InterfaceC4368e, v2.i, SuccessContinuation, InterfaceC0603k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8937c;

    public /* synthetic */ J(int i7, Object obj, Object obj2) {
        this.f8935a = i7;
        this.f8937c = obj;
        this.f8936b = obj2;
    }

    public static /* synthetic */ void i(int i7) {
        String str = (i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = "valueParameters";
                break;
            case 2:
                objArr[0] = "typeParameters";
                break;
            case 3:
                objArr[0] = "signatureErrors";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                break;
            default:
                objArr[0] = "returnType";
                break;
        }
        if (i7 == 4) {
            objArr[1] = "getReturnType";
        } else if (i7 == 5) {
            objArr[1] = "getValueParameters";
        } else if (i7 == 6) {
            objArr[1] = "getTypeParameters";
        } else if (i7 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
        } else {
            objArr[1] = "getErrors";
        }
        if (i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static K k(List attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return attributes.isEmpty() ? K.f8939c : new K(attributes);
    }

    public void A(zzjz zzjzVar, int i7) {
        try {
            zzks zzksVar = (zzks) ((zzku) this.f8936b).zzn();
            zzksVar.zza(i7);
            this.f8936b = (zzku) zzksVar.zzf();
            z(zzjzVar);
        } catch (Throwable th) {
            zze.zzm("BillingLogger", "Unable to log.", th);
        }
    }

    public void B(zzkd zzkdVar) {
        if (zzkdVar == null) {
            return;
        }
        try {
            zzli zzliVarZzc = zzlk.zzc();
            zzliVarZzc.zzo((zzku) this.f8936b);
            zzliVarZzc.zzm(zzkdVar);
            ((D2.F) this.f8937c).t((zzlk) zzliVarZzc.zzf());
        } catch (Throwable th) {
            zze.zzm("BillingLogger", "Unable to log.", th);
        }
    }

    public void C(zzlq zzlqVar) {
        try {
            D2.F f5 = (D2.F) this.f8937c;
            zzli zzliVarZzc = zzlk.zzc();
            zzliVarZzc.zzo((zzku) this.f8936b);
            zzliVarZzc.zzp(zzlqVar);
            f5.t((zzlk) zzliVarZzc.zzf());
        } catch (Throwable th) {
            zze.zzm("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // n2.h
    public void a(int i7) {
        n2.f fVar = (n2.f) this.f8937c;
        if (i7 >= 40) {
            fVar.evictAll();
        } else {
            if (10 > i7 || i7 >= 20) {
                return;
            }
            fVar.trimToSize(fVar.size() / 2);
        }
    }

    @Override // n2.h
    public n2.c b(n2.b bVar) {
        n2.e eVar = (n2.e) ((n2.f) this.f8937c).get(bVar);
        if (eVar != null) {
            return new n2.c(eVar.f34883a, eVar.f34884b);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // pc.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(P9.c r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.J.c(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [P9.j, W9.p] */
    @Override // rb.InterfaceC4368e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object collect(rb.InterfaceC4369f r7, N9.d r8) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = r6.f8935a
            switch(r0) {
                case 16: goto L1d;
                default: goto L5;
            }
        L5:
            X6.B r0 = new X6.B
            java.lang.Object r1 = r6.f8937c
            r2 = 2
            r0.<init>(r7, r1, r2)
            java.lang.Object r7 = r6.f8936b
            rb.e r7 = (rb.InterfaceC4368e) r7
            java.lang.Object r7 = r7.collect(r0, r8)
            O9.a r8 = O9.a.f6161a
            if (r7 != r8) goto L1a
            goto L1c
        L1a:
            J9.A r7 = J9.A.f4453a
        L1c:
            return r7
        L1d:
            boolean r0 = r8 instanceof rb.C4380q
            if (r0 == 0) goto L30
            r0 = r8
            rb.q r0 = (rb.C4380q) r0
            int r1 = r0.f37128b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L30
            int r1 = r1 - r2
            r0.f37128b = r1
            goto L35
        L30:
            rb.q r0 = new rb.q
            r0.<init>(r6, r8)
        L35:
            java.lang.Object r8 = r0.f37127a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37128b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L4f
            if (r2 != r3) goto L47
            I4.d.u(r8)
            goto L9c
        L47:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L4f:
            sb.s r7 = r0.f37132f
            rb.f r2 = r0.f37131e
            Za.J r4 = r0.f37130d
            I4.d.u(r8)     // Catch: java.lang.Throwable -> L59
            goto L85
        L59:
            r8 = move-exception
            goto La3
        L5b:
            I4.d.u(r8)
            sb.s r8 = new sb.s
            N9.i r2 = r0.getContext()
            r8.<init>(r7, r2)
            java.lang.Object r2 = r6.f8936b     // Catch: java.lang.Throwable -> L9f
            P9.j r2 = (P9.j) r2     // Catch: java.lang.Throwable -> L9f
            r0.f37130d = r6     // Catch: java.lang.Throwable -> L9f
            r0.f37131e = r7     // Catch: java.lang.Throwable -> L9f
            r0.f37132f = r8     // Catch: java.lang.Throwable -> L9f
            r0.f37128b = r4     // Catch: java.lang.Throwable -> L9f
            r4 = 6
            kotlin.jvm.internal.InlineMarker.mark(r4)     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L9f
            r4 = 7
            kotlin.jvm.internal.InlineMarker.mark(r4)     // Catch: java.lang.Throwable -> L9f
            if (r2 != r1) goto L82
            goto L9e
        L82:
            r4 = r6
            r2 = r7
            r7 = r8
        L85:
            r7.releaseIntercepted()
            java.lang.Object r7 = r4.f8937c
            rb.e r7 = (rb.InterfaceC4368e) r7
            r8 = 0
            r0.f37130d = r8
            r0.f37131e = r8
            r0.f37132f = r8
            r0.f37128b = r3
            java.lang.Object r7 = r7.collect(r2, r0)
            if (r7 != r1) goto L9c
            goto L9e
        L9c:
            J9.A r1 = J9.A.f4453a
        L9e:
            return r1
        L9f:
            r7 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
        La3:
            r7.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.J.collect(rb.f, N9.d):java.lang.Object");
    }

    @Override // n2.h
    public void d(n2.b bVar, Bitmap bitmap, Map map) {
        int iK = T8.a.k(bitmap);
        n2.f fVar = (n2.f) this.f8937c;
        if (iK <= fVar.maxSize()) {
            fVar.put(bVar, new n2.e(bitmap, map, iK));
        } else {
            fVar.remove(bVar);
            ((n2.i) this.f8936b).c(bVar, bitmap, map, iK);
        }
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        switch (this.f8935a) {
            case 10:
                com.bumptech.glide.d.n0(adInfoModel);
                break;
            case 24:
                com.bumptech.glide.d.n0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.n0(adInfoModel);
                break;
        }
    }

    @Override // l.InterfaceC3832a
    public boolean g(AbstractC3833b abstractC3833b, MenuItem menuItem) {
        return ((InterfaceC3832a) this.f8936b).g(abstractC3833b, menuItem);
    }

    @Override // i1.b
    public List getCues(long j) {
        int iE = A0.A.e((ArrayList) this.f8937c, Long.valueOf(j), false);
        return iE == -1 ? Collections.emptyList() : (List) ((ArrayList) this.f8936b).get(iE);
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        A0.b.e(i7 >= 0);
        ArrayList arrayList = (ArrayList) this.f8937c;
        A0.b.e(i7 < arrayList.size());
        return ((Long) arrayList.get(i7)).longValue();
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return ((ArrayList) this.f8937c).size();
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        int i7;
        Long lValueOf = Long.valueOf(j);
        int i9 = A0.A.f7a;
        ArrayList arrayList = (ArrayList) this.f8937c;
        int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
        if (iBinarySearch < 0) {
            i7 = ~iBinarySearch;
        } else {
            int size = arrayList.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (((Comparable) arrayList.get(iBinarySearch)).compareTo(lValueOf) == 0);
            i7 = iBinarySearch;
        }
        if (i7 < arrayList.size()) {
            return i7;
        }
        return -1;
    }

    @Override // l.InterfaceC3832a
    public boolean h(AbstractC3833b abstractC3833b, MenuC3888m menuC3888m) {
        ViewGroup viewGroup = ((i.v) this.f8937c).f33094A;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        M.P.c(viewGroup);
        return ((InterfaceC3832a) this.f8936b).h(abstractC3833b, menuC3888m);
    }

    @Override // l.InterfaceC3832a
    public boolean l(AbstractC3833b abstractC3833b, MenuC3888m menuC3888m) {
        return ((InterfaceC3832a) this.f8936b).l(abstractC3833b, menuC3888m);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.datatransport.cct.CctBackendFactory m(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.J.m(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [i.i, java.lang.Object] */
    @Override // l.InterfaceC3832a
    public void n(AbstractC3833b abstractC3833b) {
        ((InterfaceC3832a) this.f8936b).n(abstractC3833b);
        i.v vVar = (i.v) this.f8937c;
        if (vVar.f33137w != null) {
            vVar.f33126l.getDecorView().removeCallbacks(vVar.f33138x);
        }
        if (vVar.f33136v != null) {
            C0581o0 c0581o0 = vVar.f33139y;
            if (c0581o0 != null) {
                c0581o0.b();
            }
            C0581o0 c0581o0A = AbstractC0561e0.a(vVar.f33136v);
            c0581o0A.a(0.0f);
            vVar.f33139y = c0581o0A;
            c0581o0A.d(new C3661o(this, 2));
        }
        vVar.f33128n.onSupportActionModeFinished(vVar.f33135u);
        vVar.f33135u = null;
        ViewGroup viewGroup = vVar.f33094A;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        M.P.c(viewGroup);
        vVar.J();
    }

    @Override // N3.a
    public void o(AdInfoModel ad, boolean z3) {
        int i7 = 1;
        N9.d dVar = null;
        switch (this.f8935a) {
            case 10:
                com.bumptech.glide.d.i0(ad);
                break;
            case 24:
                Intrinsics.checkNotNullParameter(ad, "ad");
                C4019d c4019d = PointTaskActivity.f19362g;
                RewardTaskModel rewardTaskModel = (RewardTaskModel) this.f8937c;
                PointTaskActivity pointTaskActivity = (PointTaskActivity) this.f8936b;
                pointTaskActivity.getClass();
                PointTaskActivity.t(rewardTaskModel);
                com.facebook.appevents.g.w(pointTaskActivity, new w4.r(pointTaskActivity, rewardTaskModel, dVar, i7));
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                RewardTaskModel rewardTaskModel2 = (RewardTaskModel) this.f8937c;
                y4.s sVar = (y4.s) this.f8936b;
                sVar.getClass();
                y4.s.u(rewardTaskModel2);
                com.facebook.appevents.g.u(sVar, new y4.h(sVar, rewardTaskModel2, dVar, i7));
                break;
        }
    }

    @Override // Pb.InterfaceC0603k
    public void onFailure(InterfaceC0602j call, IOException e2) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e2, "e");
        ((C4155k) this.f8936b).resumeWith(I4.d.e(e2));
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitFail(String str) {
        AdError adErrorJ = com.facebook.appevents.g.j(105, str);
        ((InitializationCompleteCallback) this.f8937c).onInitializationFailed(adErrorJ.getMessage());
        Log.w(MintegralMediationAdapter.TAG, adErrorJ.toString());
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitSuccess() {
        MintegralMediationAdapter.f19982b.setCoppaStatus((Context) this.f8936b, MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment() == 1);
        ((InitializationCompleteCallback) this.f8937c).onInitializationSucceeded();
    }

    @Override // Pb.InterfaceC0603k
    public void onResponse(InterfaceC0602j call, Pb.X response) {
        C4155k c4155k = (C4155k) this.f8936b;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            c4155k.resumeWith(((uc.a) this.f8937c).D(response));
        } catch (Throwable th) {
            c4155k.resumeWith(I4.d.e(th));
        }
    }

    public Object p(Class key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f8936b;
        Object obj = concurrentHashMap.get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = ((W9.l) this.f8937c).invoke(key);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(key, objInvoke);
        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        switch (this.f8935a) {
            case 10:
                com.bumptech.glide.d.k0(adInfoModel, str);
                break;
            case 24:
                com.bumptech.glide.d.k0(adInfoModel, str);
                break;
            default:
                com.bumptech.glide.d.k0(adInfoModel, str);
                break;
        }
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        switch (this.f8935a) {
            case 10:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
            case 24:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
        }
    }

    public int s(String key) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(key, "keyQualifiedName");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f8936b;
        Aa.b compute = new Aa.b(this, 14);
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(compute, "compute");
        Integer num = (Integer) concurrentHashMap.get(key);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(key);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    Object objInvoke = compute.invoke(key);
                    concurrentHashMap.putIfAbsent(key, Integer.valueOf(((Number) objInvoke).intValue()));
                    iIntValue = ((Number) objInvoke).intValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    @Override // N3.a
    public void t(AdInfoModel ad) {
        switch (this.f8935a) {
            case 10:
                Intrinsics.checkNotNullParameter(ad, "ad");
                TurntableJiangliData turntableJiangliData = (TurntableJiangliData) AbstractC4670e.a(TurntableJiangliData.class, (String) this.f8936b);
                if (turntableJiangliData != null) {
                    C0404b.q(((C3917h) this.f8937c).f34492a, turntableJiangliData.getJinbiXinxi(), "draw_video", new C3670a(17), 20);
                }
                break;
            case 24:
                com.bumptech.glide.d.h0(ad);
                break;
            default:
                com.bumptech.glide.d.h0(ad);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        v6.l lVar = (v6.l) this.f8937c;
        if (zBooleanValue) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean zBooleanValue2 = bool.booleanValue();
            v6.s sVar = lVar.f38240b;
            if (!zBooleanValue2) {
                sVar.getClass();
                throw new IllegalStateException("An invalid data collection token was used.");
            }
            sVar.f38292f.trySetResult(null);
            return ((Task) this.f8936b).onSuccessTask(lVar.f38243e.f38555a, new o7.h(this, 9));
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        Iterator it = B6.e.e(((File) lVar.f38245g.f548c).listFiles(v6.l.f38238r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        B6.e eVar = ((B6.c) lVar.f38249m.f593b).f542b;
        B6.c.a(B6.e.e(((File) eVar.f550e).listFiles()));
        B6.c.a(B6.e.e(((File) eVar.f551f).listFiles()));
        B6.c.a(B6.e.e(((File) eVar.f552g).listFiles()));
        lVar.f38253q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public String toString() {
        switch (this.f8935a) {
            case 19:
                String string = "[ ";
                if (((C4429g) this.f8936b) != null) {
                    for (int i7 = 0; i7 < 9; i7++) {
                        StringBuilder sbB = AbstractC4428f.b(string);
                        sbB.append(((C4429g) this.f8936b).f37400h[i7]);
                        sbB.append(" ");
                        string = sbB.toString();
                    }
                }
                StringBuilder sbC = AbstractC4428f.c(string, "] ");
                sbC.append((C4429g) this.f8936b);
                return sbC.toString();
            default:
                return super.toString();
        }
    }

    public Long u(String str) {
        C1.z zVarA = C1.z.a(1, "SELECT long_value FROM Preference where `key`=?");
        zVarA.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f8936b;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            Long lValueOf = null;
            if (cursorS0.moveToFirst() && !cursorS0.isNull(0)) {
                lValueOf = Long.valueOf(cursorS0.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        switch (this.f8935a) {
            case 10:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
            case 24:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
        }
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        switch (this.f8935a) {
            case 10:
                com.bumptech.glide.d.g0(adInfoModel);
                break;
            case 24:
                com.bumptech.glide.d.g0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.g0(adInfoModel);
                break;
        }
    }

    public ArrayList x(String str) {
        C1.z zVarA = C1.z.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            zVarA.O(1);
        } else {
            zVarA.g(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f8936b;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            ArrayList arrayList = new ArrayList(cursorS0.getCount());
            while (cursorS0.moveToNext()) {
                arrayList.add(cursorS0.getString(0));
            }
            return arrayList;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    public void y(C0698c c0698c) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f8936b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C0697b) this.f8937c).f(c0698c);
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
        }
    }

    public void z(zzjz zzjzVar) {
        if (zzjzVar == null) {
            return;
        }
        try {
            zzli zzliVarZzc = zzlk.zzc();
            zzliVarZzc.zzo((zzku) this.f8936b);
            zzliVarZzc.zza(zzjzVar);
            ((D2.F) this.f8937c).t((zzlk) zzliVarZzc.zzf());
        } catch (Throwable th) {
            zze.zzm("BillingLogger", "Unable to log.", th);
        }
    }

    public /* synthetic */ J(int i7, Object obj, Object obj2, boolean z3) {
        this.f8935a = i7;
        this.f8936b = obj;
        this.f8937c = obj2;
    }

    public /* synthetic */ J(int i7, boolean z3) {
        this.f8935a = i7;
    }

    public J(Context context, zzku zzkuVar) {
        this.f8935a = 21;
        D2.F f5 = new D2.F(6);
        try {
            o5.o.b(context);
            f5.f1255c = o5.o.a().c(C3920a.f34500e).a("PLAY_BILLING_LIBRARY", new C3845b("proto"), new l5.d() { // from class: com.android.billingclient.api.zzcm
                @Override // l5.d
                public final Object apply(Object obj) {
                    return ((zzlk) obj).zzh();
                }
            });
        } catch (Throwable unused) {
            f5.f1254b = true;
        }
        this.f8937c = f5;
        this.f8936b = zzkuVar;
    }

    public J(tc.e callFactory, uc.a parser) {
        this.f8935a = 13;
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.f8936b = callFactory;
        this.f8937c = parser;
    }

    public J(W9.l compute) {
        this.f8935a = 5;
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f8937c = compute;
        this.f8936b = new ConcurrentHashMap();
    }

    public J(WorkDatabase_Impl database, int i7) {
        this.f8935a = i7;
        switch (i7) {
            case 2:
                this.f8936b = database;
                Intrinsics.checkNotNullParameter(database, "database");
                this.f8937c = new C0697b(database, 6);
                break;
            default:
                this.f8936b = database;
                Intrinsics.checkNotNullParameter(database, "database");
                this.f8937c = new C0697b(database, 1);
                break;
        }
    }

    public J(C4427e c4427e) {
        this.f8935a = 19;
        this.f8937c = c4427e;
    }

    public J(int i7, n2.i iVar) {
        this.f8935a = 11;
        this.f8936b = iVar;
        this.f8937c = new n2.f(i7, this);
    }

    public J(int i7) {
        this.f8935a = i7;
        switch (i7) {
            case 23:
                this.f8937c = new AtomicInteger();
                this.f8936b = new AtomicInteger();
                break;
            default:
                this.f8936b = new ConcurrentHashMap();
                this.f8937c = new AtomicInteger(0);
                break;
        }
    }

    public J(AbstractC0685y abstractC0685y, List list, ArrayList arrayList, List list2) {
        this.f8935a = 20;
        if (abstractC0685y == null) {
            i(0);
            throw null;
        }
        if (list == null) {
            i(1);
            throw null;
        }
        if (list2 != null) {
            this.f8936b = list;
            this.f8937c = list2;
        } else {
            i(3);
            throw null;
        }
    }

    public J(Context context) {
        this.f8935a = 12;
        this.f8937c = null;
        this.f8936b = context;
    }

    public J(androidx.viewpager.widget.b bVar) {
        this.f8935a = 18;
        int iD = v6.g.d((Context) bVar.f10326b, "com.google.firebase.crashlytics.unity_version", "string");
        Context context = (Context) bVar.f10326b;
        if (iD != 0) {
            this.f8936b = "Unity";
            String string = context.getResources().getString(iD);
            this.f8937c = string;
            String strL = Z1.a.l("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strL, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.f8936b = "Flutter";
                this.f8937c = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.f8936b = null;
        this.f8937c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public J(W9.p pVar, InterfaceC4368e interfaceC4368e) {
        this.f8935a = 16;
        this.f8936b = (P9.j) pVar;
        this.f8937c = interfaceC4368e;
    }

    public J(EditText editText) {
        this.f8935a = 15;
        this.f8936b = editText;
        C4307i c4307i = new C4307i(editText);
        this.f8937c = c4307i;
        editText.addTextChangedListener(c4307i);
        if (C4299a.f36579b == null) {
            synchronized (C4299a.f36578a) {
                try {
                    if (C4299a.f36579b == null) {
                        C4299a c4299a = new C4299a();
                        try {
                            C4299a.f36580c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C4299a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C4299a.f36579b = c4299a;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C4299a.f36579b);
    }

    public J(String str, String str2, String[] strArr) {
        this.f8935a = 26;
        this.f8936b = str;
        this.f8937c = strArr;
    }
}
