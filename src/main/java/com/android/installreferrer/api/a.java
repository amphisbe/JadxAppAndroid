package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.android.installreferrer.commons.InstallReferrerCommons;
import z5.AbstractBinderC4743b;
import z5.C4742a;
import z5.InterfaceC4744c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstallReferrerStateListener f12805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f12806b;

    public a(b bVar, InstallReferrerStateListener installReferrerStateListener) {
        this.f12806b = bVar;
        if (installReferrerStateListener == null) {
            throw new RuntimeException("Please specify a listener to know when setup is done.");
        }
        this.f12805a = installReferrerStateListener;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC4744c interfaceC4744c;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        int i7 = AbstractBinderC4743b.f39937a;
        if (iBinder == null) {
            interfaceC4744c = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4744c)) {
                C4742a c4742a = new C4742a();
                c4742a.f39936a = iBinder;
                interfaceC4744c = c4742a;
            } else {
                interfaceC4744c = (InterfaceC4744c) iInterfaceQueryLocalInterface;
            }
        }
        b bVar = this.f12806b;
        bVar.f12809c = interfaceC4744c;
        bVar.f12807a = 2;
        this.f12805a.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        b bVar = this.f12806b;
        bVar.f12809c = null;
        bVar.f12807a = 0;
        this.f12805a.onInstallReferrerServiceDisconnected();
    }
}
