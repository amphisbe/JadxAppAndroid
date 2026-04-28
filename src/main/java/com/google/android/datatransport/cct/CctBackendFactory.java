package com.google.android.datatransport.cct;

import android.content.Context;
import androidx.annotation.Keep;
import m5.C3922c;
import p5.C4211b;
import p5.c;
import p5.g;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CctBackendFactory {
    public g create(c cVar) {
        Context context = ((C4211b) cVar).f36025a;
        C4211b c4211b = (C4211b) cVar;
        return new C3922c(context, c4211b.f36026b, c4211b.f36027c);
    }
}
