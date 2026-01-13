package o1;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f3854a = new e();

    private e() {
    }

    public final BoringLayout a(CharSequence charSequence, TextPaint textPaint, int i5, BoringLayout.Metrics metrics, Layout.Alignment alignment, boolean z4, boolean z5, TextUtils.TruncateAt truncateAt, int i6) {
        if (!(i5 >= 0)) {
            s1.a.a("negative width");
        }
        if (!(i6 >= 0)) {
            s1.a.a("negative ellipsized width");
        }
        return Build.VERSION.SDK_INT >= 33 ? d.a(charSequence, textPaint, i5, alignment, 1.0f, 0.0f, metrics, z4, z5, truncateAt, i6) : f.a(charSequence, textPaint, i5, alignment, 1.0f, 0.0f, metrics, z4, truncateAt, i6);
    }

    public final boolean b(BoringLayout boringLayout) {
        if (Build.VERSION.SDK_INT >= 33) {
            return d.c(boringLayout);
        }
        return false;
    }

    public final BoringLayout.Metrics c(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        return Build.VERSION.SDK_INT >= 33 ? d.b(charSequence, textPaint, textDirectionHeuristic) : f.b(charSequence, textPaint, textDirectionHeuristic);
    }
}
