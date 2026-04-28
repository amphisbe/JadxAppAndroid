package l6;

import androidx.annotation.NonNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC3846a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC3846a[] f34146a = {new EnumC3846a("GRANTED", 0), new EnumC3846a("DENIED", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3846a EF5;

    @NonNull
    public static EnumC3846a valueOf(@NonNull String str) {
        return (EnumC3846a) Enum.valueOf(EnumC3846a.class, str);
    }

    @NonNull
    public static EnumC3846a[] values() {
        return (EnumC3846a[]) f34146a.clone();
    }
}
