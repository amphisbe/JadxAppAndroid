package com.kwai.network.a;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.kwai.network.a.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3138e {
    public abstract AbstractC3138e a(C3134a c3134a);

    public Object clone() {
        return (AbstractC3138e) super.clone();
    }

    public String toString() {
        StringBuilder sb2;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            C3139f.a(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e2) {
            e = e2;
            sb2 = new StringBuilder("Error printing proto: ");
            sb2.append(e.getMessage());
            return sb2.toString();
        } catch (InvocationTargetException e10) {
            e = e10;
            sb2 = new StringBuilder("Error printing proto: ");
            sb2.append(e.getMessage());
            return sb2.toString();
        }
    }
}
