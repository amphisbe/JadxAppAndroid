package com.facebook.internal;

import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B8.c f19623c = new B8.c(23);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f19624d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StringBuilder f19626b;

    public E() {
        com.facebook.H behavior = com.facebook.H.f19423a;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter("Request", ITTVideoEngineEventSource.KEY_TAG);
        AbstractC3003j.k("Request", ITTVideoEngineEventSource.KEY_TAG);
        this.f19625a = Intrinsics.stringPlus("FacebookSDK.", "Request");
        this.f19626b = new StringBuilder();
    }

    public final void a(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Object[] args = {key, value};
        Intrinsics.checkNotNullParameter("  %s:\t%s\n", "format");
        Intrinsics.checkNotNullParameter(args, "args");
        c();
    }

    public final void b() {
        String string = this.f19626b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "contents.toString()");
        Intrinsics.checkNotNullParameter(string, "string");
        B8.c.q(com.facebook.H.f19423a, this.f19625a, string);
        this.f19626b = new StringBuilder();
    }

    public final void c() {
        com.facebook.v vVar = com.facebook.v.f19952a;
        com.facebook.v.h(com.facebook.H.f19423a);
    }
}
