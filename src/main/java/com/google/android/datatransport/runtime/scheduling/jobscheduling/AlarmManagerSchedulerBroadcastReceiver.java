package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import H4.a;
import a2.f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.applovin.impl.C;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import o5.i;
import o5.o;
import u5.C4501f;
import y5.AbstractC4675a;

/* JADX INFO: loaded from: classes2.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f19988a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)).intValue();
        int i7 = intent.getExtras().getInt("attemptNumber");
        o.b(context);
        f fVarA = i.a();
        fVarA.D(queryParameter);
        fVarA.f9078d = AbstractC4675a.b(iIntValue);
        if (queryParameter2 != null) {
            fVarA.f9077c = Base64.decode(queryParameter2, 0);
        }
        C4501f c4501f = o.a().f35523d;
        i iVarI = fVarA.i();
        a aVar = new a(21);
        c4501f.getClass();
        c4501f.f37836e.execute(new C(c4501f, iVarI, i7, aVar));
    }
}
