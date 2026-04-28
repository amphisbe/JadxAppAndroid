package C1;

import D2.C0373c;
import L0.K;
import L0.S;
import M.AbstractC0561e0;
import a5.AbstractC0702b;
import android.app.Activity;
import android.app.DialogFragment;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.facebook.ads.MediaView;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.gyf.immersionbar.OSUtils;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import com.zhpan.bannerview.BannerViewPager;
import f4.C3440F;
import f9.C3474a;
import g0.C3498e;
import h0.AbstractC3574m;
import h0.C3575n;
import i.C3641C;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import m.MenuC3888m;
import n.C3997w0;
import n3.C4015c;
import pa.C4227c;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f781b;

    public /* synthetic */ p(Object obj, int i7) {
        this.f780a = i7;
        this.f781b = obj;
    }

    private final void f() {
    }

    public void a() {
        com.gyf.immersionbar.h hVar = (com.gyf.immersionbar.h) this.f781b;
        if (hVar == null || !hVar.f20733m) {
            return;
        }
        hVar.f20730h.getClass();
    }

    public L9.l b() {
        q qVar = (q) this.f781b;
        L9.l lVar = new L9.l();
        Cursor cursorM = qVar.f783a.m(new G1.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", 0), null);
        try {
            Cursor cursor = cursorM;
            while (cursor.moveToNext()) {
                lVar.add(Integer.valueOf(cursor.getInt(0)));
            }
            u0.e(cursorM, null);
            L9.l lVarF = AbstractC0702b.f(lVar);
            if (!lVarF.f5403a.isEmpty()) {
                if (((q) this.f781b).f790h == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                H1.k kVar = ((q) this.f781b).f790h;
                if (kVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                kVar.d();
            }
            return lVarF;
        } finally {
        }
    }

    public void c() {
        com.gyf.immersionbar.h hVar = (com.gyf.immersionbar.h) this.f781b;
        if (hVar != null) {
            hVar.h();
            if (OSUtils.isEMUI3_x() && hVar.f20733m && !hVar.f20728f && hVar.f20730h.f20708h) {
                hVar.d();
            } else {
                hVar.c();
            }
            a();
        }
    }

    public void d() {
        com.gyf.immersionbar.h hVar;
        com.gyf.immersionbar.h hVar2 = (com.gyf.immersionbar.h) this.f781b;
        if (hVar2 != null) {
            if (hVar2.f20723a != null) {
                int i7 = com.gyf.immersionbar.d.f20711d;
                ArrayList arrayList = com.gyf.immersionbar.c.f20710a.f20712a;
                if (arrayList != null) {
                    arrayList.remove(hVar2);
                }
                int i9 = com.gyf.immersionbar.j.f20735a;
                com.gyf.immersionbar.j jVar = com.gyf.immersionbar.i.f20734a;
                hVar2.f20730h.getClass();
                jVar.getClass();
            }
            if (hVar2.f20729g && (hVar = hVar2.f20727e) != null) {
                hVar.f20730h.getClass();
            }
            hVar2.f20733m = false;
            this.f781b = null;
        }
    }

    public void e() {
        com.gyf.immersionbar.h hVar = (com.gyf.immersionbar.h) this.f781b;
        if (hVar != null) {
            hVar.h();
            if (hVar.f20728f || !hVar.f20733m || hVar.f20730h == null) {
                return;
            }
            if (OSUtils.isEMUI3_x() && hVar.f20730h.f20709i) {
                hVar.d();
            } else {
                hVar.f20730h.getClass();
            }
        }
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    public final void run() {
        Set setB;
        Sb.a aVarC;
        long jNanoTime;
        Activity activity;
        int i7 = 12;
        ?? r7 = 0;
        switch (this.f780a) {
            case 0:
                ReentrantReadWriteLock.ReadLock lock = ((q) this.f781b).f783a.f824i.readLock();
                Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
                lock.lock();
                try {
                    try {
                    } catch (SQLiteException e2) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                        setB = K9.y.f4884a;
                    } catch (IllegalStateException e10) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                        setB = K9.y.f4884a;
                    }
                    if (((q) this.f781b).b() && ((q) this.f781b).f788f.compareAndSet(true, false) && !((q) this.f781b).f783a.g().getWritableDatabase().n()) {
                        H1.c writableDatabase = ((q) this.f781b).f783a.g().getWritableDatabase();
                        writableDatabase.h();
                        try {
                            setB = b();
                            writableDatabase.s();
                            if (setB.isEmpty()) {
                                return;
                            }
                            q qVar = (q) this.f781b;
                            synchronized (qVar.k) {
                                Iterator it = qVar.k.iterator();
                                while (it.hasNext()) {
                                    ((n) ((Map.Entry) it.next()).getValue()).a(setB);
                                    break;
                                }
                            }
                            return;
                        } finally {
                            writableDatabase.k();
                        }
                    }
                    return;
                } finally {
                    lock.unlock();
                    ((q) this.f781b).getClass();
                }
            case 1:
                C4015c c4015c = ((C7.b) this.f781b).f980e;
                c4015c.getClass();
                D7.b bVar = new D7.b(c4015c);
                com.facebook.applinks.a aVar = (com.facebook.applinks.a) c4015c.f34896c;
                bVar.f1506a = aVar;
                ((ArrayDeque) aVar.f19558c).add(bVar);
                if (((D7.a) aVar.f19559d) == null) {
                    aVar.u();
                    return;
                }
                return;
            case 2:
                Y1.h hVar = (Y1.h) this.f781b;
                hVar.getClass();
                while (true) {
                    try {
                        hVar.o((C0373c) ((ReferenceQueue) hVar.f8620d).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 3:
                I5.g gVar = (I5.g) this.f781b;
                gVar.f4045c = false;
                C3498e c3498e = ((BottomSheetBehavior) gVar.f4047e).f20106M;
                if (c3498e != null && c3498e.f(true)) {
                    gVar.c(gVar.f4044b);
                    return;
                }
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) gVar.f4047e;
                if (bottomSheetBehavior.f20105L == 2) {
                    bottomSheetBehavior.J(gVar.f4044b);
                    return;
                }
                return;
            case 4:
                K8.h refreshLayout = (K8.h) this.f781b;
                PageRefreshLayout pageRefreshLayout = refreshLayout.f4810c0;
                if (pageRefreshLayout == null) {
                    refreshLayout.o(2000, true, false);
                    return;
                }
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                W9.l lVar = pageRefreshLayout.f19157Z0;
                if (lVar == null) {
                    return;
                }
                lVar.invoke(pageRefreshLayout);
                return;
            case 5:
                C4015c c4015c2 = ((M7.a) this.f781b).f5766e;
                c4015c2.getClass();
                N7.b bVar2 = new N7.b(c4015c2);
                com.facebook.applinks.a aVar2 = (com.facebook.applinks.a) c4015c2.f34896c;
                bVar2.f5959a = aVar2;
                ((ArrayDeque) aVar2.f19558c).add(bVar2);
                if (((N7.a) aVar2.f19559d) == null) {
                    aVar2.u();
                    return;
                }
                return;
            case 6:
                K k = (K) this.f781b;
                S[] sArr = k.f5070r;
                int length = sArr.length;
                while (r7 < length) {
                    S s3 = sArr[r7];
                    s3.l(true);
                    V6.c cVar = s3.f5117i;
                    if (cVar != null) {
                        cVar.D(s3.f5113e);
                        s3.f5117i = null;
                        s3.f5116h = null;
                    }
                    r7++;
                }
                com.facebook.applinks.a aVar3 = k.k;
                R0.n nVar = (R0.n) aVar3.f19558c;
                if (nVar != null) {
                    nVar.release();
                    aVar3.f19558c = null;
                }
                aVar3.f19559d = null;
                return;
            case 7:
                P1.j jVar = (P1.j) this.f781b;
                jVar.f6294p = false;
                jVar.d();
                return;
            case 8:
                S.g gVar2 = (S.g) this.f781b;
                if (gVar2.f7152o) {
                    boolean z3 = gVar2.f7150m;
                    S.a aVar4 = gVar2.f7140a;
                    if (z3) {
                        gVar2.f7150m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar4.f7134e = jCurrentAnimationTimeMillis;
                        aVar4.f7136g = -1L;
                        aVar4.f7135f = jCurrentAnimationTimeMillis;
                        aVar4.f7137h = 0.5f;
                    }
                    if ((aVar4.f7136g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar4.f7136g + ((long) aVar4.f7138i)) || !gVar2.e()) {
                        gVar2.f7152o = false;
                        return;
                    }
                    boolean z7 = gVar2.f7151n;
                    ListView listView = gVar2.f7142c;
                    if (z7) {
                        gVar2.f7151n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar4.f7135f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar4.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - aVar4.f7135f;
                    aVar4.f7135f = jCurrentAnimationTimeMillis2;
                    gVar2.f7154q.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar4.f7133d));
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 9:
                break;
            case 10:
                C4015c c4015c3 = ((W7.a) this.f781b).f8128e;
                c4015c3.getClass();
                X7.b bVar3 = new X7.b(c4015c3);
                com.facebook.applinks.a aVar5 = (com.facebook.applinks.a) c4015c3.f34896c;
                bVar3.f8478a = aVar5;
                ((ArrayDeque) aVar5.f19558c).add(bVar3);
                if (((X7.a) aVar5.f19559d) == null) {
                    aVar5.u();
                    return;
                }
                return;
            case 11:
                ((b9.c) this.f781b).a(null);
                return;
            case 12:
                ViewPager viewPager = (ViewPager) this.f781b;
                viewPager.setScrollState(0);
                viewPager.populate();
                return;
            case 13:
                com.bumptech.glide.k kVar = (com.bumptech.glide.k) this.f781b;
                kVar.f16604c.i(kVar);
                return;
            case 14:
                MediaView mediaView = (MediaView) this.f781b;
                mediaView.removeAllViews();
                ((AdNativeComponentView) mediaView).mAdComponentViewApi = null;
                mediaView.mMediaViewApi = DynamicLoaderFactory.makeLoader(mediaView.mConstructorParams.getContext()).createMediaViewApi();
                mediaView.attachAdComponentViewApi(mediaView.mMediaViewApi);
                mediaView.mMediaViewApi.initialize(mediaView.mConstructorParams, mediaView);
                return;
            case 15:
                com.gyf.immersionbar.h hVar2 = (com.gyf.immersionbar.h) this.f781b;
                if (hVar2 == null || (activity = hVar2.f20723a) == null) {
                    return;
                }
                new com.gyf.immersionbar.a(activity);
                throw null;
            case 16:
                return;
            case 17:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f781b).f20398c.f31084g;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 18:
                ((C3474a) this.f781b).a(null);
                return;
            case 19:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f781b;
                String strB = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                if (TextUtils.isEmpty(strB)) {
                    androidx.work.r.c().b(ConstraintTrackingWorker.f10412f, "No worker to delegate to.", new Throwable[0]);
                    constraintTrackingWorker.f10416d.i(new androidx.work.n());
                    return;
                }
                ListenableWorker listenableWorkerA = constraintTrackingWorker.getWorkerFactory().a(constraintTrackingWorker.getApplicationContext(), strB, constraintTrackingWorker.f10413a);
                constraintTrackingWorker.f10417e = listenableWorkerA;
                if (listenableWorkerA == null) {
                    androidx.work.r.c().a(ConstraintTrackingWorker.f10412f, "No worker to delegate to.", new Throwable[0]);
                    constraintTrackingWorker.f10416d.i(new androidx.work.n());
                    return;
                }
                a2.j jVarL = S1.l.b(constraintTrackingWorker.getApplicationContext()).f7215c.u().l(constraintTrackingWorker.getId().toString());
                if (jVarL == null) {
                    constraintTrackingWorker.f10416d.i(new androidx.work.n());
                    return;
                }
                W1.c cVar2 = new W1.c(constraintTrackingWorker.getApplicationContext(), constraintTrackingWorker.getTaskExecutor(), constraintTrackingWorker);
                cVar2.b(Collections.singletonList(jVarL));
                if (!cVar2.a(constraintTrackingWorker.getId().toString())) {
                    androidx.work.r.c().a(ConstraintTrackingWorker.f10412f, AbstractC4549a.g("Constraints not met for delegate ", strB, ". Requesting retry."), new Throwable[0]);
                    constraintTrackingWorker.f10416d.i(new androidx.work.o());
                    return;
                }
                androidx.work.r.c().a(ConstraintTrackingWorker.f10412f, Z1.a.l("Constraints met for delegate ", strB), new Throwable[0]);
                try {
                    j6.c cVarStartWork = constraintTrackingWorker.f10417e.startWork();
                    cVarStartWork.addListener(new j6.b(i7, constraintTrackingWorker, cVarStartWork, r7), constraintTrackingWorker.getBackgroundExecutor());
                    return;
                } catch (Throwable th) {
                    androidx.work.r rVarC = androidx.work.r.c();
                    String str = ConstraintTrackingWorker.f10412f;
                    rVarC.a(str, AbstractC4549a.g("Delegated worker ", strB, " threw exception in startWork."), th);
                    synchronized (constraintTrackingWorker.f10414b) {
                        try {
                            if (constraintTrackingWorker.f10415c) {
                                androidx.work.r.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                                constraintTrackingWorker.f10416d.i(new androidx.work.o());
                            } else {
                                constraintTrackingWorker.f10416d.i(new androidx.work.n());
                            }
                            return;
                        } finally {
                        }
                    }
                }
            case 20:
                Z5.e eVar = DramaPlayActivity.f19263w;
                DramaPlayActivity dramaPlayActivity = (DramaPlayActivity) this.f781b;
                SparseArray sparseArray = dramaPlayActivity.f19274m;
                int size = sparseArray.size();
                for (int i9 = 0; i9 < size; i9++) {
                    sparseArray.keyAt(i9);
                    CustomOverlayChangeListener updateCustomOverlayAll = (CustomOverlayChangeListener) sparseArray.valueAt(i9);
                    Intrinsics.checkNotNullParameter(updateCustomOverlayAll, "$this$updateCustomOverlayAll");
                    updateCustomOverlayAll.immersiveMode(dramaPlayActivity.f19275n);
                }
                CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l);
                if (updateCustomOverlay != null) {
                    Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
                    updateCustomOverlay.onSpeedChanged(dramaPlayActivity.l().e());
                    updateCustomOverlay.onResolutionChanged(dramaPlayActivity.f19281t);
                    return;
                }
                return;
            case 21:
                ((C3440F) this.f781b).startPlay();
                return;
            case 22:
                ((C3498e) this.f781b).n(0);
                return;
            case 23:
                synchronized (this) {
                    ((AbstractC3574m) this.f781b).f32521b = false;
                    break;
                }
                while (true) {
                    Reference referencePoll = AbstractC3574m.f32518p.poll();
                    if (referencePoll == null) {
                        if (((AbstractC3574m) this.f781b).f32523d.isAttachedToWindow()) {
                            ((AbstractC3574m) this.f781b).c();
                            return;
                        }
                        View view = ((AbstractC3574m) this.f781b).f32523d;
                        R5.m mVar = AbstractC3574m.f32519q;
                        view.removeOnAttachStateChangeListener(mVar);
                        ((AbstractC3574m) this.f781b).f32523d.addOnAttachStateChangeListener(mVar);
                        return;
                    }
                    if (referencePoll instanceof C3575n) {
                        ((C3575n) referencePoll).a();
                    }
                }
                break;
            case 24:
                C3641C c3641c = (C3641C) this.f781b;
                i.r rVar = c3641c.f32957b;
                Menu menuQ = c3641c.q();
                MenuC3888m menuC3888m = menuQ instanceof MenuC3888m ? (MenuC3888m) menuQ : null;
                if (menuC3888m != null) {
                    menuC3888m.w();
                }
                try {
                    menuQ.clear();
                    if (!rVar.onCreatePanelMenu(0, menuQ) || !rVar.onPreparePanel(0, null, menuQ)) {
                        menuQ.clear();
                        break;
                    }
                    if (menuC3888m != null) {
                        menuC3888m.v();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (menuC3888m != null) {
                        menuC3888m.v();
                    }
                    throw th2;
                }
            case 25:
                C3997w0 c3997w0 = (C3997w0) this.f781b;
                c3997w0.f34836l = null;
                c3997w0.drawableStateChanged();
                return;
            case 26:
                ((Toolbar) this.f781b).w();
                return;
            case 27:
                ((BannerViewPager) this.f781b).i();
                return;
            case 28:
                ((t8.f) ((C4227c) this.f781b).f36094b).getPopupContentView().animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(100L).start();
                return;
            default:
                CircularProgressBar circularProgressBar = (CircularProgressBar) this.f781b;
                if (circularProgressBar.getIndeterminateMode()) {
                    Handler handler = circularProgressBar.f30553b;
                    if (handler != null) {
                        handler.postDelayed(circularProgressBar.f30551A, 1500L);
                    }
                    circularProgressBar.setProgressDirectionIndeterminateMode(CircularProgressBar.e(circularProgressBar.progressDirectionIndeterminateMode) ? y8.b.TO_LEFT : y8.b.TO_RIGHT);
                    if (CircularProgressBar.e(circularProgressBar.progressDirectionIndeterminateMode)) {
                        CircularProgressBar.h(circularProgressBar, 0.0f, 1500L, 12);
                        return;
                    } else {
                        CircularProgressBar.h(circularProgressBar, circularProgressBar.getProgressMax(), 1500L, 12);
                        return;
                    }
                }
                return;
        }
        while (true) {
            Sb.c cVar3 = (Sb.c) this.f781b;
            synchronized (cVar3) {
                aVarC = cVar3.c();
            }
            if (aVarC == null) {
                return;
            }
            Sb.b bVar4 = aVarC.f7385c;
            Intrinsics.checkNotNull(bVar4);
            Sb.c cVar4 = (Sb.c) this.f781b;
            boolean zIsLoggable = Sb.c.f7394i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                A4.i iVar = bVar4.f7387a.f7395a;
                jNanoTime = System.nanoTime();
                S3.b.d(aVarC, bVar4, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                Sb.c.a(cVar4, aVarC);
                if (zIsLoggable) {
                    A4.i iVar2 = bVar4.f7387a.f7395a;
                    S3.b.d(aVarC, bVar4, "finished run in ".concat(S3.b.t(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th3) {
                try {
                    A4.i iVar3 = cVar4.f7395a;
                    Intrinsics.checkNotNullParameter(this, "runnable");
                    ((ThreadPoolExecutor) iVar3.f153b).execute(this);
                    throw th3;
                } catch (Throwable th4) {
                    if (zIsLoggable) {
                        A4.i iVar4 = bVar4.f7387a.f7395a;
                        S3.b.d(aVarC, bVar4, "failed a run in ".concat(S3.b.t(System.nanoTime() - jNanoTime)));
                    }
                    throw th4;
                }
            }
        }
    }

    public p(Object obj) {
        this.f780a = 15;
        if (obj instanceof Activity) {
            if (((com.gyf.immersionbar.h) this.f781b) == null) {
                this.f781b = new com.gyf.immersionbar.h((Activity) obj);
                return;
            }
            return;
        }
        if (obj instanceof Fragment) {
            if (((com.gyf.immersionbar.h) this.f781b) == null) {
                if (obj instanceof DialogInterfaceOnCancelListenerC0786y) {
                    this.f781b = new com.gyf.immersionbar.h((DialogInterfaceOnCancelListenerC0786y) obj);
                    return;
                } else {
                    this.f781b = new com.gyf.immersionbar.h((Fragment) obj);
                    return;
                }
            }
            return;
        }
        if ((obj instanceof android.app.Fragment) && ((com.gyf.immersionbar.h) this.f781b) == null) {
            if (obj instanceof DialogFragment) {
                this.f781b = new com.gyf.immersionbar.h((DialogFragment) obj);
            } else {
                this.f781b = new com.gyf.immersionbar.h((android.app.Fragment) obj);
            }
        }
    }
}
