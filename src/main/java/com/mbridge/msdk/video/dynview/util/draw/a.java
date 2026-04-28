package com.mbridge.msdk.video.dynview.util.draw;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.video.dynview.c;
import com.mbridge.msdk.video.dynview.shape.a;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f29467d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f29468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f29469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f29470c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a, reason: collision with other inner class name */
    public class RunnableC0292a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f29471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f29472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f29473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f29474d;

        /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a$a, reason: collision with other inner class name */
        public class RunnableC0293a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a.b f29476a;

            public RunnableC0293a(a.b bVar) {
                this.f29476a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f29468a == null || this.f29476a.a() == null) {
                    return;
                }
                a.this.f29468a.setBackground(this.f29476a.a());
            }
        }

        public RunnableC0292a(Bitmap bitmap, int i7, float f5, float f10) {
            this.f29471a = bitmap;
            this.f29472b = i7;
            this.f29473c = f5;
            this.f29474d = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Bitmap bitmapA = z.a(this.f29471a, 10);
                Bitmap bitmapA2 = z.a(this.f29471a, 10);
                a.b bVarA = com.mbridge.msdk.video.dynview.shape.a.a();
                bVarA.a(this.f29472b).b(bitmapA).a(bitmapA2);
                if (this.f29472b == 2) {
                    float f5 = this.f29473c;
                    float f10 = this.f29474d;
                    if (f5 > f10) {
                        bVarA.b(f5).a(this.f29474d);
                    } else {
                        bVarA.b(f10).a(this.f29473c);
                    }
                } else {
                    bVarA.b(this.f29473c).a(this.f29474d);
                }
                if (a.this.f29468a != null) {
                    a.this.f29468a.post(new RunnableC0293a(bVarA));
                }
            } catch (Exception e2) {
                p0.b("ChoiceOneDrawBitBg", e2.getMessage());
            }
        }
    }

    private a() {
    }

    public void b() {
        if (this.f29468a != null) {
            this.f29468a = null;
        }
        Bitmap bitmap = this.f29469b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f29469b.recycle();
            this.f29469b = null;
        }
        Bitmap bitmap2 = this.f29470c;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.f29470c.recycle();
        this.f29470c = null;
    }

    public static a a() {
        a aVar;
        if (f29467d != null) {
            return f29467d;
        }
        synchronized (a.class) {
            try {
                if (f29467d == null) {
                    f29467d = new a();
                }
                aVar = f29467d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public void a(Map<String, Bitmap> map, c cVar, View view) {
        if (view == null || cVar == null || map == null || map.size() == 0 || map.size() < 2 || cVar.b() == null || cVar.b().size() < 2) {
            return;
        }
        this.f29468a = view;
        int iH = cVar.h();
        float fM = cVar.m();
        float fK = cVar.k();
        try {
            List<CampaignEx> listB = cVar.b();
            String md5 = listB.get(0) != null ? SameMD5.getMD5(listB.get(0).getImageUrl()) : "";
            String md52 = listB.get(1) != null ? SameMD5.getMD5(listB.get(1).getImageUrl()) : "";
            Bitmap bitmap = (TextUtils.isEmpty(md5) || !map.containsKey(md5)) ? null : map.get(md5);
            Bitmap bitmap2 = (TextUtils.isEmpty(md52) || !map.containsKey(md52)) ? null : map.get(md52);
            if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            a(iH, fM, fK, bitmap, bitmap2);
        } catch (Exception e2) {
            p0.b("ChoiceOneDrawBitBg", e2.getMessage());
        }
    }

    private synchronized void a(int i7, float f5, float f10, Bitmap bitmap, Bitmap bitmap2) {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new RunnableC0292a(bitmap, i7, f5, f10));
        } catch (Exception e2) {
            p0.a("ChoiceOneDrawBitBg", e2.getMessage());
        }
    }
}
