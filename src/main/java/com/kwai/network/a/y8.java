package com.kwai.network.a;

import com.kwai.network.library.crash.model.message.ThreadInfo;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class y8 implements Comparator<ThreadInfo> {
    @Override // java.util.Comparator
    public int compare(ThreadInfo threadInfo, ThreadInfo threadInfo2) {
        return threadInfo.f24090a.compareTo(threadInfo2.f24090a);
    }
}
