package B;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {
    public static J a(Notification.BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
            return null;
        }
        PendingIntent intent = bubbleMetadata.getIntent();
        Icon icon = bubbleMetadata.getIcon();
        PorterDuff.Mode mode = IconCompat.k;
        F.c.a(icon);
        if (intent == null) {
            throw new NullPointerException("Bubble requires non-null pending intent");
        }
        bubbleMetadata.getAutoExpandBubble();
        bubbleMetadata.getDeleteIntent();
        bubbleMetadata.isNotificationSuppressed();
        if (bubbleMetadata.getDesiredHeight() != 0) {
            Math.max(bubbleMetadata.getDesiredHeight(), 0);
        }
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            bubbleMetadata.getDesiredHeightResId();
        }
        return new J();
    }
}
