package com.unity3d.ads.core.data.datasource;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import Yb.l;
import a.AbstractC0687a;
import android.database.ContentObserver;
import android.provider.Settings;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import qb.x;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1", f = "AndroidDynamicDeviceInfoDataSource.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_CREATE_TIME}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/x;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "LJ9/A;", "<anonymous>", "(Lqb/x;)V"}, k = 3, mv = {1, 8, 0})
public final class AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 extends j implements p {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidDynamicDeviceInfoDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, d dVar) {
        super(2, dVar);
        this.this$0 = androidDynamicDeviceInfoDataSource;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 androidDynamicDeviceInfoDataSource$volumeSettingsChange$1 = new AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(this.this$0, dVar);
        androidDynamicDeviceInfoDataSource$volumeSettingsChange$1.L$0 = obj;
        return androidDynamicDeviceInfoDataSource$volumeSettingsChange$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.database.ContentObserver, com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f6161a;
        int i7 = this.label;
        if (i7 == 0) {
            I4.d.u(obj);
            final x xVar = (x) this.L$0;
            final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            double streamVolume = this.this$0.getStreamVolume(3);
            doubleRef.element = streamVolume;
            l.c0(xVar, new VolumeSettingsChange.VolumeChange(streamVolume));
            final Ref.IntRef intRef = new Ref.IntRef();
            int ringerMode = this.this$0.getRingerMode();
            intRef.element = ringerMode;
            l.c0(xVar, new VolumeSettingsChange.MuteChange(ringerMode == 0));
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource = this.this$0;
            final ?? r42 = new ContentObserver() { // from class: com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    super.onChange(selfChange);
                    double streamVolume2 = androidDynamicDeviceInfoDataSource.getStreamVolume(3);
                    Ref.DoubleRef doubleRef2 = doubleRef;
                    if (streamVolume2 != doubleRef2.element) {
                        doubleRef2.element = streamVolume2;
                        l.c0(xVar, new VolumeSettingsChange.VolumeChange(streamVolume2));
                    }
                    int ringerMode2 = androidDynamicDeviceInfoDataSource.getRingerMode();
                    Ref.IntRef intRef2 = intRef;
                    if (ringerMode2 != intRef2.element) {
                        intRef2.element = ringerMode2;
                        l.c0(xVar, new VolumeSettingsChange.MuteChange(ringerMode2 == 0));
                    }
                }
            };
            this.this$0.getContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, r42);
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource2 = this.this$0;
            W9.a aVar2 = new W9.a() { // from class: com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // W9.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m61invoke();
                    return A.f4453a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m61invoke() {
                    androidDynamicDeviceInfoDataSource2.getContext().getContentResolver().unregisterContentObserver(r42);
                }
            };
            this.label = 1;
            if (AbstractC0687a.c(xVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }

    @Override // W9.p
    public final Object invoke(x xVar, d dVar) {
        return ((AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1) create(xVar, dVar)).invokeSuspend(A.f4453a);
    }
}
