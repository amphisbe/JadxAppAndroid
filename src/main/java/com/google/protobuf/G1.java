package com.google.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class G1 {
    private static final Iterator<Object> ITERATOR = new E1();
    private static final Iterable<Object> ITERABLE = new F1();

    private G1() {
    }

    public static <T> Iterable<T> iterable() {
        return (Iterable<T>) ITERABLE;
    }
}
