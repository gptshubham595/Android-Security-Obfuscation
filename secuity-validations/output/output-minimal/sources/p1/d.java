package p1;

import android.graphics.Paint;
import android.text.Layout;
import o1.i1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4098a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4098a = iArr;
        }
    }

    public static final float a(Layout layout, int i5, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i5);
        if (!i1.m(layout, i5) || layout.getParagraphDirection(i5) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float primaryHorizontal = (layout.getPrimaryHorizontal(layout.getLineStart(i5) + layout.getEllipsisStart(i5)) - lineLeft) + paint.measureText("…");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i5);
        if ((paragraphAlignment == null ? -1 : a.f4098a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - primaryHorizontal) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - primaryHorizontal;
        }
        return fAbs + width;
    }

    public static /* synthetic */ float b(Layout layout, int i5, Paint paint, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            paint = layout.getPaint();
        }
        return a(layout, i5, paint);
    }

    public static final float c(Layout layout, int i5, Paint paint) {
        float width;
        float width2;
        if (!i1.m(layout, i5)) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i5) != -1 || layout.getWidth() >= layout.getLineRight(i5)) {
            return 0.0f;
        }
        float lineRight = (layout.getLineRight(i5) - layout.getPrimaryHorizontal(layout.getLineStart(i5) + layout.getEllipsisStart(i5))) + paint.measureText("…");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i5);
        if ((paragraphAlignment != null ? a.f4098a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i5);
            width2 = (layout.getWidth() - lineRight) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i5);
            width2 = layout.getWidth() - lineRight;
        }
        return width - width2;
    }

    public static /* synthetic */ float d(Layout layout, int i5, Paint paint, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            paint = layout.getPaint();
        }
        return c(layout, i5, paint);
    }
}
