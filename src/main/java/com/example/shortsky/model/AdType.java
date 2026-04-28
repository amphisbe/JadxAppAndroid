package com.example.shortsky.model;

import A0.f;
import com.facebook.appevents.n;
import com.ss.ttvideoengine.DataLoaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, d2 = {"Lcom/example/shortsky/model/AdType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "DOUBLE", "INFO", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdType {
    private static final /* synthetic */ Q9.a $ENTRIES;
    private static final /* synthetic */ AdType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AdType DEFAULT = new AdType("DEFAULT", 0);
    public static final AdType DOUBLE = new AdType("DOUBLE", 1);
    public static final AdType INFO = new AdType("INFO", 2);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/example/shortsky/model/AdType$Companion;", "", "<init>", "()V", "fromString", "Lcom/example/shortsky/model/AdType;", "name", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAdType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdType.kt\ncom/example/shortsky/model/AdType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,24:1\n1310#2,2:25\n*S KotlinDebug\n*F\n+ 1 AdType.kt\ncom/example/shortsky/model/AdType$Companion\n*L\n13#1:25,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdType fromString(String name) {
            AdType adType;
            Intrinsics.checkNotNullParameter(name, "name");
            AdType[] adTypeArrValues = AdType.values();
            int length = adTypeArrValues.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    adType = null;
                    break;
                }
                adType = adTypeArrValues[i7];
                if (Intrinsics.areEqual(adType.toString(), name)) {
                    break;
                }
                i7++;
            }
            return adType == null ? AdType.DEFAULT : adType;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdType.values().length];
            try {
                iArr[AdType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdType.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdType.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ AdType[] $values() {
        return new AdType[]{DEFAULT, DOUBLE, INFO};
    }

    static {
        AdType[] adTypeArr$values = $values();
        $VALUES = adTypeArr$values;
        $ENTRIES = n.m(adTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private AdType(String str, int i7) {
    }

    public static Q9.a getEntries() {
        return $ENTRIES;
    }

    public static AdType valueOf(String str) {
        return (AdType) Enum.valueOf(AdType.class, str);
    }

    public static AdType[] values() {
        return (AdType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int i7 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i7 == 1) {
            return "double";
        }
        if (i7 == 2) {
            return "info";
        }
        if (i7 == 3) {
            return DataLoaderHelper.PRELOAD_DEFAULT_SCENE;
        }
        throw new f();
    }
}
