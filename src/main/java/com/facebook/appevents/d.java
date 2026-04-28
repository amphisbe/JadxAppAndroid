package com.facebook.appevents;

import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Serializable {
    private static final long serialVersionUID = 20160803001L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19505d;

    public d(String jsonString, String str, boolean z3, boolean z7) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        this.f19502a = jsonString;
        this.f19503b = z3;
        this.f19504c = z7;
        this.f19505d = str;
    }

    private final Object readResolve() throws ObjectStreamException, JSONException {
        return new e(this.f19502a, this.f19505d, this.f19503b, this.f19504c);
    }
}
