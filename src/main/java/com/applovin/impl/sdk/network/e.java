package com.applovin.impl.sdk.network;

import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.a;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.applovin.impl.sdk.network.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f15914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f15915t;

    public static class a extends a.C0033a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f15916r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f15917s;

        public a(k kVar) {
            super(kVar);
            this.f15870h = ((Integer) kVar.a(l4.f14271B2)).intValue();
            this.f15871i = ((Integer) kVar.a(l4.f14264A2)).intValue();
            this.j = ((Integer) kVar.a(l4.f14338K2)).intValue();
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(String str) {
            this.f15865c = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a b(int i7) {
            this.j = i7;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a b(String str) {
            this.f15864b = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(String str) {
            this.f15863a = str;
            return this;
        }

        public a h(boolean z3) {
            this.f15917s = z3;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a b(boolean z3) {
            this.f15876p = z3;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a b(Map map) {
            this.f15866d = map;
            return this;
        }

        public a e(String str) {
            this.f15916r = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a c(int i7) {
            this.f15871i = i7;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a a(boolean z3) {
            this.f15874n = z3;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a(Map map) {
            this.f15867e = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(int i7) {
            this.f15870h = i7;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(JSONObject jSONObject) {
            this.f15868f = jSONObject;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            this.f15869g = obj;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(i4.a aVar) {
            this.f15877q = aVar;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0033a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a() {
            return new e(this);
        }
    }

    public e(a aVar) {
        super(aVar);
        this.f15914s = aVar.f15916r;
        this.f15915t = aVar.f15917s;
    }

    public static a b(k kVar) {
        return new a(kVar);
    }

    public String s() {
        return this.f15914s;
    }

    public boolean t() {
        return this.f15914s != null;
    }

    public boolean u() {
        return this.f15915t;
    }
}
