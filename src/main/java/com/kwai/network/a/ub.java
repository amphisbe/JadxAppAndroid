package com.kwai.network.a;

import java.io.InputStream;
import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public interface ub {

    public enum a {
        HTTP("http"),
        HTTPS("https"),
        FILE("file"),
        CONTENT("content"),
        ASSETS("assets"),
        DRAWABLE("drawable"),
        UNKNOWN("");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f23390b;

        a(String str) {
            this.f23389a = str;
            this.f23390b = AbstractC3879d.m(str, "://");
        }

        public static a c(String str) {
            if (str != null) {
                for (a aVar : values()) {
                    aVar.getClass();
                    if (str.toLowerCase(Locale.US).startsWith(aVar.f23390b)) {
                        return aVar;
                    }
                }
            }
            return UNKNOWN;
        }

        public String a(String str) {
            if (str.toLowerCase(Locale.US).startsWith(this.f23390b)) {
                return str.substring(this.f23390b.length());
            }
            throw new IllegalArgumentException(String.format("URI [%1$s] doesn't have expected scheme [%2$s]", str, this.f23389a));
        }

        public String b(String str) {
            return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f23390b, str);
        }
    }

    InputStream a(String str, Object obj);
}
