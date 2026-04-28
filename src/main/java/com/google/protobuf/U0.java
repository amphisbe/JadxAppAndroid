package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface U0 {
    Map<?, ?> forMapData(Object obj);

    T0 forMapMetadata(Object obj);

    Map<?, ?> forMutableMapData(Object obj);

    int getSerializedSize(int i7, Object obj, Object obj2);

    boolean isImmutable(Object obj);

    Object mergeFrom(Object obj, Object obj2);

    Object newMapField(Object obj);

    Object toImmutable(Object obj);
}
