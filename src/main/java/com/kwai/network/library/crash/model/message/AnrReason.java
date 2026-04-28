package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.applovin.impl.N;
import com.kwai.network.a.t7;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class AnrReason extends t7 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24037c;

    @Keep
    public AnrReason() {
    }

    @Override // com.kwai.network.a.t7
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("mTag: ");
        sb2.append(this.f24035a);
        sb2.append("\nmShortMsg: ");
        sb2.append(this.f24036b);
        sb2.append("\nmLongMsg: ");
        return N.n(sb2, this.f24037c, '\n');
    }
}
