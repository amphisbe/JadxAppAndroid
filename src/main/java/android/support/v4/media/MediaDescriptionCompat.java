package android.support.v4.media;

import A5.f;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new f(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f9170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f9171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f9172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f9173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f9174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f9175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uri f9176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f9177i;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f9169a = str;
        this.f9170b = charSequence;
        this.f9171c = charSequence2;
        this.f9172d = charSequence3;
        this.f9173e = bitmap;
        this.f9174f = uri;
        this.f9175g = bundle;
        this.f9176h = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f9170b) + ", " + ((Object) this.f9171c) + ", " + ((Object) this.f9172d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        Object objBuild = this.f9177i;
        if (objBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f9169a);
            builder.setTitle(this.f9170b);
            builder.setSubtitle(this.f9171c);
            builder.setDescription(this.f9172d);
            builder.setIconBitmap(this.f9173e);
            builder.setIconUri(this.f9174f);
            builder.setExtras(this.f9175g);
            builder.setMediaUri(this.f9176h);
            objBuild = builder.build();
            this.f9177i = objBuild;
        }
        ((MediaDescription) objBuild).writeToParcel(parcel, i7);
    }
}
