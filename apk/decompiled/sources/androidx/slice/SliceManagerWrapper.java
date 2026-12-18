package androidx.slice;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class SliceManagerWrapper extends SliceManager {
    public final android.app.slice.SliceManager a;

    public SliceManagerWrapper(Context context) {
        this.a = (android.app.slice.SliceManager) context.getSystemService(android.app.slice.SliceManager.class);
    }

    @Override // androidx.slice.SliceManager
    public final Set b(Uri uri) {
        return SliceConvert.b(this.a.getPinnedSpecs(uri));
    }
}
