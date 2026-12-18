package androidx.slice;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SliceItemHolder implements VersionedParcelable {
    public VersionedParcelable a;
    public Parcelable b;
    public String c;
    public int d;
    public long e;
    public Bundle f;
    public SliceItemPool g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface HolderHandler {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SliceItemPool {
        public final ArrayList a = new ArrayList();
    }
}
