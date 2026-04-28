package Ja;

import java.io.Serializable;
import java.util.Collections;

/* JADX INFO: renamed from: Ja.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0507n extends AbstractC0495b implements Serializable {
    public static C0506m e(AbstractC0504k abstractC0504k, AbstractC0507n abstractC0507n, int i7, M m3, Class cls) {
        return new C0506m(abstractC0504k, Collections.emptyList(), abstractC0507n, new C0505l(i7, m3, true), cls);
    }

    public static C0506m f(AbstractC0504k abstractC0504k, Serializable serializable, AbstractC0507n abstractC0507n, int i7, O o9, Class cls) {
        return new C0506m(abstractC0504k, serializable, abstractC0507n, new C0505l(i7, o9, false), cls);
    }
}
