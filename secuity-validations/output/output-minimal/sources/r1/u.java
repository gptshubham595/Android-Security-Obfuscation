package r1;

import android.view.inputmethod.ExtractedText;
import n1.m2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class u {
    public static final ExtractedText a(g0 g0Var) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = g0Var.h();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = g0Var.h().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = m2.j(g0Var.g());
        extractedText.selectionEnd = m2.i(g0Var.g());
        extractedText.flags = !b4.e.y(g0Var.h(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}
