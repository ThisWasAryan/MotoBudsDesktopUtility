package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import com.motorola.motobuds.ui.fragment.EarCanalTestDialog;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/EarCanalTestDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "DialogContent", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class EarCanalTestDialog extends DialogFragment {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/EarCanalTestDialog$Companion;", "", "", "DIALOG_TAG", "Ljava/lang/String;", "TITLE", "MESSAGE", "POSITIVE", "NEGATIVE", "STATE", "", "TESTING_CANCEL", "I", "TESTING_START", "SCHEME_PRESENT", "SCHEME_ABSENT", "TESTING_FAIL", "TESTING_FAIL_NOISE", "TESTING_DISMISS", "TESTING_PASS", "ATTENETION_EAR_BUD_NOT_IN_EAR", "ATTENETION_IN_MUSIC", "ATTENETION_IN_CALL", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static EarCanalTestDialog a(int i) {
            EarCanalTestDialog earCanalTestDialog = new EarCanalTestDialog();
            Bundle bundle = new Bundle();
            int i2 = R.string.quite_message;
            int i3 = R.string.quite_title;
            int i4 = R.string.ok;
            int i5 = 0;
            switch (i) {
                case 1:
                    i3 = R.string.adaptive_title_test_progress;
                    i2 = R.string.adaptive_message_test_progress;
                    i4 = R.string.adaptive_positive_test_progress;
                    break;
                case 2:
                    i3 = R.string.adaptive_title_scheme_present;
                    i2 = R.string.adaptive_message_scheme_present;
                    i4 = R.string.adaptive_positive_scheme_present;
                    i5 = R.string.adaptive_negative_scheme_present;
                    break;
                case 3:
                    i3 = R.string.adaptive_title_scheme_absent;
                    i2 = R.string.adaptive_message_scheme_absent;
                    i4 = R.string.adaptive_positive_scheme_absent;
                    i5 = R.string.adaptive_negative_scheme_absent;
                    break;
                case 4:
                    i3 = R.string.adaptive_title_result_fail;
                    i2 = R.string.adaptive_message_result_fail;
                    i4 = R.string.adaptive_positive_result_fail;
                    i5 = R.string.adaptive_negative_result_fail;
                    break;
                case 5:
                    i3 = R.string.adaptive_title_result_fail_noise;
                    i2 = R.string.adaptive_message_result_fail_noise;
                    i4 = R.string.adaptive_positive_result_fail_noise;
                    break;
                case 6:
                case 7:
                default:
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    break;
                case 8:
                    i3 = R.string.attenetion;
                    i2 = R.string.attenetion_message_bud;
                    break;
                case 9:
                case 10:
                    break;
            }
            bundle.putInt("title", i3);
            bundle.putInt("message", i2);
            bundle.putInt("positive", i4);
            bundle.putInt("negative", i5);
            bundle.putInt("state", i);
            earCanalTestDialog.h0(bundle);
            return earCanalTestDialog;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/EarCanalTestDialog$DialogContent;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class DialogContent {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DialogContent);
        }

        public final int hashCode() {
            return Integer.hashCode(0) + l.a(0, l.a(0, Integer.hashCode(0) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sbH = wa.h(0, 0, "DialogContent(title=", ", message=", ", positive=");
            sbH.append(0);
            sbH.append(", negative=");
            sbH.append(0);
            sbH.append(")");
            return sbH.toString();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        Bundle bundleC0 = c0();
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(d0(), R.style.AlertDialogTheme);
        final int i = bundleC0.getInt("state");
        View viewInflate = t().inflate(R.layout.ear_canal_test_dialog, (ViewGroup) null);
        ((AppCompatTextView) viewInflate.findViewById(R.id.title_text)).setText(bundleC0.getInt("title"));
        ((AppCompatTextView) viewInflate.findViewById(R.id.content_text)).setText(bundleC0.getInt("message"));
        Button button = (Button) viewInflate.findViewById(R.id.positive_button);
        Button button2 = (Button) viewInflate.findViewById(R.id.negative_button);
        button.setText(bundleC0.getInt("positive"));
        final int i2 = 0;
        button.setOnClickListener(new View.OnClickListener() { // from class: l5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                EarCanalTestDialog earCanalTestDialog = this;
                int i4 = i;
                switch (i3) {
                    case 0:
                        if (i4 == 1) {
                            ((BudsDetailFragment) earCanalTestDialog.e0()).w0(0);
                        } else if (i4 == 2) {
                            ((BudsDetailFragment) earCanalTestDialog.e0()).w0(2);
                        } else if (i4 == 3 || i4 == 4) {
                            ((BudsDetailFragment) earCanalTestDialog.e0()).w0(1);
                        } else if (i4 == 5) {
                            ((BudsDetailFragment) earCanalTestDialog.e0()).w0(6);
                        }
                        earCanalTestDialog.o0(false, false);
                        break;
                    default:
                        if (i4 == 3 || i4 == 4) {
                            ((BudsDetailFragment) earCanalTestDialog.e0()).v0(6);
                        } else {
                            ((BudsDetailFragment) earCanalTestDialog.e0()).v0(1);
                        }
                        earCanalTestDialog.o0(false, false);
                        break;
                }
            }
        });
        final int i3 = 1;
        if (i == 2 || i == 3 || i == 4) {
            button2.setText(bundleC0.getInt("negative"));
            button2.setOnClickListener(new View.OnClickListener() { // from class: l5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    EarCanalTestDialog earCanalTestDialog = this;
                    int i5 = i;
                    switch (i4) {
                        case 0:
                            if (i5 == 1) {
                                ((BudsDetailFragment) earCanalTestDialog.e0()).w0(0);
                            } else if (i5 == 2) {
                                ((BudsDetailFragment) earCanalTestDialog.e0()).w0(2);
                            } else if (i5 == 3 || i5 == 4) {
                                ((BudsDetailFragment) earCanalTestDialog.e0()).w0(1);
                            } else if (i5 == 5) {
                                ((BudsDetailFragment) earCanalTestDialog.e0()).w0(6);
                            }
                            earCanalTestDialog.o0(false, false);
                            break;
                        default:
                            if (i5 == 3 || i5 == 4) {
                                ((BudsDetailFragment) earCanalTestDialog.e0()).v0(6);
                            } else {
                                ((BudsDetailFragment) earCanalTestDialog.e0()).v0(1);
                            }
                            earCanalTestDialog.o0(false, false);
                            break;
                    }
                }
            });
        } else {
            button2.setVisibility(8);
        }
        if (i == 1) {
            ((ProgressBar) viewInflate.findViewById(R.id.test_progress_bar)).setVisibility(0);
        }
        materialAlertDialogBuilder.e(viewInflate);
        AlertDialog alertDialogA = materialAlertDialogBuilder.a();
        alertDialogA.setCanceledOnTouchOutside(false);
        return alertDialogA;
    }
}
