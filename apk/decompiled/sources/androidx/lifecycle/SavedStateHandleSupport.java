package androidx.lifecycle;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryOwner;
import defpackage.j;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class SavedStateHandleSupport {
    public static final SavedStateHandleSupport$special$$inlined$Key$1 a = new SavedStateHandleSupport$special$$inlined$Key$1();
    public static final SavedStateHandleSupport$special$$inlined$Key$2 b = new SavedStateHandleSupport$special$$inlined$Key$2();
    public static final SavedStateHandleSupport$special$$inlined$Key$3 c = new SavedStateHandleSupport$special$$inlined$Key$3();

    public static final SavedStateHandle a(CreationExtras creationExtras) {
        creationExtras.getClass();
        SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) creationExtras.a(a);
        Bundle bundle = null;
        if (savedStateRegistryOwner == null) {
            j.x("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) creationExtras.a(b);
        if (viewModelStoreOwner == null) {
            j.x("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) creationExtras.a(c);
        String str = (String) creationExtras.a(ViewModelProvider.b);
        if (str == null) {
            j.x("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        SavedStateRegistry.SavedStateProvider savedStateProviderB = savedStateRegistryOwner.p().b();
        SavedStateHandlesProvider savedStateHandlesProvider = savedStateProviderB instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) savedStateProviderB : null;
        if (savedStateHandlesProvider == null) {
            j.m("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(viewModelStoreOwner).g;
        SavedStateHandle savedStateHandle = (SavedStateHandle) linkedHashMap.get(str);
        if (savedStateHandle != null) {
            return savedStateHandle;
        }
        savedStateHandlesProvider.b();
        Bundle bundle3 = savedStateHandlesProvider.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                savedStateHandlesProvider.c = null;
            }
            bundle = bundle4;
        }
        SavedStateHandle savedStateHandleA = SavedStateHandle.Companion.a(bundle, bundle2);
        linkedHashMap.put(str, savedStateHandleA);
        return savedStateHandleA;
    }

    public static final void b(SavedStateRegistryOwner savedStateRegistryOwner) {
        Lifecycle.State state = savedStateRegistryOwner.getF().d;
        if (state != Lifecycle.State.g && state != Lifecycle.State.h) {
            j.x("Failed requirement.");
        } else if (savedStateRegistryOwner.p().b() == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(savedStateRegistryOwner.p(), (ViewModelStoreOwner) savedStateRegistryOwner);
            savedStateRegistryOwner.p().c("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            savedStateRegistryOwner.getF().a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    public static final SavedStateHandlesVM c(ViewModelStoreOwner viewModelStoreOwner) {
        ViewModelProvider viewModelProviderA = ViewModelProvider.Companion.a(viewModelStoreOwner, new SavedStateHandleSupport$savedStateHandlesVM$1());
        return (SavedStateHandlesVM) viewModelProviderA.a.a(Reflection.a(SavedStateHandlesVM.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
