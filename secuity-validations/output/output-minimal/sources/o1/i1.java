package o1;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i1 {

    /* renamed from: a, reason: collision with root package name */
    private static final g1 f3921a = new g1();

    /* renamed from: b, reason: collision with root package name */
    private static final long f3922b = a(0, 0);

    public static final long a(int i5, int i6) {
        return j1.a((i6 & 4294967295L) | (i5 << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint.FontMetricsInt h(h1 h1Var, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, p1.h[] hVarArr) {
        int iL = h1Var.l() - 1;
        if (h1Var.h().getLineStart(iL) != h1Var.h().getLineEnd(iL) || hVarArr == null || hVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        p1.h hVar = (p1.h) j3.k.z(hVarArr);
        spannableString.setSpan(hVar.b(0, spannableString.length(), (iL == 0 || !hVar.e()) ? hVar.e() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutB = c1.b(c1.f3847a, spannableString, textPaint, Integer.MAX_VALUE, 0, spannableString.length(), textDirectionHeuristic, null, 0, null, 0, 0.0f, 0.0f, 0, h1Var.g(), h1Var.d(), 0, 0, 0, 0, null, null, 2072512, null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutB.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutB.getLineDescent(0);
        fontMetricsInt.top = staticLayoutB.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutB.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(p1.h[] hVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (p1.h hVar : hVarArr) {
            if (hVar.c() < 0) {
                iMax = Math.max(iMax, Math.abs(hVar.c()));
            }
            if (hVar.d() < 0) {
                iMax2 = Math.max(iMax, Math.abs(hVar.d()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f3922b : a(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p1.h[] j(h1 h1Var) {
        if (!(h1Var.C() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceC = h1Var.C();
        v3.n.c(charSequenceC, "null cannot be cast to non-null type android.text.Spanned");
        if (!n0.a((Spanned) charSequenceC, p1.h.class) && h1Var.C().length() > 0) {
            return null;
        }
        CharSequence charSequenceC2 = h1Var.C();
        v3.n.c(charSequenceC2, "null cannot be cast to non-null type android.text.Spanned");
        return (p1.h[]) ((Spanned) charSequenceC2).getSpans(0, h1Var.C().length(), p1.h.class);
    }

    public static final TextDirectionHeuristic k(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(h1 h1Var) {
        if (h1Var.g() || h1Var.D()) {
            return f3922b;
        }
        TextPaint paint = h1Var.h().getPaint();
        CharSequence text = h1Var.h().getText();
        Rect rectC = m0.c(paint, text, h1Var.h().getLineStart(0), h1Var.h().getLineEnd(0));
        int lineAscent = h1Var.h().getLineAscent(0);
        int i5 = rectC.top;
        int topPadding = i5 < lineAscent ? lineAscent - i5 : h1Var.h().getTopPadding();
        if (h1Var.l() != 1) {
            int iL = h1Var.l() - 1;
            rectC = m0.c(paint, text, h1Var.h().getLineStart(iL), h1Var.h().getLineEnd(iL));
        }
        int lineDescent = h1Var.h().getLineDescent(h1Var.l() - 1);
        int i6 = rectC.bottom;
        int bottomPadding = i6 > lineDescent ? i6 - lineDescent : h1Var.h().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f3922b : a(topPadding, bottomPadding);
    }

    public static final boolean m(Layout layout, int i5) {
        return layout.getEllipsisCount(i5) > 0;
    }
}
