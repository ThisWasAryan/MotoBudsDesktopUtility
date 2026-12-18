package dagger.hilt.android.internal.builders;

import androidx.lifecycle.SavedStateHandle;
import dagger.hilt.DefineComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.lifecycle.RetainedLifecycleImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@DefineComponent.Builder
public interface ViewModelComponentBuilder {
    ViewModelComponentBuilder a(RetainedLifecycleImpl retainedLifecycleImpl);

    ViewModelComponentBuilder b(SavedStateHandle savedStateHandle);

    ViewModelComponent build();
}
