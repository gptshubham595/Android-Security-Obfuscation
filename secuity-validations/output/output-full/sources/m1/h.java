package m1;

import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import p3.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class h {
    public static StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i4, int i5, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i6, TextUtils.TruncateAt truncateAt, int i7, int i8, boolean z4, int i9, int i10, int i11, int i12) {
        if (i5 < 0) {
            q1.a.a("invalid start value");
        }
        int length = charSequence.length();
        if (i5 < 0 || i5 > length) {
            q1.a.a("invalid end value");
        }
        if (i6 < 0) {
            q1.a.a("invalid maxLines value");
        }
        if (i4 < 0) {
            q1.a.a("invalid width value");
        }
        if (i7 < 0) {
            q1.a.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i5, textPaint, i4);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i6);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i7);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z4);
        builderObtain.setBreakStrategy(i9);
        builderObtain.setHyphenationFrequency(i12);
        builderObtain.setIndents(null, null);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26) {
            builderObtain.setJustificationMode(i8);
        }
        if (i13 >= 28) {
            builderObtain.setUseLineSpacingFromFallbacks(true);
        }
        if (i13 >= 33) {
            builderObtain.setLineBreakConfig(b.a.a().setLineBreakStyle(i10).setLineBreakWordStyle(i11).build());
        }
        if (i13 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static final Rect b(TextPaint textPaint, CharSequence charSequence, int i4, int i5) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i4 - 1, i5, MetricAffectingSpan.class) != i5) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i4 < i5) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i4, i5, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i4, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    e3.b bVarD = q.d(metricAffectingSpanArr);
                    while (bVarD.hasNext()) {
                        MetricAffectingSpan metricAffectingSpan = (MetricAffectingSpan) bVarD.next();
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        textPaint2.getTextBounds(charSequence, i4, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i4, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i4 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            textPaint.getTextBounds(charSequence, i4, i5, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i4, i5, rect3);
        return rect3;
    }

    public static final boolean c(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
