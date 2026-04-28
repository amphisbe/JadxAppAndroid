package com.kwai.network.a;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.just.agentweb.AgentWebPermissions;
import com.kwai.network.a.ub;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class tb implements ub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23300c;

    public tb(Context context) {
        this(context, 5000, 20000);
    }

    @Override // com.kwai.network.a.ub
    public InputStream a(String str, Object obj) throws IOException {
        Bitmap thumbnail;
        int iOrdinal = ub.a.c(str).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            HttpURLConnection httpURLConnectionB = b(str, obj);
            for (int i7 = 0; httpURLConnectionB.getResponseCode() / 100 == 3 && i7 < 5; i7++) {
                httpURLConnectionB = b(httpURLConnectionB.getHeaderField(AgentWebPermissions.ACTION_LOCATION), obj);
            }
            try {
                InputStream inputStream = httpURLConnectionB.getInputStream();
                if (httpURLConnectionB.getResponseCode() == 200) {
                    return new fb(new BufferedInputStream(inputStream, 32768), httpURLConnectionB.getContentLength());
                }
                C3139f.a(inputStream);
                throw new IOException("Image request failed with response code " + httpURLConnectionB.getResponseCode());
            } catch (IOException e2) {
                do {
                } while (httpURLConnectionB.getErrorStream().read(new byte[32768], 0, 32768) != -1);
                throw e2;
            }
        }
        if (iOrdinal == 2) {
            String strA = ub.a.FILE.a(str);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
            if (mimeTypeFromExtension == null || !mimeTypeFromExtension.startsWith("video/")) {
                return new fb(new BufferedInputStream(new FileInputStream(strA), 32768), (int) new File(strA).length());
            }
            Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strA, 2);
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                return this.f23298a.getAssets().open(ub.a.ASSETS.a(str));
            }
            if (iOrdinal == 5) {
                return this.f23298a.getResources().openRawResource(Integer.parseInt(ub.a.DRAWABLE.a(str)));
            }
            throw new UnsupportedOperationException(AbstractC4549a.g("UIL doesn't support scheme(protocol) by default [", str, "]. You should implement this support yourself (BaseImageDownloader.getStreamFromOtherSource(...))"));
        }
        ContentResolver contentResolver = this.f23298a.getContentResolver();
        Uri uri = Uri.parse(str);
        String type = this.f23298a.getContentResolver().getType(uri);
        if (type == null || !type.startsWith("video/") || (thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, Long.valueOf(uri.getLastPathSegment()).longValue(), 1, null)) == null) {
            return contentResolver.openInputStream(uri);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        thumbnail.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
        return new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
    }

    public HttpURLConnection b(String str, Object obj) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).openConnection();
        httpURLConnection.setConnectTimeout(this.f23299b);
        httpURLConnection.setReadTimeout(this.f23300c);
        return httpURLConnection;
    }

    public tb(Context context, int i7, int i9) {
        this.f23298a = context.getApplicationContext();
        this.f23299b = i7;
        this.f23300c = i9;
    }
}
