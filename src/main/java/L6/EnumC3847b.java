package l6;

import androidx.annotation.NonNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC3847b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC3847b[] f34147a = {new EnumC3847b("AD_STORAGE", 0), new EnumC3847b("ANALYTICS_STORAGE", 1), new EnumC3847b("AD_USER_DATA", 2), new EnumC3847b("AD_PERSONALIZATION", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3847b EF5;

    @NonNull
    public static EnumC3847b valueOf(@NonNull String str) {
        return (EnumC3847b) Enum.valueOf(EnumC3847b.class, str);
    }

    @NonNull
    public static EnumC3847b[] values() {
        return (EnumC3847b[]) f34147a.clone();
    }
}
