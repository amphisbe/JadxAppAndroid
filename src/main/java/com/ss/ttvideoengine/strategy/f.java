package com.ss.ttvideoengine.strategy;

import E4.C0404b;
import L0.P;
import M.InterfaceC0592z;
import M.L0;
import R1.q;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.view.LifecycleOwnerKt;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.example.shortsky.model.CommonBannerModel;
import com.formal.shortsky.R;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.just.agentweb.AgentWebPermissions;
import com.kuaishou.weapon.p0.l;
import com.mbridge.msdk.foundation.download.Command;
import com.ss.ttvideoengine.strategy.preload.PreloadListener;
import com.ss.ttvideoengine.strategy.preload.StrategyPreload;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.core.webview.WebView;
import com.vungle.ads.internal.platform.AndroidPlatform;
import com.zhpan.bannerview.BannerViewPager;
import f.InterfaceC3411b;
import g1.i;
import g1.o;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;
import m5.C3921b;
import m5.C3922c;
import n5.m;
import n5.u;
import ob.AbstractC4133C;
import p6.InterfaceC4215d;
import q3.w;
import q3.y;
import r5.C4342a;
import r5.EnumC4344c;
import u5.C4501f;
import u5.C4502g;
import v6.C4526a;
import v6.j;
import w5.InterfaceC4564b;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements PreloadListener, InterfaceC0592z, OnSuccessListener, g6.e, InterfaceC4215d, InterfaceC3411b, O6.a, InterfaceC4564b, v5.f, Continuation, s9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30788b;

    public /* synthetic */ f(Object obj, int i7) {
        this.f30787a = i7;
        this.f30788b = obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:4|(1:6)(1:7)|8|(1:10)|(1:12)(1:13)|14|(22:18|34|(1:36)|37|(1:39)|40|(4:43|(3:178|45|181)(1:180)|179|41)|177|46|172|47|(1:49)(1:50)|51|(1:53)|54|55|(1:57)|58|(1:60)|(1:62)(1:63)|64|(2:65|(3:67|(2:69|183)(1:184)|70)(14:182|71|(2:74|72)|185|75|(1:77)(1:78)|(1:81)|82|(5:87|(1:89)|90|3f0|94)(1:86)|95|(13:105|(3:107|(1:109)|110)(2:111|(2:148|149))|113|174|114|115|166|116|170|117|118|119|(5:128|140|(1:142)|143|147)(9:121|(7:123|(2:125|(1:127))|128|140|(0)|143|147)|129|130|168|131|(1:133)|134|147))(14:99|(1:101)(2:102|(1:104)(0))|(0)(0)|113|174|114|115|166|116|170|117|118|119|(0)(0))|155|(2:157|(1:159))|160)))(3:19|(3:23|31|(1:33))(4:24|(2:27|25)|176|28)|29)|30|37|(0)|40|(1:41)|177|46|172|47|(0)(0)|51|(0)|54|55|(0)|58|(0)|(0)(0)|64|(3:65|(0)(0)|70)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:121|(7:123|(2:125|(1:127))|128|140|(0)|143|147)|129|130|168|131|(1:133)|134|147) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x05ac, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x05cc, code lost:
    
        android.util.Log.e(r1, "Crashlytics was not started due to an exception during initialization", r0);
        r2.f38268g = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0635, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0636, code lost:
    
        r1 = "FirebaseCrashlytics";
        android.util.Log.e(r1, "Error retrieving app package info.", r0);
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0576 A[Catch: Exception -> 0x05ae, TryCatch #1 {Exception -> 0x05ae, blocks: (B:116:0x04ec, B:118:0x0547, B:119:0x054c, B:121:0x0576, B:123:0x0580, B:125:0x058e), top: B:166:0x04ec }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0250 A[Catch: NameNotFoundException -> 0x0635, TryCatch #4 {NameNotFoundException -> 0x0635, blocks: (B:47:0x0239, B:49:0x0250, B:51:0x025f, B:54:0x0265, B:50:0x0259), top: B:172:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0259 A[Catch: NameNotFoundException -> 0x0635, TryCatch #4 {NameNotFoundException -> 0x0635, blocks: (B:47:0x0239, B:49:0x0250, B:51:0x025f, B:54:0x0265, B:50:0x0259), top: B:172:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0304  */
    @Override // p6.InterfaceC4215d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(Ba.d r51) {
        /*
            Method dump skipped, instruction units count: 1638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.strategy.f.a(Ba.d):java.lang.Object");
    }

    @Override // g6.e, v5.f
    public Object apply(Object obj) {
        switch (this.f30787a) {
            case 6:
                o oVar = (o) obj;
                ((i) this.f30788b).getClass();
                return oVar;
            default:
                Cursor cursor = (Cursor) obj;
                v5.h hVar = (v5.h) this.f30788b;
                hVar.getClass();
                while (cursor.moveToNext()) {
                    hVar.i(cursor.getInt(0), EnumC4344c.MESSAGE_TOO_OLD, cursor.getString(1));
                }
                return null;
        }
    }

    public P b(Object obj) throws IOException {
        C3921b c3921b = (C3921b) obj;
        C3922c c3922c = (C3922c) this.f30788b;
        URL url = c3921b.f34504a;
        String strConcat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(strConcat, 4)) {
            Log.i(strConcat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) c3921b.f34504a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c3922c.f34513g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", l.f21411a);
        httpURLConnection.setRequestProperty(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", l.f21411a);
        String str = c3921b.f34506c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    q qVar = c3922c.f34507a;
                    m mVar = c3921b.f34505b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    K6.d dVar = (K6.d) qVar.f6940b;
                    K6.e eVar = new K6.e(bufferedWriter, dVar.f4721a, dVar.f4722b, dVar.f4723c, dVar.f4724d);
                    eVar.h(mVar);
                    eVar.j();
                    eVar.f4726b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strConcat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(strConcat2, 4)) {
                        Log.i(strConcat2, String.format("Status Code: %d", numValueOf));
                    }
                    com.facebook.appevents.i.d("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField(CommonGatewayClient.HEADER_CONTENT_TYPE));
                    com.facebook.appevents.i.d("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new P(responseCode, new URL(httpURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new P(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = l.f21411a.equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            P p7 = new P(responseCode, null, u.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f35000a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return p7;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (I6.b e2) {
            e = e2;
            com.facebook.appevents.i.e("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new P(400, null, 0L);
        } catch (ConnectException e10) {
            e = e10;
            com.facebook.appevents.i.e("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new P(500, null, 0L);
        } catch (UnknownHostException e11) {
            e = e11;
            com.facebook.appevents.i.e("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new P(500, null, 0L);
        } catch (IOException e12) {
            e = e12;
            com.facebook.appevents.i.e("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new P(400, null, 0L);
        }
    }

    @Override // s9.b
    public void d(int i7) {
        Context context;
        BannerViewPager this_apply = (BannerViewPager) this.f30788b;
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (this_apply.getData().isEmpty() || (context = this_apply.getContext()) == null) {
            return;
        }
        CommonBannerModel commonBannerModel = (CommonBannerModel) this_apply.getData().get(i7);
        C0404b.j(context, commonBannerModel.getRedirect(), commonBannerModel.getTaskParams());
    }

    @Override // O6.a
    public void e(O6.b bVar) {
        s6.a aVar = (s6.a) this.f30788b;
        aVar.getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        aVar.f37252b.set((s6.a) bVar.get());
    }

    @Override // w5.InterfaceC4564b
    public Object execute() {
        SQLiteDatabase sQLiteDatabaseD;
        boolean z3 = false;
        Object obj = this.f30788b;
        switch (this.f30787a) {
            case 13:
                v5.h hVar = (v5.h) ((v5.c) obj);
                hVar.getClass();
                int i7 = C4342a.f36948e;
                Y1.h hVar2 = new Y1.h(24, z3);
                hVar2.f8618b = null;
                hVar2.f8619c = new ArrayList();
                hVar2.f8620d = null;
                hVar2.f8621e = "";
                HashMap map = new HashMap();
                sQLiteDatabaseD = hVar.d();
                sQLiteDatabaseD.beginTransaction();
                try {
                    C4342a c4342a = (C4342a) v5.h.l(sQLiteDatabaseD.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new G0.m(13, hVar, map, hVar2));
                    sQLiteDatabaseD.setTransactionSuccessful();
                    return c4342a;
                } finally {
                }
            case 14:
                v5.h hVar3 = (v5.h) ((v5.d) obj);
                long time = hVar3.f38198b.getTime() - hVar3.f38200d.f38188d;
                sQLiteDatabaseD = hVar3.d();
                sQLiteDatabaseD.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(time)};
                    v5.h.l(sQLiteDatabaseD.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new f(hVar3, 17));
                    int iDelete = sQLiteDatabaseD.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseD.setTransactionSuccessful();
                    sQLiteDatabaseD.endTransaction();
                    return Integer.valueOf(iDelete);
                } finally {
                }
            case 15:
                v5.h hVar4 = (v5.h) ((C4501f) obj).f37840i;
                sQLiteDatabaseD = hVar4.d();
                sQLiteDatabaseD.beginTransaction();
                try {
                    sQLiteDatabaseD.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseD.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + hVar4.f38198b.getTime()).execute();
                    sQLiteDatabaseD.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                C4502g c4502g = (C4502g) obj;
                Iterator it = ((Iterable) ((v5.h) c4502g.f37842b).f(new com.facebook.appevents.l(26))).iterator();
                while (it.hasNext()) {
                    c4502g.f37843c.a((o5.i) it.next(), 1, false);
                }
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.InterfaceC3411b
    public void onActivityResult(Object obj) {
        Uri uri = (Uri) obj;
        y yVar = (y) this.f30788b;
        HttpTransaction httpTransaction = (HttpTransaction) yVar.m().f36191f.getValue();
        Context applicationContext = yVar.requireContext().getApplicationContext();
        if (uri == null || httpTransaction == null) {
            Toast.makeText(applicationContext, R.string.chucker_save_failed_to_open_document, 0).show();
        } else {
            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(yVar), null, null, new w(uri, applicationContext, yVar, httpTransaction, null), 3);
        }
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        switch (this.f30787a) {
            case 2:
                return AndroidWebViewContainer.applySafeAreaInsets$lambda$3((AndroidWebViewContainer) this.f30788b, view, l0);
            default:
                return WebView.applySafeAreaInsets$lambda$3((WebView) this.f30788b, view, l0);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener
    public void onResult(int i7, String str) {
        switch (this.f30787a) {
            case 0:
                ((StrategyManager) this.f30788b).lambda$null$2(i7, str);
                break;
            default:
                ((StrategyPreload) this.f30788b).lambda$startPreload$0(i7, str);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        AndroidPlatform.m220updateAppSetID$lambda6((AndroidPlatform) this.f30788b, (AppSetIdInfo) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z3;
        switch (this.f30787a) {
            case 18:
                ((Ba.d) this.f30788b).getClass();
                if (task.isSuccessful()) {
                    C4526a c4526a = (C4526a) task.getResult();
                    s6.b bVar = s6.b.f37253a;
                    bVar.c("Crashlytics report successfully enqueued to DataTransport: " + c4526a.f38209b);
                    File file = c4526a.f38210c;
                    if (file.delete()) {
                        bVar.c("Deleted report file: " + file.getPath());
                    } else {
                        bVar.g("Crashlytics could not delete report file: " + file.getPath(), null);
                    }
                    z3 = true;
                } else {
                    Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 19:
                ((CountDownLatch) this.f30788b).countDown();
                return null;
            case 20:
                return (Task) ((j) this.f30788b).call();
            default:
                ((Runnable) this.f30788b).run();
                return Tasks.forResult(null);
        }
    }
}
