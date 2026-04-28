package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import com.applovin.impl.e4;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f15931b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MeasurementManager f15934e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TopicsManager f15937h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f15932c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f15933d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f15935f = new AtomicReference(new JSONArray());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f15936g = new d(this, null);

    public class a implements OutcomeReceiver {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().a("PrivacySandboxService", "Failed to register impression", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().a("PrivacySandboxService", "Successfully registered impression");
            }
        }
    }

    public class b implements OutcomeReceiver {
        public b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().a("PrivacySandboxService", "Failed to register click", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().a("PrivacySandboxService", "Successfully registered click");
            }
        }
    }

    public class c implements OutcomeReceiver {
        public c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().a("PrivacySandboxService", "Failed to register conversion", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().a("PrivacySandboxService", "Successfully registered conversion");
            }
        }
    }

    public class d implements OutcomeReceiver {
        private d() {
        }

        public void a(GetTopicsResponse getTopicsResponse) {
            List topics = getTopicsResponse.getTopics();
            int size = topics.size();
            r.this.f15930a.O();
            if (o.a()) {
                r.this.f15930a.O().d("PrivacySandboxService", size + " topic(s) received");
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = topics.iterator();
            while (it.hasNext()) {
                Topic topicH = A1.d.h(it.next());
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putInt(jSONObject, "id", topicH.getTopicId());
                JsonUtils.putLong(jSONObject, "model", topicH.getModelVersion());
                JsonUtils.putLong(jSONObject, "taxonomy", topicH.getTaxonomyVersion());
                jSONArray.put(jSONObject);
            }
            r.this.f15935f.set(jSONArray);
            r.this.b(((Boolean) r.this.f15930a.a(l4.f14291D6)).booleanValue(), ((Long) r.this.f15930a.a(l4.f14275B6)).longValue());
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            a(A1.d.g(obj));
        }

        public /* synthetic */ d(r rVar, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            String str;
            Long l9 = (Long) r.this.f15930a.a(l4.f14283C6);
            boolean z3 = l9.longValue() == -1;
            r.this.f15930a.O();
            if (o.a()) {
                o oVarO = r.this.f15930a.O();
                StringBuilder sb2 = new StringBuilder("Failed to retrieve topics");
                if (z3) {
                    str = "";
                } else {
                    str = ", retrying in " + l9 + " ms";
                }
                sb2.append(str);
                oVarO.a("PrivacySandboxService", sb2.toString(), exc);
            }
            if (z3) {
                return;
            }
            r.this.b(((Boolean) r.this.f15930a.a(l4.f14299E6)).booleanValue(), l9.longValue());
        }
    }

    public r(k kVar) {
        this.f15930a = kVar;
        this.f15931b = kVar.q0().a();
        Context contextO = k.o();
        this.f15934e = T.h.b(contextO.getSystemService(T.h.h()));
        this.f15937h = A1.d.i(contextO.getSystemService(A1.d.s()));
        if (((Boolean) kVar.a(l4.f14267A6)).booleanValue()) {
            b(((Boolean) kVar.a(l4.f14291D6)).booleanValue(), 0L);
        }
    }

    private boolean c(String str) {
        synchronized (this.f15933d) {
            try {
                if (this.f15932c.contains(str)) {
                    return false;
                }
                this.f15932c.add(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(List list) {
        a("register impression", new u(7, this, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        if (list == null || list.isEmpty() || this.f15934e == null || !e4.e(k.f15685D0)) {
            return;
        }
        this.f15930a.O();
        if (o.a()) {
            this.f15930a.O().a("PrivacySandboxService", "Registering impression...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f15934e.registerSource(Uri.parse((String) it.next()), null, this.f15931b, new a());
        }
    }

    public void b(List list, InputEvent inputEvent) {
        a("register click", new s(4, this, list, inputEvent));
    }

    public void b(String str) {
        a("register conversion trigger event", new u(8, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z3, long j) {
        a("retrieve topics", new z(this, z3, j, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, InputEvent inputEvent) {
        if (list == null || list.isEmpty() || this.f15934e == null || !e4.e(k.f15685D0)) {
            return;
        }
        this.f15930a.O();
        if (o.a()) {
            this.f15930a.O().a("PrivacySandboxService", "Registering click...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f15934e.registerSource(Uri.parse((String) it.next()), inputEvent, this.f15931b, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (TextUtils.isEmpty(str) || this.f15934e == null || !e4.e(k.f15685D0)) {
            return;
        }
        this.f15930a.O();
        if (o.a()) {
            Z1.a.y("Registering conversion: ", str, this.f15930a.O(), "PrivacySandboxService");
        }
        this.f15934e.registerTrigger(Uri.parse(str), this.f15931b, new c());
    }

    public JSONArray a() {
        return (JSONArray) this.f15935f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z3, long j) {
        if (this.f15937h == null) {
            return;
        }
        GetTopicsRequest getTopicsRequestBuild = A1.d.c().setShouldRecordObservation(z3).setAdsSdkName("AppLovin").build();
        if (j > 0) {
            this.f15930a.q0().a(new f6(this.f15930a, true, "getTopics", new u(6, this, getTopicsRequestBuild)), r5.b.OTHER, j);
        } else {
            this.f15937h.getTopics(getTopicsRequestBuild, this.f15931b, this.f15936g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(GetTopicsRequest getTopicsRequest) {
        this.f15937h.getTopics(getTopicsRequest, this.f15931b, this.f15936g);
    }

    private void a(String str, Runnable runnable) {
        try {
            this.f15930a.O();
            if (o.a()) {
                this.f15930a.O().a("PrivacySandboxService", "Running operation: " + str);
            }
            runnable.run();
        } catch (Throwable th) {
            this.f15930a.O();
            if (o.a()) {
                this.f15930a.O().a("PrivacySandboxService", "Failed to run operation: " + str, th);
            }
            if (c(str)) {
                this.f15930a.E().a("PrivacySandboxService", str, th);
            }
        }
    }
}
