package C2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f844c = {"_data"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f845d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f847b;

    public /* synthetic */ a(ContentResolver contentResolver, int i7) {
        this.f846a = i7;
        this.f847b = contentResolver;
    }

    @Override // C2.c
    public final Cursor a(Uri uri) {
        switch (this.f846a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f847b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f844c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f847b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f845d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
