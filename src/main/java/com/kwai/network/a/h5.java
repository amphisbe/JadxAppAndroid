package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.al;
import com.kwai.network.a.vp;
import com.kwai.network.a.wa;
import com.kwai.network.a.z;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class h5 implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Integer> f22248a;

    public class a implements z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WeakReference f22249a;

        public a(h5 h5Var, WeakReference weakReference) {
            this.f22249a = weakReference;
        }
    }

    public h5() {
        HashMap map = new HashMap();
        this.f22248a = map;
        map.put("ad_i18n_ads_reward_no_sound", Integer.valueOf(R.drawable.kwai_network_ads_no_sound));
        map.put("ad_i18n_ads_reward_with_sound", Integer.valueOf(R.drawable.kwai_network_ads_with_sound));
        map.put("ad_i18n_riaid_icon_link_black", Integer.valueOf(R.drawable.kwai_network_riaid_icon_link_black));
    }

    @Nullable
    public final z.a a() {
        z zVar = (z) ServiceManager.get(z.class);
        if (zVar != null) {
            return zVar.get();
        }
        return null;
    }

    @Override // com.kwai.network.a.al
    public void a(@NonNull String str, @Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable al.a aVar) {
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null) {
            if (aVar != null) {
                aVar.a(new Exception("uri的scheme为空"), drawable2);
                return;
            } else {
                gc.c("LoadImageService", "listener 为空");
                return;
            }
        }
        if (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) {
            gc.d("LoadImageService", "加载的非网络图片 url: " + str);
        } else if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.a(new Exception("图片为空"), drawable2);
            } else {
                gc.c("LoadImageService", "listener 为空");
            }
        }
        WeakReference weakReference = new WeakReference(aVar);
        z.a aVarA = a();
        if (aVarA == null) {
            if (aVar != null) {
                aVar.a(new Exception("图片加载服务为空"), drawable2);
            }
            gc.c("LoadImageService", "图片加载服务为空");
            return;
        }
        a aVar2 = new a(this, weakReference);
        vp.a aVar3 = (vp.a) aVarA;
        if (str == null) {
            return;
        }
        String strA = aVar3.a(str);
        if (aVar3.f23540e == null) {
            aVar3.f23540e = Bitmap.Config.ARGB_8888;
        }
        wa.a aVarA2 = new wa.a().a(aVar3.f23540e);
        aVarA2.f23619i = false;
        aVarA2.f23618h = true;
        aVarA2.f23611a = aVar3.f23538c;
        int i7 = aVar3.f23539d;
        aVarA2.f23612b = i7;
        aVarA2.f23613c = i7;
        wa waVar = new wa(aVarA2);
        xa xaVarA = xa.a();
        ib ibVar = new ib(aVar3.f23536a, aVar3.f23537b);
        tp tpVar = new tp(aVar3, aVar2);
        if (xaVarA.f23686a == null) {
            throw new IllegalStateException("ImageLoader must be init with configuration before using");
        }
        xaVarA.a(strA, new xb(strA, ibVar, lb.CROP), waVar, tpVar, null);
    }

    @Override // com.kwai.network.a.al
    public void a(@NonNull String str, @NonNull ImageView imageView) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (scheme == null) {
            return;
        }
        if (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) {
            if (scheme.equalsIgnoreCase("file") && TextUtils.equals(uri.getHost(), "drawable")) {
                Integer num = this.f22248a.get(uri.getQueryParameter("id"));
                if (num != null) {
                    imageView.setImageResource(num.intValue());
                    return;
                }
                return;
            }
            StringBuilder sb2 = new StringBuilder("加载本地图片 url：");
            sb2.append(str);
            gc.d("LoadImageService", sb2.toString());
        }
        if (TextUtils.isEmpty(str)) {
            gc.c("LoadImageService", "解析url失败 url：" + str);
            return;
        }
        z.a aVarA = a();
        if (aVarA != null) {
            f5 f5Var = new f5(this, null);
            vp.a aVar = (vp.a) aVarA;
            if (imageView == null || str == null) {
                return;
            }
            String strA = aVar.a(str);
            if (aVar.f23540e == null) {
                aVar.f23540e = Bitmap.Config.ARGB_8888;
            }
            wa.a aVarA2 = new wa.a().a(aVar.f23540e);
            aVarA2.f23619i = false;
            aVarA2.f23618h = true;
            aVarA2.f23611a = aVar.f23538c;
            int i7 = aVar.f23539d;
            aVarA2.f23612b = i7;
            aVarA2.f23613c = i7;
            wa waVar = new wa(aVarA2);
            xa xaVarA = xa.a();
            sp spVar = new sp(aVar, f5Var);
            xaVarA.getClass();
            xaVarA.a(strA, new wb(imageView), waVar, spVar, null);
        }
    }

    @Override // com.kwai.network.a.al
    public void a(@NonNull String str, @NonNull ll llVar, int i7, int i9) {
        StringBuilder sb2;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (scheme == null) {
            return;
        }
        if (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) {
            if (!scheme.equalsIgnoreCase("file")) {
                sb2 = new StringBuilder("加载其他类型图片 url：");
            } else {
                if (TextUtils.equals(uri.getHost(), "drawable")) {
                    Integer num = this.f22248a.get(uri.getQueryParameter("id"));
                    if (num != null) {
                        llVar.setImageResource(num.intValue());
                        return;
                    }
                    return;
                }
                sb2 = new StringBuilder("加载本地图片 url：");
            }
            sb2.append(str);
            gc.d("LoadImageService", sb2.toString());
        }
        if (TextUtils.isEmpty(str)) {
            gc.c("LoadImageService", "解析url失败 url：" + str);
            return;
        }
        z.a aVarA = a();
        if (aVarA != null) {
            vp.a aVar = (vp.a) aVarA;
            aVar.f23536a = i7;
            aVar.f23537b = i9;
            g5 g5Var = new g5(this, llVar, i7, i9, null);
            gc.a("ImageServiceImpl", "Start");
            if (llVar == null || str == null) {
                return;
            }
            String strA = aVar.a(str);
            if (aVar.f23540e == null) {
                aVar.f23540e = Bitmap.Config.ARGB_8888;
            }
            wa.a aVarA2 = new wa.a().a(aVar.f23540e);
            aVarA2.f23619i = false;
            aVarA2.f23618h = true;
            aVarA2.f23611a = aVar.f23538c;
            int i10 = aVar.f23539d;
            aVarA2.f23612b = i10;
            aVarA2.f23613c = i10;
            wa waVar = new wa(aVarA2);
            xa xaVarA = xa.a();
            up upVar = new up(aVar, g5Var, llVar);
            xaVarA.getClass();
            xaVarA.a(strA, new wb(llVar), waVar, upVar, null);
        }
    }
}
