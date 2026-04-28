package com.kwai.network.a;

import android.view.View;
import android.widget.ImageView;
import com.kwai.network.a.al;
import com.kwai.network.a.vp;
import com.kwai.network.a.z;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class up implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z.b f23439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f23440b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ byte[] f23441a;

        public a(byte[] bArr) {
            this.f23441a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.b bVar = up.this.f23439a;
            byte[] bArr = this.f23441a;
            g5 g5Var = (g5) bVar;
            g5Var.getClass();
            try {
                g5Var.f22140a.a(bArr, g5Var.f22141b, g5Var.f22142c);
                al.b bVar2 = g5Var.f22143d;
                if (bVar2 != null) {
                    bVar2.onSuccess();
                }
            } catch (Exception e2) {
                al.b bVar3 = g5Var.f22143d;
                if (bVar3 != null) {
                    bVar3.a(e2);
                }
            }
        }
    }

    public up(vp.a aVar, z.b bVar, ImageView imageView) {
        this.f23439a = bVar;
        this.f23440b = imageView;
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ha
    public void b(String str, View view) {
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view, ga gaVar) {
    }

    @Override // com.kwai.network.a.ha
    public boolean a(String str, InputStream inputStream, ga gaVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        gc.a("ImageServiceImpl", "onDecode in");
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            bArr = new byte[1024];
        } catch (Exception unused) {
            ((g5) this.f23439a).getClass();
        }
        while (true) {
            int i7 = inputStream.read(bArr);
            if (i7 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i7);
            gc.a("ImageServiceImpl", "onDecode finish");
            return true;
        }
        this.f23440b.post(new a(byteArrayOutputStream.toByteArray()));
        inputStream.close();
        gc.a("ImageServiceImpl", "onDecode finish");
        return true;
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view, fa faVar) {
        z.b bVar = this.f23439a;
        new Exception(faVar.f22062b);
        ((g5) bVar).getClass();
    }
}
