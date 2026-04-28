package com.facebook;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f19420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G f19421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ G[] f19422c;

    static {
        G g10 = new G("GET", 0);
        f19420a = g10;
        G g11 = new G("POST", 1);
        f19421b = g11;
        f19422c = new G[]{g10, g11, new G("DELETE", 2)};
    }

    public static G valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (G) Enum.valueOf(G.class, value);
    }

    public static G[] values() {
        return (G[]) Arrays.copyOf(f19422c, 3);
    }
}
