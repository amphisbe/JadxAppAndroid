package v7;

import a.AbstractC0687a;
import n6.C4034b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: v7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4529a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f38307a;

    public C4529a(i iVar) {
        this.f38307a = iVar;
    }

    public static C4529a a(AbstractC4530b abstractC4530b) {
        i iVar = (i) abstractC4530b;
        android.support.v4.media.session.a.a(abstractC4530b, "AdSession is null");
        if (iVar.f38338e.f240c != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        android.support.v4.media.session.a.e(iVar);
        C4529a c4529a = new C4529a(iVar);
        iVar.f38338e.f240c = c4529a;
        return c4529a;
    }

    public final void b() {
        i iVar = this.f38307a;
        android.support.v4.media.session.a.e(iVar);
        iVar.f38335b.getClass();
        if (!iVar.f38339f || iVar.f38340g) {
            try {
                iVar.f();
            } catch (Exception unused) {
            }
        }
        if (!iVar.f38339f || iVar.f38340g) {
            return;
        }
        if (iVar.f38342i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
        A7.a aVar = iVar.f38338e;
        y7.h.f39786a.a(aVar.f(), "publishImpressionEvent", aVar.f238a);
        iVar.f38342i = true;
    }

    public final void c() {
        i iVar = this.f38307a;
        android.support.v4.media.session.a.c(iVar);
        iVar.f38335b.getClass();
        if (iVar.j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
        A7.a aVar = iVar.f38338e;
        y7.h.f39786a.a(aVar.f(), "publishLoadedEvent", null, aVar.f238a);
        iVar.j = true;
    }

    public final void d(C4034b c4034b) {
        i iVar = this.f38307a;
        android.support.v4.media.session.a.c(iVar);
        iVar.f38335b.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", false);
            jSONObject.put("autoPlay", true);
            jSONObject.put("position", w7.d.STANDALONE);
        } catch (JSONException e2) {
            AbstractC0687a.b("VastProperties: JSON error", e2);
        }
        if (iVar.j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
        A7.a aVar = iVar.f38338e;
        y7.h.f39786a.a(aVar.f(), "publishLoadedEvent", jSONObject, aVar.f238a);
        iVar.j = true;
    }
}
