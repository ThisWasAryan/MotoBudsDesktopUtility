package androidx.compose.ui.semantics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsProperties;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SemanticsProperties {
    public static final SemanticsPropertyKey a = SemanticsPropertiesKt.b("ContentDescription", SemanticsProperties$ContentDescription$1.g);
    public static final SemanticsPropertyKey b = SemanticsPropertiesKt.a("StateDescription");
    public static final SemanticsPropertyKey c = SemanticsPropertiesKt.a("ProgressBarRangeInfo");
    public static final SemanticsPropertyKey d = SemanticsPropertiesKt.b("PaneTitle", SemanticsProperties$PaneTitle$1.g);
    public static final SemanticsPropertyKey e = SemanticsPropertiesKt.a("SelectableGroup");
    public static final SemanticsPropertyKey f = SemanticsPropertiesKt.a("CollectionInfo");
    public static final SemanticsPropertyKey g = SemanticsPropertiesKt.a("CollectionItemInfo");
    public static final SemanticsPropertyKey h = SemanticsPropertiesKt.a("Heading");
    public static final SemanticsPropertyKey i = SemanticsPropertiesKt.a("Disabled");
    public static final SemanticsPropertyKey j = SemanticsPropertiesKt.a("LiveRegion");
    public static final SemanticsPropertyKey k = SemanticsPropertiesKt.a("Focused");
    public static final SemanticsPropertyKey l = SemanticsPropertiesKt.a("IsTraversalGroup");
    public static final SemanticsPropertyKey m = new SemanticsPropertyKey("InvisibleToUser", SemanticsProperties$InvisibleToUser$1.g);
    public static final SemanticsPropertyKey n = SemanticsPropertiesKt.b("TraversalIndex", SemanticsProperties$TraversalIndex$1.g);
    public static final SemanticsPropertyKey o = SemanticsPropertiesKt.a("HorizontalScrollAxisRange");
    public static final SemanticsPropertyKey p = SemanticsPropertiesKt.a("VerticalScrollAxisRange");
    public static final SemanticsPropertyKey q = SemanticsPropertiesKt.b("IsPopup", SemanticsProperties$IsPopup$1.g);
    public static final SemanticsPropertyKey r = SemanticsPropertiesKt.b("IsDialog", SemanticsProperties$IsDialog$1.g);
    public static final SemanticsPropertyKey s = SemanticsPropertiesKt.b("Role", SemanticsProperties$Role$1.g);
    public static final SemanticsPropertyKey t = new SemanticsPropertyKey("TestTag", false, SemanticsProperties$TestTag$1.g);
    public static final SemanticsPropertyKey u = SemanticsPropertiesKt.b("Text", SemanticsProperties$Text$1.g);
    public static final SemanticsPropertyKey v = new SemanticsPropertyKey("TextSubstitution");
    public static final SemanticsPropertyKey w = new SemanticsPropertyKey("IsShowingTextSubstitution");
    public static final SemanticsPropertyKey x = SemanticsPropertiesKt.a("EditableText");
    public static final SemanticsPropertyKey y = SemanticsPropertiesKt.a("TextSelectionRange");
    public static final SemanticsPropertyKey z = SemanticsPropertiesKt.a("ImeAction");
    public static final SemanticsPropertyKey A = SemanticsPropertiesKt.a("Selected");
    public static final SemanticsPropertyKey B = SemanticsPropertiesKt.a("ToggleableState");
    public static final SemanticsPropertyKey C = SemanticsPropertiesKt.a("Password");
    public static final SemanticsPropertyKey D = SemanticsPropertiesKt.a("Error");
    public static final SemanticsPropertyKey E = new SemanticsPropertyKey("IndexForKey");
}
