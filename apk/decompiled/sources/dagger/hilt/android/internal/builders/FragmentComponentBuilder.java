package dagger.hilt.android.internal.builders;

import androidx.fragment.app.Fragment;
import dagger.hilt.DefineComponent;
import dagger.hilt.android.components.FragmentComponent;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@DefineComponent.Builder
public interface FragmentComponentBuilder {
    FragmentComponentBuilder a(Fragment fragment);

    FragmentComponent build();
}
