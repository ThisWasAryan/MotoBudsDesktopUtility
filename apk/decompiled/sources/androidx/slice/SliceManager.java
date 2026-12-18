package androidx.slice;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public abstract class SliceManager {
    public static SliceManager a(Context context) {
        return new SliceManagerWrapper(context);
    }

    public abstract Set b(Uri uri);
}
