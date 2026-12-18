package dagger.hilt.android.internal.builders;

import dagger.hilt.DefineComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@DefineComponent.Builder
public interface ActivityRetainedComponentBuilder {
    ActivityRetainedComponentBuilder a(SavedStateHandleHolder savedStateHandleHolder);

    ActivityRetainedComponent build();
}
