package v7;

import C1.p;
import android.app.ActivityManager;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC4530b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D9.d f38334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.viewpager.widget.b f38335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y7.f f38336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E7.a f38337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A7.a f38338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f38341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f38342i;
    public boolean j;

    public i(androidx.viewpager.widget.b bVar, D9.d dVar) {
        A7.a bVar2;
        String string = UUID.randomUUID().toString();
        this.f38336c = new y7.f();
        this.f38339f = false;
        this.f38340g = false;
        this.f38335b = bVar;
        this.f38334a = dVar;
        this.f38341h = string;
        this.f38337d = new E7.a(null);
        c cVar = c.HTML;
        c cVar2 = (c) dVar.f1543h;
        if (cVar2 == cVar || cVar2 == c.JAVASCRIPT) {
            bVar2 = new A7.b(string);
            WebView webView = (WebView) dVar.f1538c;
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            bVar2.f239b = new E7.a(webView);
        } else {
            bVar2 = new A7.e(string, Collections.unmodifiableMap((HashMap) dVar.f1539d), (String) dVar.f1540e);
        }
        this.f38338e = bVar2;
        this.f38338e.g();
        y7.c.f39776c.f39777a.add(this);
        A7.a aVar = this.f38338e;
        y7.h hVar = y7.h.f39786a;
        WebView webViewF = aVar.f();
        JSONObject jSONObject = new JSONObject();
        B7.b.b(jSONObject, "impressionOwner", g.NATIVE);
        B7.b.b(jSONObject, "mediaEventsOwner", (g) bVar.f10326b);
        B7.b.b(jSONObject, "creativeType", (d) bVar.f10327c);
        B7.b.b(jSONObject, "impressionType", f.BEGIN_TO_RENDER);
        B7.b.b(jSONObject, "isolateVerificationScripts", Boolean.FALSE);
        hVar.a(webViewF, "init", jSONObject, aVar.f238a);
    }

    @Override // v7.AbstractC4530b
    public final void a(View view, e eVar) {
        y7.e eVar2;
        if (this.f38340g) {
            return;
        }
        y7.f fVar = this.f38336c;
        fVar.getClass();
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
        ArrayList arrayList = fVar.f39783a;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                eVar2 = null;
                break;
            } else {
                eVar2 = (y7.e) it.next();
                if (eVar2.f39779a.get() == view) {
                    break;
                }
            }
        }
        if (eVar2 == null) {
            arrayList.add(new y7.e(view, eVar));
        }
    }

    @Override // v7.AbstractC4530b
    public final void c() {
        if (this.f38340g) {
            return;
        }
        this.f38337d.clear();
        e();
        this.f38340g = true;
        A7.a aVar = this.f38338e;
        y7.h.f39786a.a(aVar.f(), "finishSession", aVar.f238a);
        y7.c cVar = y7.c.f39776c;
        boolean z3 = cVar.f39778b.size() > 0;
        cVar.f39777a.remove(this);
        ArrayList arrayList = cVar.f39778b;
        arrayList.remove(this);
        if (z3 && arrayList.size() <= 0) {
            F2.f fVarD = F2.f.d();
            fVarD.getClass();
            C7.b bVar = C7.b.f973g;
            bVar.getClass();
            Handler handler = C7.b.f975i;
            if (handler != null) {
                handler.removeCallbacks(C7.b.k);
                C7.b.f975i = null;
            }
            bVar.f976a.clear();
            C7.b.f974h.post(new p(bVar, 1));
            y7.b bVar2 = y7.b.f39775e;
            bVar2.f4086b = false;
            bVar2.f4088d = null;
            H7.a aVar2 = (H7.a) fVarD.f2917d;
            aVar2.f3845b.getContentResolver().unregisterContentObserver(aVar2);
        }
        this.f38338e.e();
        this.f38338e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v7.AbstractC4530b
    public final void d(View view) {
        if (this.f38340g) {
            return;
        }
        android.support.v4.media.session.a.a(view, "AdView is null");
        if (((View) this.f38337d.get()) == view) {
            return;
        }
        this.f38337d = new E7.a(view);
        A7.a aVar = this.f38338e;
        aVar.getClass();
        aVar.f243f = System.nanoTime();
        aVar.f242e = 1;
        Collection<i> collectionUnmodifiableCollection = Collections.unmodifiableCollection(y7.c.f39776c.f39777a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (i iVar : collectionUnmodifiableCollection) {
            if (iVar != this && ((View) iVar.f38337d.get()) == view) {
                iVar.f38337d.clear();
            }
        }
    }

    @Override // v7.AbstractC4530b
    public final void e() {
        if (this.f38340g) {
            return;
        }
        this.f38336c.f39783a.clear();
    }

    @Override // v7.AbstractC4530b
    public final void f() {
        if (this.f38339f) {
            return;
        }
        this.f38339f = true;
        y7.c cVar = y7.c.f39776c;
        boolean z3 = cVar.f39778b.size() > 0;
        cVar.f39778b.add(this);
        if (!z3) {
            F2.f fVarD = F2.f.d();
            fVarD.getClass();
            y7.b bVar = y7.b.f39775e;
            bVar.f4088d = fVarD;
            bVar.f4086b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z7 = runningAppProcessInfo.importance == 100 || bVar.e();
            bVar.f4087c = z7;
            bVar.a(z7);
            C7.b.f973g.getClass();
            C7.b.b();
            H7.a aVar = (H7.a) fVarD.f2917d;
            aVar.f3847d = aVar.a();
            aVar.b();
            aVar.f3845b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, aVar);
        }
        float f5 = F2.f.d().f2915b;
        A7.a aVar2 = this.f38338e;
        y7.h.f39786a.a(aVar2.f(), "setDeviceVolume", Float.valueOf(f5), aVar2.f238a);
        A7.a aVar3 = this.f38338e;
        Date date = y7.a.f39769f.f39771b;
        aVar3.b(date != null ? (Date) date.clone() : null);
        this.f38338e.c(this, this.f38334a);
    }
}
