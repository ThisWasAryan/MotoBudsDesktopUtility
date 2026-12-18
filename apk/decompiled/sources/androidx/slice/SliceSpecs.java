package androidx.slice;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SliceSpecs {
    public static final SliceSpec a = new SliceSpec("androidx.slice.BASIC", 1);
    public static final SliceSpec b = new SliceSpec("androidx.slice.LIST", 1);
    public static final SliceSpec c = new SliceSpec("androidx.slice.LIST", 2);

    static {
        new SliceSpec("androidx.slice.MESSAGING", 1);
    }
}
