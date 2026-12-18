package dagger.hilt.android.internal.managers;

import androidx.lifecycle.viewmodel.MutableCreationExtras;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class SavedStateHandleHolder {
    public MutableCreationExtras a;
    public final boolean b = true;

    public SavedStateHandleHolder(MutableCreationExtras mutableCreationExtras) {
        this.a = mutableCreationExtras;
    }

    public final boolean a() {
        return this.a == null;
    }

    public final void b(MutableCreationExtras mutableCreationExtras) {
        Preconditions.a(this.b, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
        this.a = mutableCreationExtras;
    }
}
