package c1;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g0 implements ViewTranslationCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f720a = new g0();

    public final boolean onClearTranslation(View view) {
        o3.a aVar;
        p3.g.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        j0.c contentCaptureManager$ui_release = ((w) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.getClass();
        contentCaptureManager$ui_release.f1776i = j0.a.f1764d;
        i.l lVarG = contentCaptureManager$ui_release.g();
        Object[] objArr = lVarG.f1547c;
        long[] jArr = lVarG.f1545a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        i.f0 f0Var = ((i1.n) objArr[(i4 << 3) + i6]).f1678a.f1674d.f1665d;
                        Object objG = f0Var.g(i1.r.A);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = f0Var.g(i1.h.f1650l);
                            i1.a aVar2 = (i1.a) (objG2 != null ? objG2 : null);
                            if (aVar2 != null && (aVar = (o3.a) aVar2.f1631b) != null) {
                            }
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return true;
                }
            }
            if (i4 == length) {
                return true;
            }
            i4++;
        }
    }

    public final boolean onHideTranslation(View view) {
        o3.c cVar;
        p3.g.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        j0.c contentCaptureManager$ui_release = ((w) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.getClass();
        contentCaptureManager$ui_release.f1776i = j0.a.f1764d;
        i.l lVarG = contentCaptureManager$ui_release.g();
        Object[] objArr = lVarG.f1547c;
        long[] jArr = lVarG.f1545a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        i.f0 f0Var = ((i1.n) objArr[(i4 << 3) + i6]).f1678a.f1674d.f1665d;
                        Object objG = f0Var.g(i1.r.A);
                        if (objG == null) {
                            objG = null;
                        }
                        if (p3.g.a(objG, Boolean.TRUE)) {
                            Object objG2 = f0Var.g(i1.h.f1649k);
                            i1.a aVar = (i1.a) (objG2 != null ? objG2 : null);
                            if (aVar != null && (cVar = (o3.c) aVar.f1631b) != null) {
                            }
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return true;
                }
            }
            if (i4 == length) {
                return true;
            }
            i4++;
        }
    }

    public final boolean onShowTranslation(View view) {
        o3.c cVar;
        p3.g.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        j0.c contentCaptureManager$ui_release = ((w) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.getClass();
        contentCaptureManager$ui_release.f1776i = j0.a.f1765e;
        i.l lVarG = contentCaptureManager$ui_release.g();
        Object[] objArr = lVarG.f1547c;
        long[] jArr = lVarG.f1545a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        i.f0 f0Var = ((i1.n) objArr[(i4 << 3) + i6]).f1678a.f1674d.f1665d;
                        Object objG = f0Var.g(i1.r.A);
                        if (objG == null) {
                            objG = null;
                        }
                        if (p3.g.a(objG, Boolean.FALSE)) {
                            Object objG2 = f0Var.g(i1.h.f1649k);
                            i1.a aVar = (i1.a) (objG2 != null ? objG2 : null);
                            if (aVar != null && (cVar = (o3.c) aVar.f1631b) != null) {
                            }
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return true;
                }
            }
            if (i4 == length) {
                return true;
            }
            i4++;
        }
    }
}
