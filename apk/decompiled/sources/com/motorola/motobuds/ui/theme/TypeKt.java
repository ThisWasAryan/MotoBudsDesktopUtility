package com.motorola.motobuds.ui.theme;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.Typography;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.motorola.motobuds.R;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class TypeKt {
    public static final FontListFontFamily a;
    public static final FontListFontFamily b;
    public static final Typography c;

    static {
        FontWeight fontWeight = FontWeight.j;
        List listAsList = Arrays.asList(FontKt.a(R.font.rookery_new_regular, fontWeight, 12));
        listAsList.getClass();
        FontListFontFamily fontListFontFamily = new FontListFontFamily(listAsList);
        a = fontListFontFamily;
        FontWeight fontWeight2 = FontWeight.m;
        List listAsList2 = Arrays.asList(FontKt.a(R.font.rookery_new_bold, fontWeight2, 12));
        listAsList2.getClass();
        FontListFontFamily fontListFontFamily2 = new FontListFontFamily(listAsList2);
        b = fontListFontFamily2;
        c = new Typography(new TextStyle(0L, TextUnitKt.b(32), fontWeight2, fontListFontFamily2, TextUnitKt.a(-0.4d), 0, TextUnitKt.b(40), 16645977), new TextStyle(0L, TextUnitKt.b(16), fontWeight, fontListFontFamily, TextUnitKt.a(0.5d), 0, TextUnitKt.b(24), 16645977), new TextStyle(0L, TextUnitKt.b(14), fontWeight2, fontListFontFamily, TextUnitKt.a(0.1d), 0, TextUnitKt.b(20), 16645977), new TextStyle(0L, TextUnitKt.b(11), fontWeight, fontListFontFamily, TextUnitKt.a(0.5d), 0, TextUnitKt.b(16), 16645977), 11767);
    }
}
