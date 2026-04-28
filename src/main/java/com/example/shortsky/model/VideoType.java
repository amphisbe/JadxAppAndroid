package com.example.shortsky.model;

import com.facebook.appevents.n;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/example/shortsky/model/VideoType;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "HOT", "NEW", "CATEGORY", "SEARCH", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoType {
    private static final /* synthetic */ Q9.a $ENTRIES;
    private static final /* synthetic */ VideoType[] $VALUES;
    public static final VideoType ALL = new VideoType("ALL", 0);
    public static final VideoType HOT = new VideoType("HOT", 1);
    public static final VideoType NEW = new VideoType("NEW", 2);
    public static final VideoType CATEGORY = new VideoType("CATEGORY", 3);
    public static final VideoType SEARCH = new VideoType("SEARCH", 4);

    private static final /* synthetic */ VideoType[] $values() {
        return new VideoType[]{ALL, HOT, NEW, CATEGORY, SEARCH};
    }

    static {
        VideoType[] videoTypeArr$values = $values();
        $VALUES = videoTypeArr$values;
        $ENTRIES = n.m(videoTypeArr$values);
    }

    private VideoType(String str, int i7) {
    }

    public static Q9.a getEntries() {
        return $ENTRIES;
    }

    public static VideoType valueOf(String str) {
        return (VideoType) Enum.valueOf(VideoType.class, str);
    }

    public static VideoType[] values() {
        return (VideoType[]) $VALUES.clone();
    }
}
