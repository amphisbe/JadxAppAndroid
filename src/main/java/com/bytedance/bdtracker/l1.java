package com.bytedance.bdtracker;

import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17748d;

    public l1(boolean z3, boolean z7) {
        this.f17746b = z3;
        this.f17747c = z7;
        this.f17748d = false;
    }

    public abstract String a();

    public abstract boolean a(JSONObject jSONObject);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l1) {
            return Objects.equals(a(), ((l1) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public l1(boolean z3, boolean z7, boolean z10) {
        this.f17746b = z3;
        this.f17747c = z7;
        this.f17748d = z10;
    }
}
