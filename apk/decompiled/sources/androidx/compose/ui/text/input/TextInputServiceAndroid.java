package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.TextRange;
import defpackage.xc;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "TextInputCommand", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextInputServiceAndroid implements PlatformTextInputService {
    public final View a;
    public final InputMethodManagerImpl b;
    public final xc c;
    public boolean d;
    public Function1 e;
    public Function1 f;
    public TextFieldValue g;
    public ImeOptions h;
    public final ArrayList i;
    public final Lazy j;
    public Rect k;
    public final CursorAnchorInfoController l;
    public final MutableVector m;
    public a n;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class TextInputCommand {
        public static final TextInputCommand f;
        public static final TextInputCommand g;
        public static final TextInputCommand h;
        public static final TextInputCommand i;
        public static final /* synthetic */ TextInputCommand[] j;

        static {
            TextInputCommand textInputCommand = new TextInputCommand("StartInput", 0);
            f = textInputCommand;
            TextInputCommand textInputCommand2 = new TextInputCommand("StopInput", 1);
            g = textInputCommand2;
            TextInputCommand textInputCommand3 = new TextInputCommand("ShowKeyboard", 2);
            h = textInputCommand3;
            TextInputCommand textInputCommand4 = new TextInputCommand("HideKeyboard", 3);
            i = textInputCommand4;
            j = new TextInputCommand[]{textInputCommand, textInputCommand2, textInputCommand3, textInputCommand4};
        }

        public static TextInputCommand valueOf(String str) {
            return (TextInputCommand) Enum.valueOf(TextInputCommand.class, str);
        }

        public static TextInputCommand[] values() {
            return (TextInputCommand[]) j.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[TextInputCommand.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TextInputServiceAndroid(View view, AndroidComposeView androidComposeView) {
        InputMethodManagerImpl inputMethodManagerImpl = new InputMethodManagerImpl(view);
        xc xcVar = new xc(Choreographer.getInstance());
        this.a = view;
        this.b = inputMethodManagerImpl;
        this.c = xcVar;
        this.e = TextInputServiceAndroid$onEditCommand$1.g;
        this.f = TextInputServiceAndroid$onImeActionPerformed$1.g;
        this.g = new TextFieldValue(TextRange.b, 4, "");
        this.h = ImeOptions.f;
        this.i = new ArrayList();
        this.j = LazyKt.a(LazyThreadSafetyMode.g, new Function0<BaseInputConnection>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new BaseInputConnection(this.g.a, false);
            }
        });
        this.l = new CursorAnchorInfoController(androidComposeView, inputMethodManagerImpl);
        this.m = new MutableVector(new TextInputCommand[16]);
    }

    public final void a() {
        b(TextInputCommand.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.text.input.a, java.lang.Runnable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(TextInputCommand textInputCommand) {
        this.m.c(textInputCommand);
        if (this.n == null) {
            ?? r2 = new Runnable() { // from class: androidx.compose.ui.text.input.a
                @Override // java.lang.Runnable
                public final void run() {
                    TextInputServiceAndroid textInputServiceAndroid = this.f;
                    InputMethodManagerImpl inputMethodManagerImpl = textInputServiceAndroid.b;
                    textInputServiceAndroid.n = null;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    MutableVector mutableVector = textInputServiceAndroid.m;
                    int i = mutableVector.h;
                    if (i > 0) {
                        Object[] objArr = mutableVector.f;
                        int i2 = 0;
                        do {
                            TextInputServiceAndroid.TextInputCommand textInputCommand2 = (TextInputServiceAndroid.TextInputCommand) objArr[i2];
                            int iOrdinal = textInputCommand2.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal == 1) {
                                    Boolean bool = Boolean.FALSE;
                                    objectRef.f = bool;
                                    objectRef2.f = bool;
                                } else if ((iOrdinal == 2 || iOrdinal == 3) && !Intrinsics.a(objectRef.f, Boolean.FALSE)) {
                                    objectRef2.f = Boolean.valueOf(textInputCommand2 == TextInputServiceAndroid.TextInputCommand.h);
                                }
                            } else {
                                Boolean bool2 = Boolean.TRUE;
                                objectRef.f = bool2;
                                objectRef2.f = bool2;
                            }
                            i2++;
                        } while (i2 < i);
                    }
                    mutableVector.h();
                    if (Intrinsics.a(objectRef.f, Boolean.TRUE)) {
                        ((android.view.inputmethod.InputMethodManager) inputMethodManagerImpl.b.getValue()).restartInput(inputMethodManagerImpl.a);
                    }
                    Boolean bool3 = (Boolean) objectRef2.f;
                    if (bool3 != null) {
                        if (bool3.booleanValue()) {
                            inputMethodManagerImpl.c.b();
                        } else {
                            inputMethodManagerImpl.c.a();
                        }
                    }
                    if (Intrinsics.a(objectRef.f, Boolean.FALSE)) {
                        ((android.view.inputmethod.InputMethodManager) inputMethodManagerImpl.b.getValue()).restartInput(inputMethodManagerImpl.a);
                    }
                }
            };
            this.c.execute(r2);
            this.n = r2;
        }
    }

    public final void c() {
        b(TextInputCommand.h);
    }

    public final void d() {
        b(TextInputCommand.f);
    }

    public final void e(TextFieldValue textFieldValue, ImeOptions imeOptions, Function1 function1, Function1 function2) {
        this.d = true;
        this.g = textFieldValue;
        this.h = imeOptions;
        this.e = function1;
        this.f = function2;
        b(TextInputCommand.f);
    }

    public final void f() {
        this.d = false;
        this.e = TextInputServiceAndroid$stopInput$1.g;
        this.f = TextInputServiceAndroid$stopInput$2.g;
        this.k = null;
        b(TextInputCommand.g);
    }
}
