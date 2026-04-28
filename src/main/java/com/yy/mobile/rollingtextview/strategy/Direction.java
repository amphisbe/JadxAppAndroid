package com.yy.mobile.rollingtextview.strategy;

import Q9.a;
import com.facebook.appevents.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/Direction;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", AdUnitActivity.EXTRA_ORIENTATION, "<init>", "(Ljava/lang/String;III)V", "getValue", "()I", "getOrientation", "SCROLL_UP", "SCROLL_DOWN", "SCROLL_LEFT", "SCROLL_RIGHT", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Direction {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Direction[] $VALUES;
    private final int orientation;
    private final int value;
    public static final Direction SCROLL_UP = new Direction("SCROLL_UP", 0, -1, 1);
    public static final Direction SCROLL_DOWN = new Direction("SCROLL_DOWN", 1, 1, 1);
    public static final Direction SCROLL_LEFT = new Direction("SCROLL_LEFT", 2, -1, 0);
    public static final Direction SCROLL_RIGHT = new Direction("SCROLL_RIGHT", 3, 1, 0);

    private static final /* synthetic */ Direction[] $values() {
        return new Direction[]{SCROLL_UP, SCROLL_DOWN, SCROLL_LEFT, SCROLL_RIGHT};
    }

    static {
        Direction[] directionArr$values = $values();
        $VALUES = directionArr$values;
        $ENTRIES = n.m(directionArr$values);
    }

    private Direction(String str, int i7, int i9, int i10) {
        this.value = i9;
        this.orientation = i10;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getValue() {
        return this.value;
    }
}
