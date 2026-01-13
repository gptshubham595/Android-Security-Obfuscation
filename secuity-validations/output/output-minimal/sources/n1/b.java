package n1;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import x1.d;
import x1.e;
import x1.i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!o1.n0.a(spannableString, p1.c.class)) {
            v1.d.x(spannableString, new p1.c(), spannableString.length() - 1, spannableString.length() - 1);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(o1.h1 h1Var, int i5) {
        int iL = h1Var.l();
        for (int i6 = 0; i6 < iL; i6++) {
            if (h1Var.k(i6) > i5) {
                return i6;
            }
        }
        return h1Var.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(o2 o2Var, boolean z4) {
        if (z4 && !y1.u.e(o2Var.q(), y1.v.e(0)) && !y1.u.e(o2Var.q(), y1.u.f6149b.a())) {
            int iZ = o2Var.z();
            i.a aVar = x1.i.f6048b;
            if (!x1.i.k(iZ, aVar.g()) && !x1.i.k(o2Var.z(), aVar.f()) && !x1.i.k(o2Var.z(), aVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(int i5) {
        i.a aVar = x1.i.f6048b;
        if (x1.i.k(i5, aVar.d())) {
            return 3;
        }
        if (x1.i.k(i5, aVar.e())) {
            return 4;
        }
        if (x1.i.k(i5, aVar.a())) {
            return 2;
        }
        return (!x1.i.k(i5, aVar.f()) && x1.i.k(i5, aVar.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i5) {
        e.b.a aVar = e.b.f6008a;
        if (e.b.e(i5, aVar.c())) {
            return 0;
        }
        if (e.b.e(i5, aVar.b())) {
            return 1;
        }
        return e.b.e(i5, aVar.a()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(int i5) {
        d.a aVar = x1.d.f5997b;
        if (x1.d.g(i5, aVar.a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        x1.d.g(i5, aVar.b());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i5) {
        e.c.a aVar = e.c.f6013a;
        if (e.c.f(i5, aVar.a())) {
            return 0;
        }
        if (e.c.f(i5, aVar.b())) {
            return 1;
        }
        if (e.c.f(i5, aVar.c())) {
            return 2;
        }
        return e.c.f(i5, aVar.d()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(int i5) {
        e.d.a aVar = e.d.f6019a;
        return (!e.d.d(i5, aVar.a()) && e.d.d(i5, aVar.b())) ? 1 : 0;
    }
}
