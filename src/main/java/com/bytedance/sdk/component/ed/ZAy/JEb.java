package com.bytedance.sdk.component.ed.ZAy;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class JEb {
    private String ZAy;
    private String ed;

    private JEb(String str) {
        this.ZAy = str;
    }

    public static JEb ZAy(String str) {
        return new JEb(str);
    }

    public String ZAy() {
        return this.ZAy;
    }

    public Charset ZAy(Charset charset) {
        try {
            String str = this.ed;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
