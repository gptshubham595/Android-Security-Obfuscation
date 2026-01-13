package o1;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f3884a = new g();

    private g() {
    }

    public final void a(Canvas canvas, CharSequence charSequence, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        canvas.drawTextRun(charSequence, i5, i6, i7, i8, f5, f6, z4, paint);
    }

    public final void b(Canvas canvas, char[] cArr, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        canvas.drawTextRun(cArr, i5, i6, i7, i8, f5, f6, z4, paint);
    }
}
