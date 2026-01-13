package j0;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f2895a = new x();

    private x() {
    }

    public final void A(ViewStructure viewStructure, int i5) {
        viewStructure.setVisibility(i5);
    }

    public final CharSequence B(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    public final int a(ViewStructure viewStructure, int i5) {
        return viewStructure.addChildCount(i5);
    }

    public final AutofillValue b(String str) {
        return AutofillValue.forText(str);
    }

    public final boolean c(AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    public final boolean d(AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    public final boolean e(AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    public final boolean f(AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    public final ViewStructure g(ViewStructure viewStructure, int i5) {
        return viewStructure.newChild(i5);
    }

    public final void h(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    public final void i(ViewStructure viewStructure, AutofillId autofillId, int i5) {
        viewStructure.setAutofillId(autofillId, i5);
    }

    public final void j(ViewStructure viewStructure, int i5) {
        viewStructure.setAutofillType(i5);
    }

    public final void k(ViewStructure viewStructure, AutofillValue autofillValue) {
        viewStructure.setAutofillValue(autofillValue);
    }

    public final void l(ViewStructure viewStructure, boolean z4) {
        viewStructure.setCheckable(z4);
    }

    public final void m(ViewStructure viewStructure, boolean z4) {
        viewStructure.setChecked(z4);
    }

    public final void n(ViewStructure viewStructure, String str) {
        viewStructure.setClassName(str);
    }

    public final void o(ViewStructure viewStructure, boolean z4) {
        viewStructure.setClickable(z4);
    }

    public final void p(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setContentDescription(charSequence);
    }

    public final void q(ViewStructure viewStructure, boolean z4) {
        viewStructure.setDataIsSensitive(z4);
    }

    public final void r(ViewStructure viewStructure, int i5, int i6, int i7, int i8, int i9, int i10) {
        viewStructure.setDimens(i5, i6, i7, i8, i9, i10);
    }

    public final void s(ViewStructure viewStructure, boolean z4) {
        viewStructure.setEnabled(z4);
    }

    public final void t(ViewStructure viewStructure, boolean z4) {
        viewStructure.setFocusable(z4);
    }

    public final void u(ViewStructure viewStructure, boolean z4) {
        viewStructure.setFocused(z4);
    }

    public final void v(ViewStructure viewStructure, int i5, String str, String str2, String str3) {
        viewStructure.setId(i5, str, str2, str3);
    }

    public final void w(ViewStructure viewStructure, int i5) {
        viewStructure.setInputType(i5);
    }

    public final void x(ViewStructure viewStructure, boolean z4) {
        viewStructure.setLongClickable(z4);
    }

    public final void y(ViewStructure viewStructure, boolean z4) {
        viewStructure.setSelected(z4);
    }

    public final void z(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setText(charSequence);
    }
}
