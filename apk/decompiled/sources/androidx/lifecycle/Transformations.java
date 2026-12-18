package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.zc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"lifecycle-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class Transformations {
    public static final MediatorLiveData a(MutableLiveData mutableLiveData) {
        MediatorLiveData mediatorLiveData;
        mutableLiveData.getClass();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f = true;
        if (mutableLiveData.e != LiveData.k) {
            booleanRef.f = false;
            mediatorLiveData = new MediatorLiveData(mutableLiveData.d());
            mediatorLiveData.l = new SafeIterableMap();
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        mediatorLiveData.l(mutableLiveData, new Transformations$sam$androidx_lifecycle_Observer$0(new zc(mediatorLiveData, 0, booleanRef)));
        return mediatorLiveData;
    }
}
