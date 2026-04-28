package com.google.android.gms.internal.ads;

import B.E;
import B.K;
import B.V;
import B.W;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.applovin.impl.N;
import com.google.android.gms.ads.AdService;
import com.google.android.gms.ads.NotificationHandlerActivity;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.C;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import o.AbstractC4089a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecl extends zzbti {
    final Map zza = new HashMap();
    private final Context zzb;
    private final zzdsj zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzeca zze;
    private String zzf;
    private String zzg;

    public zzecl(Context context, zzeca zzecaVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzdsj zzdsjVar) {
        this.zzb = context;
        this.zzc = zzdsjVar;
        this.zzd = zzuVar;
        this.zze = zzecaVar;
    }

    public static /* synthetic */ void zzc(zzecl zzeclVar, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i7) {
        zzeclVar.zze.zzc(zzeclVar.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzeclVar.zzw(zzeclVar.zzf, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    public static /* synthetic */ void zzd(zzecl zzeclVar, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        zzeclVar.zze.zzc(zzeclVar.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzeclVar.zzw(zzeclVar.zzf, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    public static /* synthetic */ void zzk(zzecl zzeclVar, Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i7) {
        zzeclVar.zzw(zzeclVar.zzf, "rtsdc", N.q("dialog_action", "confirm"));
        activity.startActivity(com.google.android.gms.ads.internal.zzv.zzs().zzf(activity));
        zzeclVar.zzx();
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    public static /* synthetic */ void zzl(zzecl zzeclVar, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i7) {
        zzeclVar.zze.zzc(zzeclVar.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzeclVar.zzw(zzeclVar.zzf, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    public static /* synthetic */ void zzm(zzecl zzeclVar, Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i7) {
        zzeclVar.zzw(zzeclVar.zzf, "dialog_click", N.q("dialog_action", "confirm"));
        zzeclVar.zzy(activity, zzmVar);
    }

    public static /* synthetic */ void zzn(zzecl zzeclVar, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        zzeclVar.zze.zzc(zzeclVar.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzeclVar.zzw(zzeclVar.zzf, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    public static void zzo(Context context, zzdsj zzdsjVar, zzeca zzecaVar, String str, String str2) {
        zzp(context, zzdsjVar, zzecaVar, str, str2, new HashMap());
    }

    public static void zzp(Context context, zzdsj zzdsjVar, zzeca zzecaVar, String str, String str2, Map map) {
        String strZze;
        String str3 = true != com.google.android.gms.ads.internal.zzv.zzp().zzA(context) ? "offline" : AbstractC4089a.ONLINE_EXTRAS_KEY;
        if (zzdsjVar != null) {
            zzdsi zzdsiVarZza = zzdsjVar.zza();
            zzdsiVarZza.zzb("gqi", str);
            zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, str2);
            zzdsiVarZza.zzb("device_connectivity", str3);
            zzdsiVarZza.zzb("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                zzdsiVarZza.zzb((String) entry.getKey(), (String) entry.getValue());
            }
            strZze = zzdsiVarZza.zze();
        } else {
            strZze = "";
        }
        zzecaVar.zzd(new zzecc(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis(), str, strZze, 2));
    }

    public static final PendingIntent zzr(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra(VideoThumbInfo.KEY_URI, str3);
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, AdService.CLASS_NAME);
            return zzfsk.zzb(context, 0, intent, 1140850688, 0);
        }
        intent.setClassName(context, NotificationHandlerActivity.CLASS_NAME);
        return zzfsk.zza(context, 0, intent, 201326592);
    }

    private final AlertDialog zzs(Activity activity, @Nullable final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzv.zzr();
        AlertDialog.Builder onCancelListener = com.google.android.gms.ads.internal.util.zzs.zzL(activity).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzecd
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                com.google.android.gms.ads.internal.overlay.zzm zzmVar2 = zzmVar;
                if (zzmVar2 != null) {
                    zzmVar2.zzb();
                }
            }
        });
        XmlResourceParser xmlResourceParserZzt = zzt(R.layout.offline_ads_dialog);
        if (xmlResourceParserZzt == null) {
            onCancelListener.setMessage(zzv(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
        try {
            View viewInflate = activity.getLayoutInflater().inflate(xmlResourceParserZzt, (ViewGroup) null);
            onCancelListener.setView(viewInflate);
            String strZzu = zzu();
            if (!TextUtils.isEmpty(strZzu)) {
                TextView textView = (TextView) viewInflate.findViewById(R.id.offline_dialog_advertiser_name);
                textView.setVisibility(0);
                textView.setText(strZzu);
            }
            zzebs zzebsVar = (zzebs) this.zza.get(this.zzf);
            Drawable drawableZza = zzebsVar != null ? zzebsVar.zza() : null;
            if (drawableZza != null) {
                ((ImageView) viewInflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawableZza);
            }
            AlertDialog alertDialogCreate = onCancelListener.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            return alertDialogCreate;
        } catch (Resources.NotFoundException unused) {
            onCancelListener.setMessage(zzv(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
    }

    @Nullable
    private static XmlResourceParser zzt(int i7) {
        Resources resourcesZze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        if (resourcesZze == null) {
            return null;
        }
        try {
            return resourcesZze.getLayout(i7);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Nullable
    private final String zzu() {
        zzebs zzebsVar = (zzebs) this.zza.get(this.zzf);
        return zzebsVar == null ? "" : zzebsVar.zzb();
    }

    private static String zzv(int i7, String str) {
        Resources resourcesZze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        if (resourcesZze == null) {
            return str;
        }
        try {
            return resourcesZze.getString(i7);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    private final void zzw(String str, String str2, Map map) {
        zzp(this.zzb, this.zzc, this.zze, str, str2, map);
    }

    private final void zzx() {
        boolean zZzg;
        boolean zZzf;
        try {
            com.google.android.gms.ads.internal.zzv.zzr();
            Context context = this.zzb;
            com.google.android.gms.ads.internal.util.zzbr zzbrVarZzA = com.google.android.gms.ads.internal.util.zzs.zzA(context);
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(context);
            String str = this.zzg;
            String str2 = this.zzf;
            zzebs zzebsVar = (zzebs) this.zza.get(str2);
            zZzg = zzbrVarZzA.zzg(iObjectWrapperWrap, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, zzebsVar == null ? "" : zzebsVar.zzc()));
            if (zZzg) {
                zZzf = true;
            } else {
                try {
                    zZzf = zzbrVarZzA.zzf(ObjectWrapper.wrap(context), this.zzg, this.zzf);
                } catch (RemoteException e2) {
                    e = e2;
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Failed to schedule offline notification poster.", e);
                    zZzf = zZzg;
                }
            }
        } catch (RemoteException e10) {
            e = e10;
            zZzg = false;
        }
        if (zZzf) {
            return;
        }
        this.zze.zzc(this.zzf);
        zzw(this.zzf, "offline_notification_worker_not_scheduled", zzfyt.zzd());
    }

    private final void zzy(final Activity activity, @Nullable final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzv.zzr();
        if (V.a(new W(activity).f371b)) {
            zzx();
            zzz(activity, zzmVar);
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
                zzw(this.zzf, "asnpdi", zzfyt.zzd());
                return;
            }
            com.google.android.gms.ads.internal.zzv.zzr();
            AlertDialog.Builder builderZzL = com.google.android.gms.ads.internal.util.zzs.zzL(activity);
            builderZzL.setTitle(zzv(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(zzv(R.string.notifications_permission_confirm, "Allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzece
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i7) {
                    zzecl.zzk(this.zza, activity, zzmVar, dialogInterface, i7);
                }
            }).setNegativeButton(zzv(R.string.notifications_permission_decline, "Don't allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzecf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i7) {
                    zzecl.zzc(this.zza, zzmVar, dialogInterface, i7);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzecg
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    zzecl.zzd(this.zza, zzmVar, dialogInterface);
                }
            });
            builderZzL.create().show();
            zzw(this.zzf, "rtsdi", zzfyt.zzd());
        }
    }

    private final void zzz(Activity activity, @Nullable com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        AlertDialog alertDialogZzs = zzs(activity, zzmVar);
        alertDialogZzs.show();
        Timer timer = new Timer();
        timer.schedule(new zzeck(this, alertDialogZzs, timer, zzmVar), 3000L);
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra(VideoThumbInfo.KEY_URI);
                Context context = this.zzb;
                boolean zZzA = com.google.android.gms.ads.internal.zzv.zzp().zzA(context);
                HashMap map = new HashMap();
                if (stringExtra.equals("offline_notification_clicked")) {
                    map.put("offline_notification_action", "offline_notification_clicked");
                    c = true == zZzA ? (char) 1 : (char) 2;
                    map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(C.ENCODING_PCM_MU_LAW);
                        context.startActivity(launchIntentForPackage);
                        map.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        map.put("olaa", "olaf");
                    }
                } else {
                    map.put("offline_notification_action", "offline_notification_dismissed");
                }
                zzw(stringExtra2, "offline_notification_action", map);
                try {
                    SQLiteDatabase writableDatabase = this.zze.getWritableDatabase();
                    if (c == 1) {
                        this.zze.zzg(writableDatabase, this.zzd, stringExtra2);
                    } else {
                        zzeca.zzi(writableDatabase, stringExtra2);
                    }
                } catch (SQLiteException e2) {
                    String strConcat = "Failed to get writable offline buffering database: ".concat(e2.toString());
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg(strConcat);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzf(String[] strArr, int[] iArr, IObjectWrapper iObjectWrapper) {
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (strArr[i7].equals("android.permission.POST_NOTIFICATIONS")) {
                zzecn zzecnVar = (zzecn) ObjectWrapper.unwrap(iObjectWrapper);
                Activity activityZza = zzecnVar.zza();
                com.google.android.gms.ads.internal.overlay.zzm zzmVarZzb = zzecnVar.zzb();
                HashMap map = new HashMap();
                if (iArr[i7] == 0) {
                    map.put("dialog_action", "confirm");
                    zzx();
                    zzz(activityZza, zzmVarZzb);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (zzmVarZzb != null) {
                        zzmVarZzb.zzb();
                    }
                }
                zzw(this.zzf, "asnpdc", map);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzg(IObjectWrapper iObjectWrapper) {
        zzecn zzecnVar = (zzecn) ObjectWrapper.unwrap(iObjectWrapper);
        final Activity activityZza = zzecnVar.zza();
        final com.google.android.gms.ads.internal.overlay.zzm zzmVarZzb = zzecnVar.zzb();
        this.zzf = zzecnVar.zzc();
        this.zzg = zzecnVar.zzd();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziQ)).booleanValue()) {
            zzy(activityZza, zzmVarZzb);
            return;
        }
        zzw(this.zzf, "dialog_impression", zzfyt.zzd());
        com.google.android.gms.ads.internal.zzv.zzr();
        AlertDialog.Builder builderZzL = com.google.android.gms.ads.internal.util.zzs.zzL(activityZza);
        builderZzL.setTitle(zzv(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(zzv(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(zzv(R.string.offline_opt_in_confirm, "OK"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzech
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                zzecl.zzm(this.zza, activityZza, zzmVarZzb, dialogInterface, i7);
            }
        }).setNegativeButton(zzv(R.string.offline_opt_in_decline, "No thanks"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzeci
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                zzecl.zzl(this.zza, zzmVarZzb, dialogInterface, i7);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzecj
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zzecl.zzn(this.zza, zzmVarZzb, dialogInterface);
            }
        });
        builderZzL.create().show();
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzh() {
        final com.google.android.gms.ads.internal.util.client.zzu zzuVar = this.zzd;
        this.zze.zze(new zzfge() { // from class: com.google.android.gms.internal.ads.zzebt
            @Override // com.google.android.gms.internal.ads.zzfge
            public final Object zza(Object obj) throws Exception {
                zzeca.zzb(zzuVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzi(IObjectWrapper iObjectWrapper, String str, String str2) {
        zzj(iObjectWrapper, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzj(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        Bitmap bitmapDecodeStream;
        String str;
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        String str2 = zzaVar.zza;
        String str3 = zzaVar.zzb;
        String str4 = zzaVar.zzc;
        String strZzu = zzu();
        com.google.android.gms.ads.internal.zzv.zzs().zzh(context, "offline_notification_channel", "AdMob Offline Notifications");
        PendingIntent pendingIntentZzr = zzr(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentZzr2 = zzr(context, "offline_notification_dismissed", str3, str2);
        K k = new K(context, "offline_notification_channel");
        Notification notification = k.f367p;
        if (TextUtils.isEmpty(strZzu)) {
            k.f358e = K.b(zzv(R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        } else {
            k.f358e = K.b(String.format(zzv(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), strZzu));
        }
        notification.flags |= 16;
        notification.deleteIntent = pendingIntentZzr2;
        k.f360g = pendingIntentZzr;
        notification.icon = context.getApplicationInfo().icon;
        k.f362i = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziR)).intValue();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziT)).booleanValue() || str4.isEmpty()) {
            bitmapDecodeStream = null;
        } else {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
                bitmapDecodeStream = null;
            }
        }
        if (bitmapDecodeStream != null) {
            try {
                Bitmap bitmapReduceLargeIconSize = NotificationCompat.reduceLargeIconSize(k.f354a, bitmapDecodeStream);
                PorterDuff.Mode mode = IconCompat.k;
                bitmapReduceLargeIconSize.getClass();
                IconCompat iconCompat = new IconCompat(1);
                iconCompat.f9684b = bitmapReduceLargeIconSize;
                k.f361h = iconCompat;
                E e2 = new E();
                IconCompat iconCompat2 = new IconCompat(1);
                iconCompat2.f9684b = bitmapDecodeStream;
                e2.f343b = iconCompat2;
                e2.f344c = null;
                e2.f345d = true;
                k.c(e2);
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, k.a());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e10) {
            map.put("notification_not_shown_reason", e10.getMessage());
            str = "offline_notification_failed";
        }
        zzw(str3, str, map);
    }

    public final void zzq(String str, zzdit zzditVar) {
        String strZzx = zzditVar.zzx();
        String strZzB = zzditVar.zzB();
        String string = "";
        if (TextUtils.isEmpty(strZzx)) {
            strZzx = strZzB != null ? strZzB : "";
        }
        zzbgp zzbgpVarZzm = zzditVar.zzm();
        if (zzbgpVarZzm != null) {
            try {
                string = zzbgpVarZzm.zze().toString();
            } catch (RemoteException unused) {
            }
        }
        zzbgp zzbgpVarZzn = zzditVar.zzn();
        Drawable drawable = null;
        if (zzbgpVarZzn != null) {
            try {
                IObjectWrapper iObjectWrapperZzf = zzbgpVarZzn.zzf();
                if (iObjectWrapperZzf != null) {
                    drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapperZzf);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.zza.put(str, new zzebo(strZzx, string, drawable));
    }
}
