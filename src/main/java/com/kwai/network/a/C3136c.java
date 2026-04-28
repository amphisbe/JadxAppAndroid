package com.kwai.network.a;

import java.io.IOException;

/* JADX INFO: renamed from: com.kwai.network.a.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3136c extends IOException {
    public C3136c(String str) {
        super(str);
    }

    public static C3136c a() {
        return new C3136c("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C3136c b() {
        return new C3136c("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
