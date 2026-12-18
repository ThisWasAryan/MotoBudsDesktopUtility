package androidx.compose.ui.text.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.emoji2.text.EmojiCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/platform/DefaultImpl;", "Landroidx/compose/ui/text/platform/EmojiCompatStatusDelegate;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DefaultImpl implements EmojiCompatStatusDelegate {
    public State a;

    public final State a() {
        EmojiCompat emojiCompatA = EmojiCompat.a();
        if (emojiCompatA.d() == 1) {
            return new ImmutableBool(true);
        }
        final ParcelableSnapshotMutableState parcelableSnapshotMutableStateE = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
        emojiCompatA.k(new EmojiCompat.InitCallback() { // from class: androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1
            @Override // androidx.emoji2.text.EmojiCompat.InitCallback
            public final void a() {
                this.a = EmojiCompatStatus_androidKt.a;
            }

            @Override // androidx.emoji2.text.EmojiCompat.InitCallback
            public final void b() {
                parcelableSnapshotMutableStateE.setValue(Boolean.TRUE);
                this.a = new ImmutableBool(true);
            }
        });
        return parcelableSnapshotMutableStateE;
    }
}
