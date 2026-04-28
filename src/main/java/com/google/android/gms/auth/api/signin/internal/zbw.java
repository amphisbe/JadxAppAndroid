package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import androidx.loader.content.g;
import com.google.android.gms.common.api.GoogleApiClient;
import w0.InterfaceC4548a;

/* JADX INFO: loaded from: classes2.dex */
final class zbw implements InterfaceC4548a {
    final /* synthetic */ SignInHubActivity zba;

    public /* synthetic */ zbw(SignInHubActivity signInHubActivity, zbv zbvVar) {
        this.zba = signInHubActivity;
    }

    @Override // w0.InterfaceC4548a
    public final g onCreateLoader(int i7, Bundle bundle) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    @Override // w0.InterfaceC4548a
    public final /* bridge */ /* synthetic */ void onLoadFinished(g gVar, Object obj) {
        SignInHubActivity signInHubActivity = this.zba;
        signInHubActivity.setResult(signInHubActivity.zbe, signInHubActivity.zbf);
        this.zba.finish();
    }

    @Override // w0.InterfaceC4548a
    public final void onLoaderReset(g gVar) {
    }
}
