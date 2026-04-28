package Q7;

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
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ba.d f6741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y1.h f6742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S7.e f6743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E7.a f6744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K7.a f6745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6749i;
    public boolean j;

    public h(Y1.h hVar, Ba.d dVar) {
        K7.a aVar;
        String string = UUID.randomUUID().toString();
        this.f6743c = new S7.e();
        this.f6746f = false;
        this.f6747g = false;
        this.f6742b = hVar;
        this.f6741a = dVar;
        this.f6748h = string;
        this.f6744d = new E7.a(null);
        c cVar = c.HTML;
        c cVar2 = (c) dVar.f597f;
        if (cVar2 == cVar || cVar2 == c.JAVASCRIPT) {
            aVar = new U7.a(string, 1);
            WebView webView = (WebView) dVar.f593b;
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            aVar.f4735e = new E7.a(webView);
        } else {
            aVar = new U7.b(string, Collections.unmodifiableMap((HashMap) dVar.f595d), (String) dVar.f596e);
        }
        this.f6745e = aVar;
        this.f6745e.h();
        S7.c.f7318c.f7319a.add(this);
        K7.a aVar2 = this.f6745e;
        S7.g gVar = S7.g.f7324a;
        WebView webViewG = aVar2.g();
        JSONObject jSONObject = new JSONObject();
        V7.b.b(jSONObject, "impressionOwner", (f) hVar.f8618b);
        V7.b.b(jSONObject, "mediaEventsOwner", (f) hVar.f8619c);
        V7.b.b(jSONObject, "creativeType", (d) hVar.f8620d);
        V7.b.b(jSONObject, "impressionType", (e) hVar.f8621e);
        V7.b.b(jSONObject, "isolateVerificationScripts", Boolean.FALSE);
        gVar.a(webViewG, "init", jSONObject, aVar2.f4732b);
    }

    @Override // Q7.b
    public final void b() {
        if (this.f6747g) {
            return;
        }
        this.f6744d.clear();
        if (!this.f6747g) {
            this.f6743c.f7321a.clear();
        }
        this.f6747g = true;
        K7.a aVar = this.f6745e;
        S7.g.f7324a.a(aVar.g(), "finishSession", aVar.f4732b);
        S7.c cVar = S7.c.f7318c;
        boolean z3 = cVar.f7320b.size() > 0;
        cVar.f7319a.remove(this);
        ArrayList arrayList = cVar.f7320b;
        arrayList.remove(this);
        if (z3 && arrayList.size() <= 0) {
            F2.f fVarC = F2.f.c();
            fVarC.getClass();
            W7.a aVar2 = W7.a.f8121g;
            aVar2.getClass();
            Handler handler = W7.a.f8123i;
            if (handler != null) {
                handler.removeCallbacks(W7.a.k);
                W7.a.f8123i = null;
            }
            aVar2.f8124a.clear();
            W7.a.f8122h.post(new p(aVar2, 10));
            S7.b bVar = S7.b.f7317e;
            bVar.f4086b = false;
            bVar.f4088d = null;
            H7.a aVar3 = (H7.a) fVarC.f2917d;
            aVar3.f3845b.getContentResolver().unregisterContentObserver(aVar3);
        }
        this.f6745e.f();
        this.f6745e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Q7.b
    public final void c(View view) {
        if (this.f6747g || ((View) this.f6744d.get()) == view) {
            return;
        }
        this.f6744d = new E7.a(view);
        K7.a aVar = this.f6745e;
        aVar.getClass();
        aVar.f4734d = System.nanoTime();
        aVar.f4733c = 1;
        Collection<h> collectionUnmodifiableCollection = Collections.unmodifiableCollection(S7.c.f7318c.f7319a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (h hVar : collectionUnmodifiableCollection) {
            if (hVar != this && ((View) hVar.f6744d.get()) == view) {
                hVar.f6744d.clear();
            }
        }
    }

    @Override // Q7.b
    public final void d() {
        if (this.f6746f || this.f6745e == null) {
            return;
        }
        this.f6746f = true;
        S7.c cVar = S7.c.f7318c;
        boolean z3 = cVar.f7320b.size() > 0;
        cVar.f7320b.add(this);
        if (!z3) {
            F2.f fVarC = F2.f.c();
            fVarC.getClass();
            S7.b bVar = S7.b.f7317e;
            bVar.f4088d = fVarC;
            bVar.f4086b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z7 = runningAppProcessInfo.importance == 100 || bVar.e();
            bVar.f4087c = z7;
            bVar.a(z7);
            W7.a.f8121g.getClass();
            W7.a.b();
            H7.a aVar = (H7.a) fVarC.f2917d;
            aVar.f3847d = aVar.a();
            aVar.b();
            aVar.f3845b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, aVar);
        }
        float f5 = F2.f.c().f2915b;
        K7.a aVar2 = this.f6745e;
        S7.g.f7324a.a(aVar2.g(), "setDeviceVolume", Float.valueOf(f5), aVar2.f4732b);
        K7.a aVar3 = this.f6745e;
        Date date = S7.a.f7311f.f7313b;
        aVar3.e(date != null ? (Date) date.clone() : null);
        this.f6745e.c(this, this.f6741a);
    }
}
