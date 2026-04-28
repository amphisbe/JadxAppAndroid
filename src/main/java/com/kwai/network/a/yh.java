package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class yh implements Iterable<qj<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinkedList<qj<?>> f23849a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinkedList<qj<?>> f23850b = new LinkedList<>();

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<qj<?>> iterator() {
        return this.f23849a.iterator();
    }
}
