package com.google.android.gms.ads.internal.util;

import B8.c;
import S1.l;
import a2.f;
import a2.j;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.b;
import androidx.work.e;
import androidx.work.i;
import b2.C0837b;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class WorkManagerUtil extends zzbq {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    private static void zzb(Context context) {
        try {
            l.c(context.getApplicationContext(), new b(new c(17)));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbr
    public final void zze(@NonNull IObjectWrapper iObjectWrapper) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb(context);
        try {
            l lVarB = l.b(context);
            lVarB.f7216d.p(new C0837b(lVarB, 0));
            e eVar = new e();
            androidx.work.c cVar = new androidx.work.c();
            cVar.f10366a = 1;
            cVar.f10371f = -1L;
            cVar.f10372g = -1L;
            new HashSet();
            cVar.f10367b = false;
            cVar.f10368c = false;
            cVar.f10366a = 2;
            cVar.f10369d = false;
            cVar.f10370e = false;
            cVar.f10373h = eVar;
            cVar.f10371f = -1L;
            cVar.f10372g = -1L;
            f fVar = new f(OfflinePingSender.class);
            ((j) fVar.f9077c).j = cVar;
            ((HashSet) fVar.f9078d).add("offline_ping_sender_work");
            lVarB.a(fVar.h());
        } catch (IllegalStateException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to instantiate WorkManager.", e2);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbr
    public final boolean zzf(@NonNull IObjectWrapper iObjectWrapper, @NonNull String str, @NonNull String str2) {
        return zzg(iObjectWrapper, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.ads.internal.util.zzbr
    public final boolean zzg(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) throws Throwable {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb(context);
        e eVar = new e();
        androidx.work.c cVar = new androidx.work.c();
        cVar.f10366a = 1;
        cVar.f10371f = -1L;
        cVar.f10372g = -1L;
        new HashSet();
        cVar.f10367b = false;
        cVar.f10368c = false;
        cVar.f10366a = 2;
        cVar.f10369d = false;
        cVar.f10370e = false;
        cVar.f10373h = eVar;
        cVar.f10371f = -1L;
        cVar.f10372g = -1L;
        HashMap map = new HashMap();
        map.put(VideoThumbInfo.KEY_URI, zzaVar.zza);
        map.put("gws_query_id", zzaVar.zzb);
        map.put(CampaignEx.JSON_KEY_IMAGE_URL, zzaVar.zzc);
        i iVar = new i(map);
        i.c(iVar);
        f fVar = new f(OfflineNotificationPoster.class);
        j jVar = (j) fVar.f9077c;
        jVar.j = cVar;
        jVar.f9088e = iVar;
        ((HashSet) fVar.f9078d).add("offline_notification_work");
        try {
            l.b(context).a(fVar.h());
            return true;
        } catch (IllegalStateException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to instantiate WorkManager.", e2);
            return false;
        }
    }
}
