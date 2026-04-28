package G7;

import android.app.ActivityManager;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import com.facebook.appevents.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f3296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f3297b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E7.a f3299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K7.a f3300e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3304i;
    public boolean j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3298c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3301f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3302g = false;

    static {
        Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public j(c cVar, d dVar) {
        K7.a bVar;
        this.f3297b = cVar;
        this.f3296a = dVar;
        String string = UUID.randomUUID().toString();
        this.f3303h = string;
        this.f3299d = new E7.a(null);
        e eVar = dVar.f3270g;
        if (eVar == e.HTML || eVar == e.JAVASCRIPT) {
            bVar = new K7.b(string, 0);
            WebView webView = dVar.f3265b;
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            bVar.f4735e = new E7.a(webView);
        } else {
            bVar = new K7.c(string, Collections.unmodifiableMap(dVar.f3267d));
        }
        this.f3300e = bVar;
        this.f3300e.h();
        I7.c.f4082c.f4083a.add(this);
        K7.a aVar = this.f3300e;
        I7.g gVar = I7.g.f4091a;
        WebView webViewG = aVar.g();
        cVar.getClass();
        JSONObject jSONObject = new JSONObject();
        L7.b.b(jSONObject, "impressionOwner", cVar.f3259a);
        L7.b.b(jSONObject, "mediaEventsOwner", cVar.f3260b);
        L7.b.b(jSONObject, "creativeType", cVar.f3262d);
        L7.b.b(jSONObject, "impressionType", cVar.f3263e);
        L7.b.b(jSONObject, "isolateVerificationScripts", Boolean.valueOf(cVar.f3261c));
        gVar.a(webViewG, "init", jSONObject, aVar.f4732b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // G7.b
    public final void a(View view) {
        if (this.f3302g) {
            return;
        }
        n.a(view, "AdView is null");
        if (((View) this.f3299d.get()) == view) {
            return;
        }
        this.f3299d = new E7.a(view);
        K7.a aVar = this.f3300e;
        aVar.getClass();
        aVar.f4734d = System.nanoTime();
        aVar.f4733c = 1;
        Collection<j> collectionUnmodifiableCollection = Collections.unmodifiableCollection(I7.c.f4082c.f4083a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (j jVar : collectionUnmodifiableCollection) {
            if (jVar != this && ((View) jVar.f3299d.get()) == view) {
                jVar.f3299d.clear();
            }
        }
    }

    @Override // G7.b
    public final void b() {
        if (this.f3301f) {
            return;
        }
        this.f3301f = true;
        I7.c cVar = I7.c.f4082c;
        boolean z3 = cVar.f4084b.size() > 0;
        cVar.f4084b.add(this);
        if (!z3) {
            F2.f fVarB = F2.f.b();
            fVarB.getClass();
            I7.b bVar = I7.b.f4081e;
            bVar.f4088d = fVarB;
            bVar.f4086b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z7 = runningAppProcessInfo.importance == 100 || bVar.e();
            bVar.f4087c = z7;
            bVar.a(z7);
            M7.a.f5759g.getClass();
            M7.a.b();
            H7.a aVar = (H7.a) fVarB.f2917d;
            aVar.f3847d = aVar.a();
            aVar.b();
            aVar.f3845b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, aVar);
        }
        float f5 = F2.f.b().f2915b;
        K7.a aVar2 = this.f3300e;
        I7.g.f4091a.a(aVar2.g(), "setDeviceVolume", Float.valueOf(f5), aVar2.f4732b);
        K7.a aVar3 = this.f3300e;
        Date date = I7.a.f4075f.f4077b;
        aVar3.e(date != null ? (Date) date.clone() : null);
        this.f3300e.a(this, this.f3296a);
    }
}
