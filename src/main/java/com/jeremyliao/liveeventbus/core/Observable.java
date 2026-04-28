package com.jeremyliao.liveeventbus.core;

import androidx.annotation.NonNull;
import androidx.view.LifecycleOwner;
import androidx.view.Observer;

/* JADX INFO: loaded from: classes3.dex */
public interface Observable<T> {
    @Deprecated
    void broadcast(T t10);

    void broadcast(T t10, boolean z3, boolean z7);

    void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer);

    void observeForever(@NonNull Observer<T> observer);

    void observeSticky(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer);

    void observeStickyForever(@NonNull Observer<T> observer);

    void post(T t10);

    void postAcrossApp(T t10);

    void postAcrossProcess(T t10);

    void postDelay(LifecycleOwner lifecycleOwner, T t10, long j);

    void postDelay(T t10, long j);

    void postOrderly(T t10);

    void removeObserver(@NonNull Observer<T> observer);
}
