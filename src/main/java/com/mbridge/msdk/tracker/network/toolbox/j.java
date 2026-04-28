package com.mbridge.msdk.tracker.network.toolbox;

import androidx.annotation.NonNull;
import com.mbridge.msdk.tracker.network.p;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j implements com.mbridge.msdk.thrid.okhttp.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f28986d;

    public j(String str, String str2, p pVar) {
        this.f28984b = str;
        this.f28985c = str2;
        this.f28986d = pVar;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.m
    @NonNull
    public List<InetAddress> a(@NonNull String str) throws UnknownHostException {
        try {
            List<InetAddress> listA = com.mbridge.msdk.thrid.okhttp.m.f28590a.a(str);
            return (listA.isEmpty() && i.b().c(this.f28984b, this.f28985c, str)) ? a(str, new UnknownHostException("DNS result is empty")) : listA;
        } catch (UnknownHostException e2) {
            if (i.b().c(this.f28984b, this.f28985c, str)) {
                return a(str, new UnknownHostException(e2.getMessage()));
            }
            throw e2;
        }
    }

    private List<InetAddress> a(String str, UnknownHostException unknownHostException) throws UnknownHostException {
        p pVar = this.f28986d;
        if (pVar != null) {
            pVar.c("local");
        }
        return i.b().a(str, unknownHostException);
    }
}
