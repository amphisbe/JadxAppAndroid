package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.al;
import com.kwai.network.a.h5;
import com.kwai.network.a.vp;
import com.kwai.network.a.z;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class tp implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z.c f23353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vp.a f23354b;

    public tp(vp.a aVar, z.c cVar) {
        this.f23354b = aVar;
        this.f23353a = cVar;
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ha
    public void b(String str, View view) {
    }

    @Override // com.kwai.network.a.ha
    public boolean a(String str, InputStream inputStream, ga gaVar) {
        return false;
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view, ga gaVar) {
        z.c cVar = this.f23353a;
        Bitmap bitmap = gaVar.f22155a;
        al.a aVar = (al.a) ((h5.a) cVar).f22249a.get();
        if (aVar != null) {
            aVar.a(bitmap);
        } else {
            gc.c("LoadImageService", "weak listener 为空");
        }
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view, fa faVar) {
        Bitmap bitmapDecodeResource = this.f23354b.f23539d != 0 ? BitmapFactory.decodeResource(ServiceManager.getContext().getResources(), this.f23354b.f23539d) : null;
        BitmapDrawable bitmapDrawable = bitmapDecodeResource != null ? new BitmapDrawable(ServiceManager.getContext().getResources(), bitmapDecodeResource) : null;
        Exception exc = (faVar == null || faVar.f22062b == null) ? new Exception("unkown error.") : new Exception(faVar.f22062b);
        al.a aVar = (al.a) ((h5.a) this.f23353a).f22249a.get();
        if (aVar != null) {
            aVar.a(exc, bitmapDrawable);
        } else {
            gc.c("LoadImageService", "weak listener 为空");
        }
    }
}
