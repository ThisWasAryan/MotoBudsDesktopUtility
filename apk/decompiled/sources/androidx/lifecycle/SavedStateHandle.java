package androidx.lifecycle;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.internal.SavedStateHandleImpl;
import androidx.os.SavedStateReader;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyMap;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/SavedStateHandle;", "", "SavingStateLiveData", "Companion", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SavedStateHandle {
    public final LinkedHashMap a;
    public final SavedStateHandleImpl b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/SavedStateHandle$Companion;", "", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static SavedStateHandle a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new SavedStateHandle();
            }
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            return new SavedStateHandle(SavedStateReader.n(bundle));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/SavedStateHandle$SavingStateLiveData;", "T", "Landroidx/lifecycle/MutableLiveData;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class SavingStateLiveData<T> extends MutableLiveData<T> {
        public final String l;
        public final SavedStateHandle m;

        public SavingStateLiveData(SavedStateHandle savedStateHandle, Object obj) {
            super(obj);
            this.l = "IS_IN_FAIL_STATE";
            this.m = savedStateHandle;
        }

        @Override // androidx.lifecycle.LiveData
        public final void k(Object obj) {
            SavedStateHandleImpl savedStateHandleImpl;
            SavedStateHandle savedStateHandle = this.m;
            if (savedStateHandle != null && (savedStateHandleImpl = savedStateHandle.b) != null) {
                savedStateHandleImpl.a(obj, this.l);
            }
            super.k(obj);
        }
    }

    public SavedStateHandle() {
        this.a = new LinkedHashMap();
        this.b = new SavedStateHandleImpl(EmptyMap.f);
    }

    public SavedStateHandle(MapBuilder mapBuilder) {
        this.a = new LinkedHashMap();
        this.b = new SavedStateHandleImpl(mapBuilder);
    }
}
