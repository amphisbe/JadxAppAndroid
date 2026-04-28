package com.google.android.gms.internal.ads;

import M.AbstractC0561e0;
import android.annotation.TargetApi;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.kuaishou.weapon.p0.t;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzcfo extends WebViewClient implements zzcgy {
    public static final /* synthetic */ int zzb = 0;

    @Nullable
    private zzdsj zzA;
    private boolean zzB;
    private boolean zzC;
    private int zzD;
    private boolean zzE;

    @Nullable
    private final zzecl zzG;
    private View.OnAttachStateChangeListener zzH;

    @Nullable
    protected zzbya zza;
    private final zzcfg zzc;

    @Nullable
    private final zzbcc zzd;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzr zzh;
    private zzcgw zzi;
    private zzcgx zzj;
    private zzbiv zzk;
    private zzbix zzl;
    private zzded zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private com.google.android.gms.ads.internal.overlay.zzad zzw;

    @Nullable
    private zzbst zzx;
    private com.google.android.gms.ads.internal.zzb zzy;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private zzbso zzz = null;
    private final HashSet zzF = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfW)).split(",")));

    public zzcfo(zzcfg zzcfgVar, @Nullable zzbcc zzbccVar, boolean z3, zzbst zzbstVar, @Nullable zzbso zzbsoVar, @Nullable zzecl zzeclVar) {
        this.zzd = zzbccVar;
        this.zzc = zzcfgVar;
        this.zzs = z3;
        this.zzx = zzbstVar;
        this.zzG = zzeclVar;
    }

    @Nullable
    private static WebResourceResponse zzY() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaY)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f6, code lost:
    
        com.google.android.gms.ads.internal.zzv.zzr();
        com.google.android.gms.ads.internal.zzv.zzr();
        r14 = r3.getContentType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0104, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0108, code lost:
    
        if (android.text.TextUtils.isEmpty(r14) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010a, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010c, code lost:
    
        r6 = r14.split(";")[0].trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0117, code lost:
    
        com.google.android.gms.ads.internal.zzv.zzr();
        r14 = r3.getContentType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0122, code lost:
    
        if (android.text.TextUtils.isEmpty(r14) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0124, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0126, code lost:
    
        r14 = r14.split(";");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x012b, code lost:
    
        if (r14.length != 1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x012e, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0130, code lost:
    
        if (r1 >= r14.length) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013e, code lost:
    
        if (r14[r1].trim().startsWith("charset") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0140, code lost:
    
        r2 = r14[r1].trim().split("=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x014d, code lost:
    
        if (r2.length <= 1) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014f, code lost:
    
        r4 = r2[1].trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0156, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0158, code lost:
    
        r14 = r3.getHeaderFields();
        r10 = new java.util.HashMap(r14.size());
        r14 = r14.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0171, code lost:
    
        if (r14.hasNext() == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0173, code lost:
    
        r0 = r14.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x017d, code lost:
    
        if (r0.getKey() == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0183, code lost:
    
        if (r0.getValue() == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x018f, code lost:
    
        if (r0.getValue().isEmpty() != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0191, code lost:
    
        r10.put(r0.getKey(), r0.getValue().get(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a7, code lost:
    
        r5 = com.google.android.gms.ads.internal.zzv.zzs().zzb(r6, r7, r3.getResponseCode(), r3.getResponseMessage(), r10, r3.getInputStream());
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.webkit.WebResourceResponse zzZ(java.lang.String r13, java.util.Map r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcfo.zzZ(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaa(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                com.google.android.gms.ads.internal.util.zze.zza("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbkf) it.next()).zza(this.zzc, map);
        }
    }

    private final void zzab() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzH;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zzc).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzac(final View view, final zzbya zzbyaVar, final int i7) {
        if (!zzbyaVar.zzi() || i7 <= 0) {
            return;
        }
        zzbyaVar.zzg(view);
        if (zzbyaVar.zzi()) {
            com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfh
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzac(view, zzbyaVar, i7 - 1);
                }
            }, 100L);
        }
    }

    private static final boolean zzad(zzcfg zzcfgVar) {
        return zzcfgVar.zzD() != null && zzcfgVar.zzD().zzb();
    }

    private static final boolean zzae(boolean z3, zzcfg zzcfgVar) {
        return (!z3 || zzcfgVar.zzO().zzi() || zzcfgVar.zzU().equals("interstitial_mb")) ? false : true;
    }

    public static /* synthetic */ void zzh(zzcfo zzcfoVar) {
        zzcfg zzcfgVar = zzcfoVar.zzc;
        zzcfgVar.zzad();
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = zzcfgVar.zzL();
        if (zzmVarZzL != null) {
            zzmVarZzL.zzz();
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            zzaVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            zzn(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.zzf) {
            try {
                zzcfg zzcfgVar = this.zzc;
                if (zzcfgVar.zzaE()) {
                    com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");
                    zzcfgVar.zzX();
                    return;
                }
                this.zzB = true;
                zzcgx zzcgxVar = this.zzj;
                if (zzcgxVar != null) {
                    zzcgxVar.zza();
                    this.zzj = null;
                }
                zzk();
                zzcfg zzcfgVar2 = this.zzc;
                if (zzcfgVar2.zzL() != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmq)).booleanValue()) {
                        zzcfgVar2.zzL().zzG(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i7, String str, String str2) {
        this.zzo = true;
        this.zzp = i7;
        this.zzq = str;
        this.zzr = str2;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zzc.zzaD(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzc(str, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriZza = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriZza.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriZza.getHost())) {
            zzn(uriZza);
        } else {
            if (this.zzn && webView == this.zzc.zzG()) {
                String scheme = uriZza.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                        zzbya zzbyaVar = this.zza;
                        if (zzbyaVar != null) {
                            zzbyaVar.zzh(str);
                        }
                        this.zzg = null;
                    }
                    zzded zzdedVar = this.zzm;
                    if (zzdedVar != null) {
                        zzdedVar.zzdf();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            zzcfg zzcfgVar = this.zzc;
            if (zzcfgVar.zzG().willNotDraw()) {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    zzavu zzavuVarZzI = zzcfgVar.zzI();
                    zzfda zzfdaVarZzS = zzcfgVar.zzS();
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmu)).booleanValue() || zzfdaVarZzS == null) {
                        if (zzavuVarZzI != null && zzavuVarZzI.zzf(uriZza)) {
                            uriZza = zzavuVarZzI.zza(uriZza, zzcfgVar.getContext(), (View) zzcfgVar, zzcfgVar.zzi());
                        }
                    } else if (zzavuVarZzI != null && zzavuVarZzI.zzf(uriZza)) {
                        uriZza = zzfdaVarZzS.zza(uriZza, zzcfgVar.getContext(), (View) zzcfgVar, zzcfgVar.zzi());
                    }
                } catch (zzavv unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzy;
                if (zzbVar == null || zzbVar.zzc()) {
                    com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriZza.toString(), null, null, null, null, null, null);
                    zzcfg zzcfgVar2 = this.zzc;
                    zzv(zzcVar, true, false, zzcfgVar2 != null ? zzcfgVar2.zzr() : "");
                } else {
                    zzbVar.zzb(str);
                }
            }
        }
        return true;
    }

    public final void zzA(boolean z3, int i7, String str, boolean z7, boolean z10) {
        zzcfg zzcfgVar = this.zzc;
        boolean zZzaF = zzcfgVar.zzaF();
        boolean zZzae = zzae(zZzaF, zzcfgVar);
        boolean z11 = true;
        if (!zZzae && z7) {
            z11 = false;
        }
        zzy(new AdOverlayInfoParcel(zZzae ? null : this.zzg, zZzaF ? null : new zzcfn(zzcfgVar, this.zzh), this.zzk, this.zzl, this.zzw, zzcfgVar, z3, i7, str, zzcfgVar.zzm(), z11 ? null : this.zzm, zzad(zzcfgVar) ? this.zzG : null, z10));
    }

    public final void zzB(String str, zzbkf zzbkfVar) {
        synchronized (this.zzf) {
            try {
                HashMap map = this.zze;
                List copyOnWriteArrayList = (List) map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    map.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(zzbkfVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzC(zzcgw zzcgwVar) {
        this.zzi = zzcgwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzD(@Nullable com.google.android.gms.ads.internal.zzb zzbVar) {
        this.zzy = zzbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzE(int i7, int i9) {
        zzbso zzbsoVar = this.zzz;
        if (zzbsoVar != null) {
            zzbsoVar.zze(i7, i9);
        }
    }

    public final void zzF(boolean z3) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzG(boolean z3) {
        synchronized (this.zzf) {
            this.zzu = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzH(boolean z3) {
        synchronized (this.zzf) {
            this.zzv = z3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzI() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                @Override // java.lang.Runnable
                public final void run() {
                    zzcfo.zzh(this.zza);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzJ(boolean z3) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzK(zzcgx zzcgxVar) {
        this.zzj = zzcgxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzL(zzbya zzbyaVar) {
        this.zza = zzbyaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzM(zzcmq zzcmqVar, @Nullable zzeca zzecaVar, @Nullable zzfjy zzfjyVar) {
        zzQ("/click");
        if (zzecaVar != null && zzfjyVar != null) {
            zzB("/click", new zzfde(this.zzm, zzcmqVar, zzfjyVar, zzecaVar));
            return;
        }
        zzded zzdedVar = this.zzm;
        zzbkf zzbkfVar = zzbke.zza;
        zzB("/click", new zzbjd(zzdedVar, zzcmqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzN(zzcmq zzcmqVar) {
        zzQ("/click");
        zzded zzdedVar = this.zzm;
        zzbkf zzbkfVar = zzbke.zza;
        zzB("/click", new zzbjd(zzdedVar, zzcmqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzO(zzcmq zzcmqVar, @Nullable zzeca zzecaVar, @Nullable zzdsj zzdsjVar) {
        zzQ("/open");
        zzB("/open", new zzbkr(this.zzy, this.zzz, zzecaVar, zzdsjVar, zzcmqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzP(zzfca zzfcaVar) {
        zzcfg zzcfgVar = this.zzc;
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcfgVar.getContext())) {
            zzQ("/logScionEvent");
            new HashMap();
            zzB("/logScionEvent", new zzbkl(zzcfgVar.getContext(), zzfcaVar.zzaw));
        }
    }

    public final void zzQ(String str) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzR(String str, zzbkf zzbkfVar) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.remove(zzbkfVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzS(String str, Predicate predicate) {
        synchronized (this.zzf) {
            try {
                List<zzbkf> list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (zzbkf zzbkfVar : list) {
                    if (predicate.apply(zzbkfVar)) {
                        arrayList.add(zzbkfVar);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzT() {
        boolean z3;
        synchronized (this.zzf) {
            z3 = this.zzu;
        }
        return z3;
    }

    public final boolean zzU() {
        boolean z3;
        synchronized (this.zzf) {
            z3 = this.zzv;
        }
        return z3;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final boolean zzV() {
        boolean z3;
        synchronized (this.zzf) {
            z3 = this.zzs;
        }
        return z3;
    }

    public final boolean zzW() {
        boolean z3;
        synchronized (this.zzf) {
            z3 = this.zzt;
        }
        return z3;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzX(@Nullable com.google.android.gms.ads.internal.client.zza zzaVar, @Nullable zzbiv zzbivVar, @Nullable com.google.android.gms.ads.internal.overlay.zzr zzrVar, @Nullable zzbix zzbixVar, @Nullable com.google.android.gms.ads.internal.overlay.zzad zzadVar, boolean z3, @Nullable zzbki zzbkiVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbsv zzbsvVar, @Nullable zzbya zzbyaVar, @Nullable final zzeca zzecaVar, @Nullable final zzfjy zzfjyVar, @Nullable zzdsj zzdsjVar, @Nullable zzbkz zzbkzVar, @Nullable zzded zzdedVar, @Nullable zzbky zzbkyVar, @Nullable zzbks zzbksVar, @Nullable zzbkg zzbkgVar, @Nullable zzcmq zzcmqVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.zzc.getContext(), zzbyaVar, null) : zzbVar;
        zzcfg zzcfgVar = this.zzc;
        this.zzz = new zzbso(zzcfgVar, zzbsvVar);
        this.zza = zzbyaVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbf)).booleanValue()) {
            zzB("/adMetadata", new zzbiu(zzbivVar));
        }
        if (zzbixVar != null) {
            zzB("/appEvent", new zzbiw(zzbixVar));
        }
        zzB("/backButton", zzbke.zzj);
        zzB("/refresh", zzbke.zzk);
        zzB("/canOpenApp", zzbke.zzb);
        zzB("/canOpenURLs", zzbke.zza);
        zzB("/canOpenIntents", zzbke.zzc);
        zzB("/close", zzbke.zzd);
        zzB("/customClose", zzbke.zze);
        zzB("/instrument", zzbke.zzn);
        zzB("/delayPageLoaded", zzbke.zzp);
        zzB("/delayPageClosed", zzbke.zzq);
        zzB("/getLocationInfo", zzbke.zzr);
        zzB("/log", zzbke.zzg);
        zzB("/mraid", new zzbkm(zzbVar2, this.zzz, zzbsvVar));
        zzbst zzbstVar = this.zzx;
        if (zzbstVar != null) {
            zzB("/mraidLoaded", zzbstVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        zzB("/open", new zzbkr(zzbVar2, this.zzz, zzecaVar, zzdsjVar, zzcmqVar));
        zzB("/precache", new zzcdo());
        zzB("/touch", zzbke.zzi);
        zzB("/video", zzbke.zzl);
        zzB("/videoMeta", zzbke.zzm);
        if (zzecaVar == null || zzfjyVar == null) {
            zzB("/click", new zzbjd(zzdedVar, zzcmqVar));
            zzB("/httpTrack", zzbke.zzf);
        } else {
            zzB("/click", new zzfde(zzdedVar, zzcmqVar, zzfjyVar, zzecaVar));
            zzB("/httpTrack", new zzbkf() { // from class: com.google.android.gms.internal.ads.zzfdf
                @Override // com.google.android.gms.internal.ads.zzbkf
                public final void zza(Object obj, Map map) {
                    zzcex zzcexVar = (zzcex) obj;
                    String str = (String) map.get(t.f21492i);
                    if (str == null) {
                        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from httpTrack GMSG.");
                        return;
                    }
                    zzfca zzfcaVarZzD = zzcexVar.zzD();
                    if (zzfcaVarZzD != null && !zzfcaVarZzD.zzai) {
                        zzfjyVar.zzd(str, zzfcaVarZzD.zzax, null, null);
                        return;
                    }
                    zzfcd zzfcdVarZzR = ((zzcgj) zzcexVar).zzR();
                    if (zzfcdVarZzR != null) {
                        zzecaVar.zzd(new zzecc(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis(), zzfcdVarZzR.zzb, str, 2));
                    } else {
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
                    }
                }
            });
        }
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcfgVar.getContext())) {
            Map map = new HashMap();
            if (zzcfgVar.zzD() != null) {
                map = zzcfgVar.zzD().zzaw;
            }
            zzB("/logScionEvent", new zzbkl(zzcfgVar.getContext(), map));
        }
        if (zzbkiVar != null) {
            zzB("/setInterstitialProperties", new zzbkh(zzbkiVar));
        }
        if (zzbkzVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjp)).booleanValue()) {
                zzB("/inspectorNetworkExtras", zzbkzVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjI)).booleanValue() && zzbkyVar != null) {
            zzB("/shareSheet", zzbkyVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjN)).booleanValue() && zzbksVar != null) {
            zzB("/inspectorOutOfContextTest", zzbksVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjS)).booleanValue() && zzbkgVar != null) {
            zzB("/inspectorStorage", zzbkgVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzlV)).booleanValue()) {
            zzB("/bindPlayStoreOverlay", zzbke.zzu);
            zzB("/presentPlayStoreOverlay", zzbke.zzv);
            zzB("/expandPlayStoreOverlay", zzbke.zzw);
            zzB("/collapsePlayStoreOverlay", zzbke.zzx);
            zzB("/closePlayStoreOverlay", zzbke.zzy);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdB)).booleanValue()) {
            zzB("/setPAIDPersonalizationEnabled", zzbke.zzA);
            zzB("/resetPAID", zzbke.zzz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmp)).booleanValue() && zzcfgVar.zzD() != null && zzcfgVar.zzD().zzar) {
            zzB("/writeToLocalStorage", zzbke.zzB);
            zzB("/clearLocalStorageKeys", zzbke.zzC);
        }
        this.zzg = zzaVar;
        this.zzh = zzrVar;
        this.zzk = zzbivVar;
        this.zzl = zzbixVar;
        this.zzw = zzadVar;
        this.zzy = zzbVar3;
        this.zzm = zzdedVar;
        this.zzA = zzdsjVar;
        this.zzn = z3;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        synchronized (this.zzf) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a8 A[Catch: NoClassDefFoundError -> 0x0020, Exception -> 0x0023, TryCatch #10 {Exception -> 0x0023, NoClassDefFoundError -> 0x0020, blocks: (B:3:0x000c, B:5:0x0019, B:10:0x0026, B:12:0x0036, B:14:0x003d, B:16:0x004b, B:18:0x0067, B:20:0x0080, B:22:0x0097, B:23:0x009a, B:25:0x009d, B:28:0x00b7, B:30:0x00cb, B:33:0x00e6, B:78:0x01b5, B:50:0x016d, B:97:0x0293, B:86:0x021d, B:87:0x0243, B:85:0x01f8, B:49:0x0149, B:32:0x00d9, B:88:0x0244, B:90:0x024e, B:92:0x0254, B:94:0x0287, B:99:0x02a2, B:101:0x02a8, B:103:0x02b6), top: B:112:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02bb A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ed A[Catch: all -> 0x01a9, TryCatch #7 {all -> 0x01a9, blocks: (B:71:0x018e, B:73:0x01a0, B:77:0x01ab, B:81:0x01db, B:83:0x01ed, B:84:0x01f4), top: B:109:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0293 A[Catch: NoClassDefFoundError -> 0x0020, Exception -> 0x0023, TryCatch #10 {Exception -> 0x0023, NoClassDefFoundError -> 0x0020, blocks: (B:3:0x000c, B:5:0x0019, B:10:0x0026, B:12:0x0036, B:14:0x003d, B:16:0x004b, B:18:0x0067, B:20:0x0080, B:22:0x0097, B:23:0x009a, B:25:0x009d, B:28:0x00b7, B:30:0x00cb, B:33:0x00e6, B:78:0x01b5, B:50:0x016d, B:97:0x0293, B:86:0x021d, B:87:0x0243, B:85:0x01f8, B:49:0x0149, B:32:0x00d9, B:88:0x0244, B:90:0x024e, B:92:0x0254, B:94:0x0287, B:99:0x02a2, B:101:0x02a8, B:103:0x02b6), top: B:112:0x000c }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.webkit.WebResourceResponse zzc(java.lang.String r20, java.util.Map r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 715
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcfo.zzc(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final com.google.android.gms.ads.internal.zzb zzd() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzded
    public final void zzdH() {
        zzded zzdedVar = this.zzm;
        if (zzdedVar != null) {
            zzdedVar.zzdH();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzded
    public final void zzdf() {
        zzded zzdedVar = this.zzm;
        if (zzdedVar != null) {
            zzdedVar.zzdf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final zzdsj zze() {
        return this.zzA;
    }

    public final void zzk() {
        if (this.zzi != null && ((this.zzB && this.zzD <= 0) || this.zzC || this.zzo)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcc)).booleanValue()) {
                zzcfg zzcfgVar = this.zzc;
                if (zzcfgVar.zzl() != null) {
                    zzbdl.zza(zzcfgVar.zzl().zza(), zzcfgVar.zzk(), "awfllc");
                }
            }
            zzcgw zzcgwVar = this.zzi;
            boolean z3 = false;
            if (!this.zzC && !this.zzo) {
                z3 = true;
            }
            zzcgwVar.zza(z3, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zzc.zzaf();
    }

    public final void zzl() {
        zzbya zzbyaVar = this.zza;
        if (zzbyaVar != null) {
            zzbyaVar.zzf();
            this.zza = null;
        }
        zzab();
        synchronized (this.zzf) {
            try {
                this.zze.clear();
                this.zzg = null;
                this.zzh = null;
                this.zzi = null;
                this.zzj = null;
                this.zzk = null;
                this.zzl = null;
                this.zzn = false;
                this.zzs = false;
                this.zzt = false;
                this.zzu = false;
                this.zzw = null;
                this.zzy = null;
                this.zzx = null;
                zzbso zzbsoVar = this.zzz;
                if (zzbsoVar != null) {
                    zzbsoVar.zzb(true);
                    this.zzz = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzm(boolean z3) {
        this.zzE = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzn(Uri uri) {
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.zze;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path == null || list == null) {
            com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgV)).booleanValue() || com.google.android.gms.ads.internal.zzv.zzp().zzg() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zzcaf.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfj
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    int i7 = zzcfo.zzb;
                    com.google.android.gms.ads.internal.zzv.zzp().zzg().zze(strSubstring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfV)).booleanValue() && this.zzF.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfX)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                zzgdn.zzr(com.google.android.gms.ads.internal.zzv.zzr().zzb(uri), new zzcfm(this, list, path, uri), zzcaf.zzf);
                return;
            }
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        zzaa(com.google.android.gms.ads.internal.util.zzs.zzQ(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzo() {
        zzbcc zzbccVar = this.zzd;
        if (zzbccVar != null) {
            zzbccVar.zzc(10005);
        }
        this.zzC = true;
        this.zzp = 10004;
        this.zzq = "Page loaded delay cancel.";
        zzk();
        this.zzc.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzp() {
        synchronized (this.zzf) {
        }
        this.zzD++;
        zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzq() {
        this.zzD--;
        zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzr(int i7, int i9, boolean z3) {
        zzbst zzbstVar = this.zzx;
        if (zzbstVar != null) {
            zzbstVar.zzb(i7, i9);
        }
        zzbso zzbsoVar = this.zzz;
        if (zzbsoVar != null) {
            zzbsoVar.zzd(i7, i9, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcgy
    public final void zzs() {
        zzbya zzbyaVar = this.zza;
        if (zzbyaVar != null) {
            zzcfg zzcfgVar = this.zzc;
            WebView webViewZzG = zzcfgVar.zzG();
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (webViewZzG.isAttachedToWindow()) {
                zzac(webViewZzG, zzbyaVar, 10);
                return;
            }
            zzab();
            zzcfl zzcflVar = new zzcfl(this, zzbyaVar);
            this.zzH = zzcflVar;
            ((View) zzcfgVar).addOnAttachStateChangeListener(zzcflVar);
        }
    }

    public final void zzv(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z3, boolean z7, String str) {
        zzcfg zzcfgVar = this.zzc;
        boolean zZzaF = zzcfgVar.zzaF();
        boolean z10 = zzae(zZzaF, zzcfgVar) || z7;
        zzy(new AdOverlayInfoParcel(zzcVar, z10 ? null : this.zzg, zZzaF ? null : this.zzh, this.zzw, zzcfgVar.zzm(), zzcfgVar, z10 || !z3 ? null : this.zzm, str));
    }

    public final void zzw(String str, String str2, int i7) {
        zzecl zzeclVar = this.zzG;
        zzcfg zzcfgVar = this.zzc;
        zzy(new AdOverlayInfoParcel(zzcfgVar, zzcfgVar.zzm(), str, str2, 14, zzeclVar));
    }

    public final void zzx(boolean z3, int i7, boolean z7) {
        zzcfg zzcfgVar = this.zzc;
        boolean zZzae = zzae(zzcfgVar.zzaF(), zzcfgVar);
        boolean z10 = true;
        if (!zZzae && z7) {
            z10 = false;
        }
        zzy(new AdOverlayInfoParcel(zZzae ? null : this.zzg, this.zzh, this.zzw, zzcfgVar, z3, i7, zzcfgVar.zzm(), z10 ? null : this.zzm, zzad(zzcfgVar) ? this.zzG : null));
    }

    public final void zzy(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbso zzbsoVar = this.zzz;
        boolean zZzf = zzbsoVar != null ? zzbsoVar.zzf() : false;
        com.google.android.gms.ads.internal.zzv.zzj();
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zzc.getContext(), adOverlayInfoParcel, !zZzf, this.zzA);
        zzbya zzbyaVar = this.zza;
        if (zzbyaVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzbyaVar.zzh(str);
        }
    }

    public final void zzz(boolean z3, int i7, String str, String str2, boolean z7) {
        zzcfg zzcfgVar = this.zzc;
        boolean zZzaF = zzcfgVar.zzaF();
        boolean zZzae = zzae(zZzaF, zzcfgVar);
        boolean z10 = true;
        if (!zZzae && z7) {
            z10 = false;
        }
        zzy(new AdOverlayInfoParcel(zZzae ? null : this.zzg, zZzaF ? null : new zzcfn(zzcfgVar, this.zzh), this.zzk, this.zzl, this.zzw, zzcfgVar, z3, i7, str, str2, zzcfgVar.zzm(), z10 ? null : this.zzm, zzad(zzcfgVar) ? this.zzG : null));
    }
}
