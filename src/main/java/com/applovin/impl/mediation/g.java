package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.a3;
import com.applovin.impl.q2;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f14975c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14973a = Collections.synchronizedMap(new HashMap(16));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f14976d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f14977e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f14978f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f14979g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f14980h = new HashSet();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f14982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MaxAdFormat f14983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final JSONObject f14984d;

        public a(String str, String str2, q2 q2Var, com.applovin.impl.sdk.k kVar) {
            this.f14981a = str;
            this.f14982b = str2;
            JSONObject jSONObject = new JSONObject();
            this.f14984d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (q2Var == null) {
                this.f14983c = null;
            } else {
                this.f14983c = q2Var.getFormat();
                JsonUtils.putString(jSONObject, "format", q2Var.getFormat().getLabel());
            }
        }

        public JSONObject a() {
            return this.f14984d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f14981a.equals(aVar.f14981a) || !this.f14982b.equals(aVar.f14982b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.f14983c;
            MaxAdFormat maxAdFormat2 = aVar.f14983c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int iF = AbstractC3879d.f(this.f14981a.hashCode() * 31, 31, this.f14982b);
            MaxAdFormat maxAdFormat = this.f14983c;
            return iF + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.f14981a + "', operationTag='" + this.f14982b + "', format=" + this.f14983c + '}';
        }
    }

    public g(com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f14974b = kVar;
        this.f14975c = kVar.O();
    }

    public Collection a() {
        ArrayList arrayList;
        synchronized (this.f14979g) {
            try {
                arrayList = new ArrayList(this.f14980h.size());
                Iterator it = this.f14980h.iterator();
                while (it.hasNext()) {
                    arrayList.add(((a) it.next()).a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public Collection b() {
        Set setUnmodifiableSet;
        synchronized (this.f14976d) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f14978f);
        }
        return setUnmodifiableSet;
    }

    public Collection c() {
        Set setUnmodifiableSet;
        synchronized (this.f14976d) {
            try {
                HashSet hashSet = new HashSet(this.f14977e.size());
                Iterator it = this.f14977e.values().iterator();
                while (it.hasNext()) {
                    hashSet.add(((Class) it.next()).getName());
                }
                setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
        return setUnmodifiableSet;
    }

    public h a(a3 a3Var) {
        return a(a3Var, false);
    }

    public h a(a3 a3Var, boolean z3) {
        Class clsA;
        h hVar;
        if (a3Var != null) {
            String strC = a3Var.c();
            String strB = a3Var.b();
            if (TextUtils.isEmpty(strC)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14975c.b("MediationAdapterManager", "No adapter name provided for " + strB + ", not loading the adapter ");
                }
                return null;
            }
            if (TextUtils.isEmpty(strB)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14975c.b("MediationAdapterManager", "Unable to find default className for '" + strC + "'");
                }
                return null;
            }
            if (z3 && (hVar = (h) this.f14973a.get(strB)) != null) {
                return hVar;
            }
            synchronized (this.f14976d) {
                try {
                    if (!this.f14978f.contains(strB)) {
                        if (this.f14977e.containsKey(strB)) {
                            clsA = (Class) this.f14977e.get(strB);
                        } else {
                            clsA = a(strB);
                            if (clsA == null) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f14975c.k("MediationAdapterManager", "Adapter " + strC + " could not be loaded, class " + strB + " not found");
                                }
                                this.f14978f.add(strB);
                                return null;
                            }
                        }
                        h hVarA = a(a3Var, clsA, z3);
                        if (hVarA != null) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f14975c.a("MediationAdapterManager", "Loaded " + strC);
                            }
                            this.f14977e.put(strB, clsA);
                            if (z3) {
                                this.f14973a.put(a3Var.b(), hVarA);
                            }
                            return hVarA;
                        }
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f14975c.b("MediationAdapterManager", "Failed to load " + strC);
                        }
                        this.f14978f.add(strB);
                        return null;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f14975c.a("MediationAdapterManager", "Not attempting to load " + strC + " due to prior errors");
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException("No adapter spec specified");
    }

    public void a(String str, String str2, q2 q2Var) {
        synchronized (this.f14979g) {
            try {
                this.f14974b.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14974b.O().b("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
                }
                this.f14980h.add(new a(str, str2, q2Var, this.f14974b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private h a(a3 a3Var, Class cls, boolean z3) {
        try {
            return new h(a3Var, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.f14974b.y0()), z3, this.f14974b);
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("MediationAdapterManager", "Failed to load adapter: " + a3Var, th);
            return null;
        }
    }

    private Class a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            com.applovin.impl.sdk.o.h("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
