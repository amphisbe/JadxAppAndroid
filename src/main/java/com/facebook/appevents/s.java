package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.C;
import com.facebook.internal.C2996c;
import com.facebook.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2996c f19545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f19547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f19548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19549e;

    public s(C2996c attributionIdentifiers, String anonymousAppDeviceGUID) {
        Intrinsics.checkNotNullParameter(attributionIdentifiers, "attributionIdentifiers");
        Intrinsics.checkNotNullParameter(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.f19545a = attributionIdentifiers;
        this.f19546b = anonymousAppDeviceGUID;
        this.f19547c = new ArrayList();
        this.f19548d = new ArrayList();
    }

    public final synchronized void a(e event) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.f19547c.size() + this.f19548d.size() >= 1000) {
                this.f19549e++;
            } else {
                this.f19547c.add(event);
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final synchronized List b() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = this.f19547c;
            this.f19547c = new ArrayList();
            return arrayList;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final int c(C request, Context applicationContext, boolean z3, boolean z7) {
        boolean zAreEqual;
        if (Y4.a.b(this)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            synchronized (this) {
                try {
                    int i7 = this.f19549e;
                    L4.b bVar = L4.b.f5313a;
                    L4.b.b(this.f19547c);
                    this.f19548d.addAll(this.f19547c);
                    this.f19547c.clear();
                    JSONArray jSONArray = new JSONArray();
                    for (e eVar : this.f19548d) {
                        String str = eVar.f19511e;
                        if (str == null) {
                            zAreEqual = true;
                        } else {
                            String string = eVar.f19507a.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                            zAreEqual = Intrinsics.areEqual(B8.c.f(string), str);
                        }
                        if (!zAreEqual) {
                            Intrinsics.stringPlus("Event with invalid checksum: ", eVar);
                            v vVar = v.f19952a;
                        } else if (z3 || !eVar.f19508b) {
                            jSONArray.put(eVar.f19507a);
                        }
                    }
                    if (jSONArray.length() == 0) {
                        return 0;
                    }
                    d(request, applicationContext, i7, jSONArray, z7);
                    return jSONArray.length();
                } finally {
                }
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return 0;
        }
    }

    public final void d(C c5, Context context, int i7, JSONArray jSONArray, boolean z3) {
        JSONObject jSONObject;
        try {
            if (Y4.a.b(this)) {
                return;
            }
            try {
                HashMap map = O4.g.f6137a;
                jSONObject = O4.g.a(O4.f.f6135b, this.f19545a, this.f19546b, z3, context);
                if (this.f19549e > 0) {
                    jSONObject.put("num_skipped_events", i7);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            c5.f19388c = jSONObject;
            Bundle bundle = c5.f19389d;
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "events.toString()");
            bundle.putString("custom_events", string);
            c5.f19390e = string;
            Intrinsics.checkNotNullParameter(bundle, "<set-?>");
            c5.f19389d = bundle;
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
