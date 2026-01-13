package u1;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.List;
import n1.c0;
import n1.e0;
import n1.o2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final a f5094a = new a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.f] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r7v14, types: [android.text.Spannable] */
    public static final CharSequence a(String str, float f5, o2 o2Var, List list, List list2, y1.d dVar, u3.r rVar, boolean z4) {
        String str2;
        CharSequence charSequenceN;
        float f6;
        y1.d dVar2;
        c0 c0VarA;
        if (z4 && androidx.emoji2.text.f.g()) {
            e0 e0VarW = o2Var.w();
            n1.h hVarD = (e0VarW == null || (c0VarA = e0VarW.a()) == null) ? null : n1.h.d(c0VarA.a());
            str2 = str;
            charSequenceN = androidx.emoji2.text.f.c().n(str2, 0, str.length(), Integer.MAX_VALUE, hVarD == null ? 0 : n1.h.g(hVarD.j(), n1.h.f3623b.a()));
            v3.n.b(charSequenceN);
        } else {
            str2 = str;
            charSequenceN = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && v3.n.a(o2Var.D(), x1.q.f6079c.a()) && y1.u.f(o2Var.s()) == 0) {
            return charSequenceN;
        }
        SpannableString spannableString = charSequenceN instanceof Spannable ? (Spannable) charSequenceN : new SpannableString(charSequenceN);
        if (v3.n.a(o2Var.A(), x1.j.f6057b.c())) {
            v1.d.x(spannableString, f5094a, 0, str2.length());
        }
        if (b(o2Var) && o2Var.t() == null) {
            v1.d.u(spannableString, o2Var.s(), f5, dVar);
            f6 = f5;
            dVar2 = dVar;
        } else {
            x1.g gVarT = o2Var.t();
            if (gVarT == null) {
                gVarT = x1.g.f6023d.a();
            }
            f6 = f5;
            dVar2 = dVar;
            v1.d.t(spannableString, o2Var.s(), f6, dVar2, gVarT);
        }
        v1.d.B(spannableString, o2Var.D(), f6, dVar2);
        v1.d.z(spannableString, o2Var, list, dVar2, rVar);
        v1.d.l(spannableString, list, f6, dVar2, o2Var.D());
        v1.b.b(spannableString, list2, dVar2);
        return spannableString;
    }

    public static final boolean b(o2 o2Var) {
        c0 c0VarA;
        e0 e0VarW = o2Var.w();
        if (e0VarW == null || (c0VarA = e0VarW.a()) == null) {
            return false;
        }
        return c0VarA.b();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends CharacterStyle {
        a() {
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
        }
    }
}
